# Plan de remediación – Jornada de pruebas 2026-12-06

Base: hallazgos de la jornada de seguridad (evidencias en `Evidencias-20261206/`).
Regla vigente: **el balanceador no se toca** sin coordinación aparte. Todo cambio a producción
se prueba antes en la réplica `testparqueautomotor.esu.com.co` y se aplica solo con autorización explícita.

Leyenda de esfuerzo:
- **Rápido** = config/infra, minutos, sin recompilar.
- **Código** = cambio en el fuente, recompilar y desplegar, probar en réplica.
- **Desarrollo** = diseño + cambios de fondo, no se resuelve en un día.

---

## 1. Críticos – causa común: el servidor confía en el cliente

> El API no valida identidad ni organización por su cuenta; asume que el front ya lo hizo.
> SEG-10, SEG-14, SEG-15 y SEG-17 son caras de este mismo problema.

### R-01 (SEG-10) El API responde sin token válido de usuario — **HECHO Y VERIFICADO EN PROD (2026-12-06)**
- **Qué:** las rutas `/api/v1/**` devuelven datos sin token de usuario, con token inventado o con la firma alterada.
- **Causa raíz (confirmada por análisis del código/librería):** los microservicios *core* autentican al
  **gateway** por HTTP Basic (`sec.accept_basic_auth=true`; el gateway agrega su credencial GW_USER a cada
  request). La configuración de Spring Security que valida el JWT del **usuario** (`WebSecurityConfigToken` +
  `CustomJwtAuthenticationFilter`, en `sm-core-common-4.13.0.jar`) solo exige token en el perfil `token`;
  para las rutas de datos `/api/v1/**` el core se da por satisfecho con el Basic del gateway y nunca verifica
  la firma/vigencia del JWT del usuario. `checkSecurity(...)` que llaman los controladores vive en esa misma
  librería y no está rechazando la ausencia de token de usuario.
- **Arreglo:** activar/forzar la validación del JWT de usuario (filtro `token`) en los 7 servicios para todas
  las rutas salvo `tokauth` y `smmng/health`, y asegurar que el gateway propague el token del usuario.
  Rechazar 401 si falta o es inválido.
- **Riesgo:** alto; es cambio de marco en los 7 microservicios + librería común. Exige regresión completa por
  rol en la réplica antes de producción. **No se resuelve ni se despliega en caliente.**
- **RESUELTO SIN SUBIR DE MARCO (2026-12-06):** se implementó una exigencia en dos piezas que no altera
  la librería común ni las llamadas internas: (1) `GatewayMarkerFilter` (GlobalFilter) marca todo el
  tráfico de usuario con el header `X-Smpa-Gw`; (2) `AuthenticateTokenFilter` (OncePerRequestFilter,
  `@Order LOWEST_PRECEDENCE-20`) en los 7 cores valida firma/vigencia del JWT del header `Authenticate`
  reutilizando el bean `JwtService`. Solo exige token cuando llega el marcador (tráfico de usuario); las
  llamadas core→core (Basic, sin marcador) pasan sin cambios. Rutas abiertas: `/tokauth`, `/refreshtoken`,
  flujo de recuperación de clave, `/public/**`, `/smmng/**`. Validado en réplica y PROD: sin token → 401 en
  los 7 cores, con token válido → no-401, login y core→core intactos; ALB `healthy` en ambos TG. Evidencia:
  Evidencias-20261206/R-01_diseno_enforcement_token.md y R-01_pruebas_replica_seguridad.txt. Backups prod:
  *.20261206162947.r01.bak. Fuente commiteado (8 archivos) en `e1c11c3` sobre `fix/reportes-y-ans-20260716`
  (sin push): `AuthenticateTokenFilter.java` en los 7 cores y `GatewayMarkerFilter.java` en el gateway.

### R-02 (SEG-14/17) Sin aislamiento entre organizaciones — **OT + USUARIOS + ENTIDADES HECHO Y DESPLEGADO EN PROD (OT/usuarios verificado por rol 2026-12-06; entidades 2026-12-07)**
- **Qué:** un taller y una entidad de organizaciones distintas reciben la misma lista de OTs al no enviar filtro.
- **Arreglo:** que cada servicio derive la organización del token (no del cuerpo que manda el cliente) y
  filtre por ella del lado del servidor. El filtro del cliente solo puede estrechar, nunca ampliar.
- **Arreglo aplicado (piloto OT):** `OtCoreBusinessImpl.enforceOrganizacionScope` en `countOrdenTrabajo` y
  `findEntriesOrdenTrabajo`: toma la identidad del JWT ya validado (R-01 → `UserIdentityContext`), resuelve la
  organización vía seguridad y **reemplaza** cualquier filtro de taller/entidad del cliente por el de su propia
  organización. ADMIN/ADMIN_DOMINIO/SUPERVISOR no se restringen. Fail-open si no hay identidad.
- **Verificación RÉPLICA:** TALLER confinado a sus 4219 órdenes (taller 34), `tallerId` ajeno forzado = ignorado;
  admin ve 36991. Evidencia: `Evidencias-20261206/R-02-R-04_piloto_replica.txt`.
- **Estado PROD:** jar desplegado con `seguridad_core.port=4080` (corrige el 4045 obsoleto de HEAD). Sin regresión
  (admin: 37044 órdenes); conectividad OT→seguridad confirmada (`seguridad:4080 → Response OK`). confinamiento en vivo verificado con usuario temporal (TALLER FYH -> 4219 órdenes; tallerId ajeno ignorado).
- **Extensión ENTIDADES (2026-12-07, HECHO y DESPLEGADO EN PROD):** mismo patrón en el core de entidades (`EntidadesCoreBusinessImpl.enforceEntidadScope`): acota la lista de vehículos por `entidadId` y la de entidades por `codigo`, solo para usuarios de organización categoría **ENTIDAD** (este core no modela talleres → TALLER y roles amplios quedan fail-open, sin regresión). Commit `5626da1` (pusheado). Verificado por rol en réplica (ENTIDAD ve solo su entidad: 2299 vehículos, no 10510; lista de entidades=1; `entidadId` ajeno forzado = ignorado) y el **mismo artefacto** (sha256 idéntico) está desplegado y *healthy* en prod. Evidencia: `Evidencias-20261206/R-02_entidades_replica.txt`.
- **Alcance de los demás cores:** `repuestos` es catálogo global compartido (no aplica el aislamiento por organización); `media` no modela dueño por organización (requeriría cambio de modelo + dependencia a seguridad). Endpoints de **reportes de OT** (`getReportesDashboard` y reporte de "Items de OT"): son feature **sin liberar** (SQL crudo, archivos aún sin commitear); se endureció su aislamiento por organización **en el propio código de la feature** (`OtCoreBusinessImpl.resolveReportesOrgScope` + sobreescritura de `entidadId`/`tallerId` en los 4 endpoints del controlador), de modo que saldrá segura al liberarse. Compila con la feature; no se commitea acotado ni se despliega ahora porque la feature no está en prod. Validación en vivo cuando se libere (mismo patrón ya verificado en OT/entidades).
- **Riesgo:** alto; toca la lógica de consulta.

### R-03 (SEG-15a) La lista de usuarios devuelve el hash de contraseña — **Código — HECHO Y VERIFICADO EN PROD (sha de clase 2026-12-06)**
- **Qué:** `findEntriesUsuario` incluía el campo `password` (hash SHA-256) de cada usuario.
- **Arreglo aplicado:**
  1. `SeguridadModelApiUtil.bindSmpasegUsuarioDb2Api` → `itemApi.setPassword(null)` (el API ya no expone el hash en ninguna respuesta).
  2. `SeguridadCoreBusinessImpl.saveUsuario` (rama edición) → conserva SIEMPRE la contraseña de BD; no depende del valor que mande el cliente. El cambio de clave sigue por el flujo dedicado `change-password`.
- **Verificación:** findEntriesUsuario devuelve `password=null` en 10/10; editar un usuario (reenviando el objeto con password null) → OK y el re-login con la clave original sigue funcionando. Evidencia: `Evidencias-20261206/R-03_verificacion_replica.txt`.
- **Estado:** desplegado y verificado en RÉPLICA **y en PRODUCCIÓN** (2026-12-06). Prod: jar sha256 idéntico al compilado, arranque limpio 14.4s, login sirviendo, nodo healthy en ambos target groups del ALB (balanceador no tocado). Respaldo prod: /opt/smpa/backups/smpa-seguridad-core-20261206-125046.jar.bak

### R-04 (SEG-15b) El rol no limita qué se consulta — **HECHO Y VERIFICADO EN PROD (2026-12-06, por rol)**
- **Qué:** el rol Taller lista usuarios de 39 organizaciones.
- **Arreglo:** validar en el servidor que el rol/organización del token tenga permiso sobre el recurso pedido.
- **Arreglo aplicado:** `SeguridadCoreBusinessImpl.enforceOrganizacionScope` en `countUsuario` y
  `startFindEntriesUsuario`: resuelve la organización del usuario del token (contra la BD de seguridad, sin
  llamada entre servicios) y fuerza el filtro por organización para roles ENTIDAD/TALLER; reemplaza el filtro
  del cliente. ADMIN/ADMIN_DOMINIO/SUPERVISOR no se restringen.
- **Verificación RÉPLICA:** TALLER confinado (3 usuarios de su org) y `organizacion` ajena forzada = ignorada;
  admin ve 123. Evidencia: `Evidencias-20261206/R-02-R-04_piloto_replica.txt`.
- **Estado PROD:** jar seguridad desplegado; sin regresión (admin: countUsuario 120). confinamiento en vivo verificado (TALLER -> countUsuario=2 vs admin 120).

---

## 2. Altos – producción

### R-05 (SEG-04) Rutas de administración abiertas — **Apache HECHO Y VERIFICADO EN PROD (2026-12-06); falta rotar `*_core.pwd` (ops)**
- **Qué:** `smmng/env`, `smmng/metrics`, `v3/api-docs`, `swagger-ui` responden sin clave; `env` muestra en
  claro las contraseñas internas entre servicios.
- **Arreglo:** bloquear esas rutas en el Apache de producción dejando pasar `smmng/health` (lo usa el balanceador).
  Después **cambiar** las contraseñas internas (`*_core.pwd`) porque estuvieron expuestas.
- **Snippet listo:** `remediacion/apache-bloqueo-admin.conf` (abajo).
- **Riesgo:** bajo; solo deja de exponer rutas que la app no usa. Validar que `health` siga respondiendo 200.
- **Verificado en prod (2026-12-06):** vía https://parqueautomotor.esu.com.co todas las rutas admin/doc de los
  cores dan 403 (`/api/v*/<svc>/smmng/{env,metrics,beans}`, `v3/api-docs`, `swagger-ui`, `swagger-resources`)
  y `smmng/health` sigue 200. El gateway no expone actuator (404). El actuator interno de los cores exige
  auth (401). Nota: el `/smmng/env` de nivel superior responde 200 pero es el `index.html` del SPA (front),
  no el actuator. **Pendiente:** rotar las contraseñas internas `*_core.pwd` (estuvieron expuestas) — ops.
- **Refuerzo (2026-12-06, HECHO en PROD y réplica):** el apigateway escuchaba en `*:3907` (todas las interfaces), lo que permitía saltarse el 403 de Apache yendo directo a ese puerto. Se ligó a loopback con `--server.address=127.0.0.1` (solo apigateway, vía `run-service.sh`). Verificado: gateway en `127.0.0.1:3907`; acceso a `IP_interna:3907` rechazado; Apache sigue sirviendo (health/login 200, env 403); nodo healthy en ambos TG. Reversible (quitar el arg + reiniciar). Respaldo run-service.sh.20261206-142919.bak. Ampliado (2026-12-06): se ligó TODA la flota a loopback (los 7 cores 4059-4080 además del gateway); verificado en prod: 8 puertos en 127.0.0.1, acceso directo por IP interna rechazado, Apache end-to-end OK, nodo healthy. Respaldo run-service.sh.20261206-143718.bak. Seguro porque /etc/hosts resuelve los nombres de servicio a 127.0.0.1.

### R-06 (SEG-25 / V-02) Base de datos pública — **Rápido (grupo de seguridad)**
- **Qué:** la base de producción acepta 5432 desde `0.0.0.0/0`, sin cifrado y sin protección contra borrado.
- **Arreglo:** restringir el grupo de seguridad de la base a la IP/SG del servidor de la aplicación; activar
  protección contra borrado. El cifrado en reposo exige recrear desde snapshot (coordinar, no es en caliente).
- **Riesgo:** medio; si se restringe mal, la app pierde la base. Confirmar primero el origen real de las conexiones.

### R-07 (SEG-02/06) Apache anuncia versión y faltan cabeceras — **Rápido (Apache) — HECHO Y VERIFICADO EN PRODUCCIÓN (2026-12-06)**
- **Aplicado:** `ServerTokens Prod`/`ServerSignature Off` (en zzz-remediacion.conf) + `conf-enabled/zzz-headers-seguridad.conf` global con X-Content-Type-Options=nosniff, X-Frame-Options=SAMEORIGIN, Referrer-Policy=strict-origin-when-cross-origin, Permissions-Policy (geo/mic/cam denegados), HSTS max-age=31536000; includeSubDomains, y CSP conservadora `frame-ancestors 'self'; base-uri 'self'; object-src 'none'` (no restringe script/style/img → no rompe Angular).
- **Verificado:** probado primero en réplica 52.4.248.223; en prod las 6 cabeceras llegan por https://parqueautomotor.esu.com.co (HTTP/2 200), `server: Apache` sin versión, front sigue sirviendo, login y bloqueo R-05 intactos, nodo healthy en ambos TG. Snippet en `remediacion/apache-cabeceras-seguridad.conf`. Rollback = `a2disconf zzz-headers-seguridad && systemctl reload apache2`.
- **Arreglo:** `ServerTokens Prod`, `ServerSignature Off`, y agregar HSTS, CSP básica, Referrer-Policy,
  Permissions-Policy. Primero en la réplica para no romper el front con una CSP muy estricta.

---

## 3. Medios y menores

| Id | Hallazgo | Tipo | Nota |
|----|----------|------|------|
| R-08 | SEG-01 TLS 1.0/1.1 aún aceptados, sin TLS 1.3 | Rápido | Es la política del **balanceador**: coordinar aparte (regla vigente). |
| R-09 | SEG-05 errores muestran detalle interno | **Código — HECHO/verificado en PROD (sha de clase 2026-12-06)** | Bean `SafeErrorAttributes` en los 7 cores (SB 2.1.18) → `message="Solicitud no válida"`, sin exception/trace/errors; + args `server.error.include-*` en run-service.sh (apigateway SB3). Verificado: JSON malformado/param faltante/ruta inexistente ya no filtran clases ni trazas. Evidencia `Evidencias-20261206/R-09_verificacion_replica.txt`. **Desplegado en PRODUCCIÓN 2026-12-06**: método seguro = inyección de solo la clase `SafeErrorAttributes` en los 7 jars que ya corrían (delta probado=1 entrada, sin recompilar, para no meter features commiteadas-no-aprobadas de ot/repuestos/reportes). Args `server.error.include-*` añadidos a run-service.sh solo para apigateway (SB3). Flota reiniciada, 8/8 active. Verificado: JSON/param inválido en tokauth → `{"message":"Solicitud no válida"}` sin trace/exception/clase; bean `safeErrorAttributes` registrado en los cores; R-10 intacto (devuelve 200 con cuerpo propio, no pasa por /error). Nodo healthy en ambos TG del ALB. Respaldos /opt/smpa/backups/*-20261206-135552.jar.bak y run-service.sh.20261206-135552.bak. |
| R-10 | SEG-09 enumeración de usuarios | **Código — HECHO/verificado en PROD (sha de clase 2026-12-06)** | `autenticacion` unificado: inexistente y clave-errada → `AUTHENTICATION_ERROR` idéntico; se computa siempre el hash (timing parejo 0.274 vs 0.272s); disabled/expired solo tras validar clave. Evidencia `Evidencias-20261206/R-10_verificacion_replica.txt`. **Desplegado en PRODUCCIÓN 2026-12-06**: antes inexistente=USERNAME_NOT_EXIST vs existente+clave-mala=PASSWORD_EXPIRED; después ambos=AUTH_ERROR. Arranque 14.6s, nodo healthy en ambos TG. Respaldo /opt/smpa/backups/smpa-seguridad-core-20261206-131309.jar.bak. |
| R-11 | SEG-08 sin bloqueo por intentos | **Código — HECHO/verificado en PROD (2026-12-06)** | Bloqueo temporal en memoria en `autenticacion` (sin BD): 5 fallos en 15 min → bloqueo 15 min, mensaje unificado "Demasiados intentos fallidos...". Clave por username ENVIADO (exista o no) para preservar R-10. Commit d3024df. Verificado réplica y prod: 1–5 AUTH_ERROR, 6+ bloqueo; existente=inexistente (sin enumeración); usuario fresco no bloqueado; R-09/R-10/R-05 intactos; nodo healthy ambos TG. Respaldo smpa-seguridad-core-*-r11prev-20261206-141906.jar.bak. Tradeoff: lockout por cuenta ⇒ posible DoS a cuenta conocida; contador en memoria (reinicia con el servicio). Umbral/ventana configurables como mejora. |
| R-12 | SEG-21 dependencias | **Fases 1, 2 y 3 HECHAS y DESPLEGADAS en réplica y PROD (fase 1 2026-12-06; fases 2/3 2026-12-07); residuales documentados (requieren salto de framework mayor)** | Riesgo concentrado en los 7 cores (SB 2.1.18 EOL): jackson-databind 2.9.9, snakeyaml 1.18, tomcat-embed 9.0.39, postgresql 42.2.19, httpclient 4.5.10, commons-io 2.6, jackson 1.x asl, log4j 2.17.1; y spring-web/security 5.1.x (EOL, solo se parchea subiendo el marco). Gateway (SB3.3) al día. Plan: (1) lote seguro same-major (snakeyaml 1.33, tomcat 9.0.9x, httpclient 4.5.14, commons-io 2.11, pg 42.7, log4j 2.17.2, jackson-databind 2.13.4.2) → compilar+probar réplica+desplegar; (2) quitar jackson 1.x; (3) subir SB 2.1→2.7 (proyecto, con R-01/02/04). Detalle: Evidencias-20261206/R-12_auditoria_dependencias.md. **FASE 1 (lote seguro) aplicada:** httpclient 4.5.14, httpcore 4.4.16, jackson-databind 2.9.10.8 (familia 2.9), log4j 2.17.2 en los 7 cores; compila rc=0, verificado en jar, probado en réplica por swap de librerías (7/7 arrancan 401, end-to-end OK). tomcat/snakeyaml/pg aplazados al upgrade de framework (transitivos, sin override limpio; los cores no heredan de spring-boot-starter-parent). Desplegado en PROD por swap de librerías (7/7 cores 401; ALB i-0e3afa53666e31bdf healthy en ambos TG). Evidencia: Evidencias-20261206/R-12_lote_seguro_replica.txt. **FASES 2/3 preparadas y verificadas localmente (2026-12-07 UTC):** **Cores (fase 2, swap mismo-major):** log4j 2.17.2→2.24.3, snakeyaml 1.18→1.33, postgresql 42.2.19→42.2.28, tomcat-embed/jdbc/juli 9.0.39-44→9.0.124 en los 7 cores (11 libs/jar, todas STORED, 0 viejas). **Gateway (fase 3, rebuild BOM desde Central):** spring-boot-starter-parent 3.3.0→3.3.13, spring-cloud 2023.0.2→2023.0.6, bcprov-jdk18on 1.78→1.85, netty 4.1.110→4.1.141 (arrastra jackson 2.17.3, spring-framework 6.1.21, spring-cloud-gateway 4.1.9, spring-security-crypto 6.3.10, logback 1.5.18, reactor-netty 1.1.31, micrometer 1.13.15). Verificado por arranque: gateway (Java 17) levanta Netty + enruta; cores OT y seguridad (Java 8) arrancan con Tomcat 9.0.124 y responden 401; sin errores de linkage. Evidencia: Evidencias-20261206/R-12_fases23_verificacion_local.txt. **DESPLEGADO EN RÉPLICA (2026-12-07):** 7/7 cores swap 11/0/stored HTTP 401 + gateway 3.3.13; funcional = re-ejecución del test R-02 idéntica al baseline (login end-to-end, countVehiculo ENTIDAD=2299 confina, R-02 intacto), sin regresión. Evidencia `Evidencias-20261206/R-12_fases23_replica.txt`. **DESPLEGADO EN PROD (2026-12-07, clon Ubuntu 100.30.198.84):** 7/7 cores HTTP 401 + gateway 3.3.13 (sha256 c3052a4e idéntico al de réplica), 0 errores de BD, **ALB healthy en ambos TG** (31945/31556). Respaldos `/opt/smpa/backups/*.20261207015504.r12f23.bak`. Evidencia `Evidencias-20261206/R-12_fases23_prod.txt`. Nota de fuente: en los cores solo `log4j.version` tiene override limpio en el pom (2.17.2→2.24.3, commiteado); tomcat/snakeyaml/postgresql se aplicaron por swap de runtime (transitivos / fijados en super-pom, sin punto de override limpio), pendiente de fijar en fuente en el rebuild del upgrade de framework. **Corrección sobre el inventario OSV:** los hallazgos de los cores en `commons-collections` (9.8), `commons-beanutils` (8.8), `xercesImpl`, `velocity`, `commons-lang 2.4` y `commons-httpclient` son **falsos positivos de runtime**: OSV los resolvió como transitivos del super-pom y, con el artifactory interno caído durante el escaneo, sobre-reportó; **no están empaquetados** en los `BOOT-INF/lib/` de los fat-jars desplegados (verificado en los 8 jars). **RESIDUALES (riesgo aceptado, requieren salto de framework mayor, fuera del alcance acordado 3.3.13):** (a) **Cores:** `spring-*` 5.1.x, `hibernate` 5.4, `liquibase` 3.6 — EOL; su único fix es subir el marco (SB 2.1→2.7+/Java 11+), proyecto mayor junto con R-01/R-02/R-04. (b) **Gateway:** CVE cuyo fix sólo existe en la rama SB 3.4/3.5 — `jackson` 2.18.x (queda 2.17.3), `spring-webflux` 6.2.x (queda 6.1.21), `spring-cloud-gateway` 4.2.6 (queda 4.1.9), `micrometer` 1.15.x (queda 1.13.15), `reactor-netty` 1.2.x (queda 1.1.31); todos severidad media. Para cerrarlos: migrar gateway a SB 3.5.x + Spring Cloud 2024.0.x (minor con cambios de comportamiento en gateway 4.1→4.2; se difirió por riesgo en la puerta única). Se eligió 3.3.13 (último parche OSS de 3.3, mismo minor) por mínimo riesgo de regresión; cierra el grueso HIGH (netty 9.1/8.7, spring-web/webflux 6.1.x, bcprov 9.3, spring-security-crypto 7.4, spring-cloud-gateway 8.6). |
| R-13 | SEG-23 MediaController ruta desde dato del usuario | **Código — HECHO/verificado en PROD (sha de clase 2026-12-06)** | Guard `validarRutaDentroDeBase` en MediaCoreBusinessImpl: confina la ruta canónica a `getRutaBaseArchivos()`; en subida y ambas descargas (incl. `/public/`). Verificado: descarga legítima 200; traversal (`codigo=../../etc/hosts`) → 404 + log, no entregó el archivo. Evidencia `Evidencias-20261206/R-13_verificacion_replica.txt`. **Desplegado en PRODUCCIÓN 2026-12-06** (jar sha256 idéntico, arranque 13.2s, descarga legítima 200, nodo healthy en ambos TG del ALB; respaldo /opt/smpa/backups/smpa-media-core-20261206-130539.jar.bak). |
| R-14 | SEG-22 posibles secretos en el repo | **Revisión HECHA + mitigación parcial (2026-12-06)** | Confirmado material sensible versionado (en historial): 74 application-*.properties con db.*/jwt.secret/sec.*(GW)/*_core.pwd, 7 keystore.p12 + su clave en application-ssl. Aplicado commit 18d98bc: .gitignore raíz (excluye *.pem/*.key/*.jks/*.keystore/*.p12/*.pfx/*.env/credenciales, logs, Park bak/zip, .claude/BD/Informes) + des-trackeados 150 .DS_Store. Pendiente (coordinar): rotar secretos vigentes, externalizar config a env/secret-manager y luego des-trackear, y limpiar historial (filter-repo/BFG). Detalle: Evidencias-20261206/R-14_secretos_repo.txt. |
| CFG-01 | Discordancia de puerto en la configuración entre servicios: `seguridad_core.port` (hallazgo interno, detectado durante R-02; no viene del pentest) | **Config — HECHO: corregido en los 4 cores afectados y commiteado (OT en `87e8f5d`; entidades/repuestos/reportes en `7690d4a`)** | En `application-docker.properties` el puerto del cliente hacia seguridad estaba en **4045** (valor heredado de docker-compose), pero en la topología real (systemd/loopback) seguridad escucha en **4080**. Con 4045, cualquier llamada interna **core→seguridad** falla con `Connection refused`; donde está envuelta en try/catch cae en *fail-open* (ej.: el scope de R-02 en OT no confinaba) y donde no, deja error en el log (ej.: scheduler ANS). **Alcance:** en HEAD el valor obsoleto 4045 estaba en `ot`, `entidades`, `repuestos` y `reportes`; `media` y `parametros` no usan la propiedad. El árbol de trabajo ya los tiene todos en 4080 (parte de los cambios sin commitear de la rama); **OT** se corrigió y commiteó en `87e8f5d`, y `entidades`/`repuestos`/`reportes` en `7690d4a`; ya no queda nada por commitear de este hallazgo. **En PROD no hay impacto actual**: los jars desplegados se construyeron desde el árbol de trabajo (ya con 4080), por eso funcionan, y ahora HEAD también queda consistente (reconstruir desde HEAD ya no reintroduce el fallo). **Pendiente opcional:** externalizar el valor a variable de entorno para no volver a fijarlo por ambiente. |

---

## 4. Orden sugerido

1. **Hoy, con autorización, probando en la réplica primero:** R-05, R-07 (Apache), R-03 (hash).
2. **Hoy/esta semana, coordinando con cuidado:** R-06 (grupo de seguridad de la base).
3. **Desarrollo con fecha en el informe:** R-01, R-02, R-04 (autenticación y aislamiento) — el bloque de fondo.
4. **Recomendación a coordinar (balanceador):** R-08 (TLS).
5. **Correcciones de código agrupadas en una entrega:** R-09 a R-14.

Para la entrega a la ESU: el informe muestra "esto se encontró / esto se corrigió / esto tiene plan y fecha".
