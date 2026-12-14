"""Genera D7 - Informe de Remediación de Vulnerabilidades (diagnóstico, plan y matriz de validación).

Uso: python3 gen_d7.py <dir_plantilla_descomprimida> <dir_entregable> <salida.docx>
Lee la evidencia de <dir_entregable>/evidencia (análisis OSV de dependencias del 27/10/2026).
Verificaciones externas: solo solicitudes GET al sitio público; no se explotó ninguna vulnerabilidad
ni se leyeron valores de credenciales.
"""
import json, os, sys
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from docx_lib import *

init(*sys.argv[1:4])
EV = os.path.join(sys.argv[2], "evidencia")
RES = json.load(open(os.path.join(EV, "resumen-dependencias.json"), encoding="utf-8"))

# ID, hallazgo, evidencia, severidad, remediación, plazo, validación
CONFIG = [
    ["V-01", "Endpoints de gestión (Spring Boot Actuator) y documentación del API expuestos a Internet sin autenticación.",
     "En los 7 microservicios responden 200 /api/v1/<servicio>/smmng/env, /smmng/metrics y /v3/api-docs. env muestra en claro el host y el usuario de la base de datos y los usuarios y claves entre microservicios (*_core.user / *_core.pwd); la clave de la BD y el secreto JWT aparecen enmascarados. Causa: management.endpoints.web.exposure.include=health,metrics,logfile,env. Verificado de nuevo el 03/11/2026: las rutas siguen respondiendo 200.",
     "Crítica",
     "Inmediato: regla en Apache que bloquee /api/*/smmng/* (salvo el health check del ALB), /api/*/v3/api-docs y /api/*/swagger-ui*. Luego: exposure.include=health en todos los servicios y rotación de las credenciales entre microservicios.",
     "72 h (mitigación) / 7 días", "GET a las rutas: debe responder 403 o 404."],
    ["V-02", "Base de datos de producción accesible desde Internet.",
     "RDS database-freetier-new con PubliclyAccessible=true y regla del grupo de seguridad 5432 abierta a 0.0.0.0/0, además de IP puntuales.",
     "Crítica",
     "Retirar 0.0.0.0/0 y las IP no requeridas; PubliclyAccessible=false (la aplicación ya conecta por VPC peering); acceso administrativo por SSM o bastión.",
     "72 h / 7 días", "describe-db-instances y describe-security-groups; intento de conexión externa rechazado."],
    ["V-03", "Credenciales en texto plano en el repositorio y en el front publicado.",
     "23 archivos .properties con db.password y api.core.pwd.*; credenciales del API Gateway en environment.prod.ts (visibles en el JavaScript del sitio).",
     "Alta",
     "Gestor de secretos (D13), retiro de los archivos del repositorio y rotación de todas las credenciales.",
     "30 días", "Búsqueda de secretos en el repositorio y en el bundle: sin resultados."],
    ["V-04", "Token de sesión expuesto en el navegador.",
     "auth.service.ts imprime en la consola la respuesta completa del inicio de sesión (incluye el token); el token y los datos del usuario se guardan en localStorage. Corrección lista el 03/11/2026, sin desplegar (D6, DT-08).",
     "Alta",
     "Eliminar el console.log; regla de lint que impida logs en producción; evaluar cookie HttpOnly para el token durante la migración del front.",
     "30 días", "Inicio de sesión con la consola abierta: sin datos de sesión."],
    ["V-05", "Base de datos sin cifrado en reposo ni obligatoriedad de TLS.",
     "StorageEncrypted=false; rds.force_ssl=0; password_encryption=md5; sin exportación de logs.",
     "Alta",
     "Cifrado con KMS al restaurar en la actualización a PostgreSQL 17 (D5 – F0); rds.force_ssl=1 y sslmode=require en el driver; scram-sha-256; exportación de logs a CloudWatch.",
     "30 días (TLS) / F0 (cifrado)", "describe-db-instances; conexión sin TLS rechazada."],
    ["V-06", "Volúmenes EBS sin cifrado.",
     "Cifrado por defecto de EBS deshabilitado en la cuenta; volúmenes raíz y de archivos sin cifrar (contienen datos personales).",
     "Alta",
     "Activar cifrado por defecto; migrar los volúmenes a copias cifradas en la ventana de mantenimiento o al pasar a EFS (D2).",
     "90 días", "get-ebs-encryption-by-default y describe-volumes."],
    ["V-07", "Usuario IAM con privilegios administrativos sin MFA.",
     "Usuario ZetaWifi con AdministratorAccess y otras políticas amplias, sin MFA y con llave de acceso activa; la cuenta no tiene política de contraseñas.",
     "Alta",
     "MFA obligatorio; permisos mínimos por rol; llaves temporales o desactivadas al terminar cada tarea; política de contraseñas de la cuenta.",
     "30 días", "IAM credential report."],
    ["V-08", "Protocolos TLS obsoletos aceptados.",
     "El balanceador acepta TLS 1.0 y 1.1 (política ELBSecurityPolicy-2016-08) y no ofrece TLS 1.3.",
     "Media",
     "Política ELBSecurityPolicy-TLS13-1-2-2021-06 o posterior.",
     "30 días", "Conexión con TLS 1.0/1.1 rechazada."],
    ["V-09", "Ausencia de cabeceras de seguridad HTTP y exposición de versión del servidor.",
     "El sitio no envía HSTS, Content-Security-Policy, X-Frame-Options, X-Content-Type-Options ni Referrer-Policy; la cabecera Server indica Apache/2.4.58 (Ubuntu).",
     "Media",
     "Configurar las cabeceras en Apache; ServerTokens Prod y ServerSignature Off.",
     "30 días", "Revisión de cabeceras de la respuesta."],
    ["V-10", "Sin protección perimetral ni detección de amenazas.",
     "Sin AWS WAF en el balanceador; GuardDuty, Security Hub e Inspector deshabilitados; registros de acceso del ALB deshabilitados.",
     "Media",
     "WAF con reglas administradas (OWASP, IP maliciosas, limitación de tasa); activar GuardDuty, Security Hub e Inspector; registros del ALB a S3.",
     "90 días", "Consola o CLI de cada servicio."],
    ["V-11", "Comunicación interna con credenciales estáticas y cifrado débil.",
     "Autenticación básica con usuario y clave fijos entre microservicios; utilidad de cifrado TripleDES del framework SM; tráfico HTTP sin TLS dentro del servidor.",
     "Media",
     "Credenciales desde el gestor de secretos con rotación; reemplazo del cifrado en smpa-commons (D5 – F3); token de servicio.",
     "D5 – F3", "Revisión de código y configuración."],
    ["V-12", "Rol de la instancia de producción con permisos de nodo EKS.",
     "La EC2 de producción usa el perfil AmazonEKSNodeRole, heredado del clúster.",
     "Media",
     "Rol propio con permisos mínimos (CloudWatch, SSM, Secrets Manager).",
     "90 días", "describe-instances y políticas del rol."],
    ["V-13", "Recursos heredados expuestos.",
     "Clúster EKS con endpoint público, base database-freetier pública y ambiente antiguo con RDS pública en otra cuenta.",
     "Media",
     "Retiro con snapshot final y aprobación de la ESU (D2, Etapa 0).",
     "90 días", "Inventario de AWS."],
    ["V-14", "Sin protección contra eliminación accidental.",
     "DeletionProtection deshabilitado en RDS y en el balanceador.",
     "Baja",
     "Habilitar la protección contra eliminación.",
     "30 días", "describe-db-instances y atributos del ALB."],
    ["V-15", "Control de acceso roto entre organizaciones (OWASP A01).",
     "Reportado por SoftCaribbean (octubre de 2024, severidad crítica): usuarios sin privilegios pueden consultar datos de otras organizaciones. No se ha verificado en esta revisión; no hay cambios en la lógica de autorización desde 2024, por lo que se presume vigente.",
     "Crítica",
     "Confirmar con la prueba PT-01 del D9 (requiere la autorización del anexo A); filtrar en el servidor toda consulta por la organización del token y no por parámetros enviados desde el front.",
     "Verificación inmediata; corrección en 7 días", "PT-01 del D9: un usuario de la organización A no obtiene datos de la organización B."],
    ["V-16", "Clave de firma de tokens JWT débil y guardada en archivos de propiedades (OWASP A02).",
     "jwt.secret tiene 32 o 33 caracteres (≈ 256 bits) en los .properties de los servicios; la firma HS512 exige una clave de al menos 512 bits. Reportado también por SoftCaribbean.",
     "Alta",
     "Clave aleatoria de 512 bits o más en el gestor de secretos (D13), rotada junto con las demás credenciales.",
     "30 días", "Revisión de configuración: la clave no está en el repositorio y su longitud es ≥ 64 bytes."],
    ["V-17", "Contraseñas almacenadas con hash sin sal y sin límite de intentos de inicio de sesión (OWASP A07).",
     "Las contraseñas se guardan como hash de 64 caracteres hexadecimales sin evidencia de sal (D8); el hash lo calcula el framework SM. No hay bloqueo ni demora tras intentos fallidos. Reportado también por SoftCaribbean.",
     "Alta",
     "Límite de intentos y bloqueo temporal en el API Gateway o el WAF; hash con sal (bcrypt o Argon2) al reemplazar el framework, migrando cada contraseña en el siguiente inicio de sesión.",
     "30 días (límite de intentos); D5 – F3 (hash)", "Prueba de intentos fallidos repetidos y revisión del formato de hash."],
    ["V-18", "No se registran los inicios de sesión fallidos (OWASP A09).",
     "No se encontró ese registro en el código propio del servicio Seguridad. Reportado también por SoftCaribbean.",
     "Alta",
     "Registrar cada intento fallido con usuario, IP y apiTraceId, enviarlo a CloudWatch y alertar por fuerza bruta (D14).",
     "30 días", "Intento fallido visible en los registros y alarma de fuerza bruta probada."],
    ["V-19", "Sanitización de Angular deshabilitada, expresiones regulares vulnerables a DoS y enlaces sin rel=\"noopener\".",
     "12 usos de bypassSecurityTrust en el front y 1 enlace con target=\"_blank\" sin noopener. Reportado por SoftCaribbean (análisis de SonarQube).",
     "Media",
     "Justificar o eliminar cada bypassSecurityTrust y validar el contenido de origen; corregir las expresiones regulares; agregar rel=\"noopener\".",
     "90 días", "Análisis estático del pipeline (D11) sin estos hallazgos."],
]

# Estado de remediación por hallazgo al 10/12/2026 (UTC). Categorías:
#   "Solucionado"        = corregido, desplegado y verificado en producción.
#   "Solucionado parcial"= la parte bajo control de ZetaWifi está desplegada en producción; queda un tramo
#                          dependiente de otro frente (rotación/ops, gestor de secretos, pentest D9 o salto de framework).
#   "Abierto"            = sin desplegar (en diseño, en desarrollo o a coordinar con la ESU/terceros).
ESTADO = {
    "V-01": ("Solucionado", "Cerrado en PROD: Apache bloquea /smmng/* y /v3/api-docs y la flota (7 cores + gateway) quedó ligada a loopback (R-05, 06/12/2026); exposure.include=health aplicado en producción el 10/12/2026 (#34) y springdoc deshabilitado; las credenciales de servicio y la clave JWT se rotaron el 09/12/2026 (SC-08)."),
    "V-02": ("Solucionado", "Cerrado en PROD el 10/12/2026 (#35/SC-35): la base de datos de producción dejó de ser pública (PubliclyAccessible=false) y su grupo de seguridad 5432 solo admite el peering; el acceso administrativo es por túnel SSH. Deja de ser el pendiente crítico."),
    "V-03": ("Solucionado parcial", "R-14 06/12/2026: .gitignore raíz + des-trackeo de artefactos. Secretos rotados y externalizados como ${...} en smpa.env el 09/12/2026 (SC-08), por lo que los valores expuestos en el historial quedaron inválidos. Pendiente: limpiar el historial de git."),
    "V-04": ("Abierto", "Corrección lista en el código del front (DT-08), pendiente de despliegue del front (D6)."),
    "V-05": ("Abierto", "Cifrado al restaurar en PostgreSQL 17 (D5 – F0); TLS obligatorio a 30 días."),
    "V-06": ("Abierto", "Ventana de mantenimiento / paso a EFS (D2)."),
    "V-07": ("Abierto", "MFA y mínimo privilegio del usuario IAM, a coordinar."),
    "V-08": ("Abierto", "R-08. Es política del balanceador; se coordina aparte."),
    "V-09": ("Solucionado", "R-07 desplegado y verificado en PROD 06/12/2026: las 6 cabeceras llegan por https://parqueautomotor.esu.com.co; Server sin versión; nodo healthy en ambos TG."),
    "V-10": ("Abierto", "WAF/GuardDuty/Security Hub/Inspector y logs del ALB (90 días)."),
    "V-11": ("Abierto", "Credenciales desde gestor de secretos y reemplazo del cifrado en smpa-commons (D5 – F3)."),
    "V-12": ("Abierto", "Rol de instancia propio con permisos mínimos (90 días)."),
    "V-13": ("Abierto", "Retiro con snapshot y aprobación de la ESU (D2, Etapa 0)."),
    "V-14": ("Abierto", "Habilitar DeletionProtection en RDS y ALB (30 días)."),
    "V-15": ("Solucionado parcial", "Backend remediado y DESPLEGADO EN PROD: aislamiento por organización en OT y usuarios (R-02/R-04, 06/12/2026, verificado por rol) y en entidades (R-02, 07/12/2026); se apoya en el enforcement del token (R-01). Auditoría de acceso y tablero acotado desplegados el 10/12/2026 (SC-13 #24). El pentest del D9 confirmó el aislamiento salvo el hallazgo PT-H1 (BFLA: un rol TALLER puede listar usuarios por seg/findEntriesUsuario, autorización solo en OT). Pendiente: el bloqueo general espera la decisión de la ESU sobre las organizaciones duplicadas."),
    "V-16": ("Solucionado parcial", "Clave JWT rotada y externalizada como ${...} en smpa.env el 09/12/2026 (SC-08). Pendiente: trasladarla a un gestor de secretos gestionado (D13)."),
    "V-17": ("Solucionado", "DESPLEGADO EN PROD el 10/12/2026 (SC-16): contraseñas con hash BCrypt (#27), límite de intentos por IP (#28) sobre el bloqueo temporal ya existente (R-11, 06/12/2026) y auditoría de fallos (#29). La cuenta osp (n_id 1) quedó deshabilitada."),
    "V-18": ("Solucionado parcial", "Auditoría de intentos fallidos de inicio de sesión desplegada en producción el 10/12/2026 (SC-16 #29). Pendiente: enviar el registro a CloudWatch y la alarma de fuerza bruta (D14)."),
    "V-19": ("Abierto", "Justificar/eliminar bypassSecurityTrust y corregir regex; se valida en el pipeline (D11)."),
}

# ---- Portada ----
for _ in range(2):
    p("")
p("INFORME DE REMEDIACIÓN DE VULNERABILIDADES", jc="center", after=200, b=True, sz=32, color=AZUL)
p("SMPAutomotor", jc="center", after=60, b=True, sz=30)
p("Sistema de Mantenimiento del Parque Automotor", jc="center", after=600, sz=24)
table(["Campo", "Valor"], [
    ["Cliente", "ESU – Empresa para la Seguridad y Soluciones Urbanas"],
    ["Contrato", "Componente 3: Remediación y Actualización de Aplicativos – Parque Automotor"],
    ["Entregable", "D7 – Informe de remediación de vulnerabilidades y validación posterior"],
    ["Versión", "1.3 – Diagnóstico, plan de remediación, cruce con el diagnóstico de SoftCaribbean y estado de ejecución al 10/12/2026"],
    ["Fecha", "14 de diciembre de 2026"],
    ["Elaborado por", "ZetaWifi S.A.S."],
    ["Anexos", "evidencia/vulnerabilidades-dependencias.csv y resultados del análisis de dependencias"],
    ["Clasificación", "CONFIDENCIAL – Contiene información de seguridad. Distribución restringida."],
], [1, 3])
page_break()

h1("Control de cambios")
table(["Fecha", "Versión", "Descripción", "Autor"], [
    ["27/10/2026", "1.0", "Diagnóstico propio (configuración, infraestructura, código y dependencias), plan de remediación y matriz de validación. Pendiente: incorporar los hallazgos de los diagnósticos de los contratos 202400136, 202400137 y 202400138.", "ZetaWifi S.A.S."],
    ["03/11/2026", "1.1", "Incorporación del diagnóstico de SoftCaribbean S.A. (octubre de 2024) que corresponde a los contratos 202400136, 202400137 y 202400138 (sección 6); nuevos hallazgos V-15 a V-19; V-01 verificado de nuevo; V-04 con corrección lista.", "ZetaWifi S.A.S."],
    ["07/12/2026", "1.2", "Estado de ejecución de la remediación: V-09 cerrado en producción; V-01, V-03, V-15 y V-17 en solucionado parcial (parte desplegada en producción). Matriz de validación (sección 7) diligenciada con el estado real y nueva sección 7.2 con las remediaciones desplegadas en producción (olas 1–2) alineada con el Plan de Remediación. Sección 6 actualizada: SC-02 cerrado, SC-13/A06/A07 reclasificados a solucionado parcial.", "ZetaWifi S.A.S."],
    ["14/12/2026", "1.3", "Avance de la ola 3 (09–10/12/2026): V-02 (base de datos pública) CERRADO en producción (SC-35, 10/12); V-01 y V-17 pasan a solucionado (Actuator=health #34, BCrypt y límite por IP SC-16); secretos y clave JWT rotados (SC-08, 09/12); auditoría de fallos de login (V-18, #29) y aislamiento/auditoría de OT (V-15, SC-13 #24) desplegados; pentest del D9 ejecutado (10/12) con el hallazgo PT-H1. Sección 6 actualizada (SC-03/T4 en producción, SC-13/SC-15/SC-16 avanzados) y nueva sección 7.3 con las remediaciones de la ola 3. V-02 deja de ser el pendiente crítico.", "ZetaWifi S.A.S."],
], [1.2, 0.8, 4.5, 1.8])
h2("Revisión y aprobación")
table(["Rol", "Nombre", "Firma", "Fecha"], [
    ["Elaboró (contratista)", "Jhon Barrera – ZetaWifi S.A.S.", "", ""],
    ["Revisó (ESU)", "", "", ""],
    ["Aprobó (ESU)", "", "", ""],
], [1.6, 2.6, 1.6, 1.2])
page_break()
p("Contenido", jc="left", after=160, b=True, sz=28, color=AZUL)
toc()
page_break()

# ---- 1 ----
h1("1. Introducción")
h2("1.1 Propósito y alcance")
p("El contrato exige \"implementar las acciones necesarias para cerrar vulnerabilidades críticas identificadas en los diagnósticos realizados mediante los contratos 202400136-202400137-202400138\" y entregar un \"informe de remediación de vulnerabilidades y validación posterior\". Esta versión del informe:")
bullets([
    "Presenta un **diagnóstico propio** realizado el 27/10/2026 sobre la configuración, la infraestructura de AWS, el código y las dependencias de SMPAutomotor.",
    "Define el **plan de remediación** con prioridades y plazos según el acuerdo de niveles de servicio (D4, sección 6.4).",
    "Establece la **matriz de validación posterior**, que se diligencia a medida que se cierran los hallazgos.",
    "Cruza en la sección 6 los hallazgos del **diagnóstico de los contratos 202400136, 202400137 y 202400138** (SoftCaribbean S.A., octubre de 2024) con este diagnóstico y con su estado actual.",
])
h2("1.2 Metodología")
table(["Frente", "Método", "Herramienta"], [
    ["Dependencias del back end", "Extracción de las librerías empaquetadas en los 8 JAR desplegados y consulta de vulnerabilidades conocidas por paquete y versión.", "OSV.dev (base pública que integra GitHub Advisory, NVD y otras)"],
    ["Dependencias del front end", "Versiones instaladas de las 41 dependencias directas de producción.", "OSV.dev"],
    ["Infraestructura AWS", "Revisión de configuración en modo solo lectura.", "AWS CLI"],
    ["Exposición externa", "Solicitudes GET al sitio público para verificar cabeceras, protocolos y rutas expuestas. No se explotó ninguna vulnerabilidad ni se leyeron valores de credenciales.", "curl"],
    ["Código y configuración", "Revisión del código fuente y de los archivos de configuración del repositorio.", "Revisión manual y búsquedas"],
], [1.6, 3.6, 1.8], sz=15)
p("Este diagnóstico no reemplaza las pruebas de penetración ni el análisis SAST/DAST del entregable D9, que profundizarán en vulnerabilidades de lógica de la aplicación (autorización, inyección, manejo de sesión).")
h2("1.3 Escala de severidad")
table(["Severidad", "Criterio", "Plazo (D4)"], [
    ["Crítica", "Explotable de forma remota con impacto alto en confidencialidad, integridad o disponibilidad; o exposición directa de datos o credenciales.", "Mitigación en 72 horas; corrección en 7 días"],
    ["Alta", "Impacto alto con alguna condición previa, o debilidad que facilita un ataque grave.", "30 días"],
    ["Media", "Impacto moderado o explotación con condiciones restrictivas.", "90 días"],
    ["Baja", "Impacto menor o buenas prácticas.", "Siguiente ciclo planificado"],
], [1, 4.2, 1.8])
p("En las dependencias se usa la severidad publicada por GitHub Advisory (CVSS). Cada vulnerabilidad crítica se evalúa además según su **aplicabilidad** en la configuración real de SMPAutomotor.")

# ---- 2 ----
page_break()
h1("2. Resumen ejecutivo")
crit_cfg = sum(1 for r in CONFIG if r[3] == "Crítica"); alta_cfg = sum(1 for r in CONFIG if r[3] == "Alta")
media_cfg = sum(1 for r in CONFIG if r[3] == "Media"); baja_cfg = sum(1 for r in CONFIG if r[3] == "Baja")
table(["Frente", "Críticas", "Altas", "Medias", "Bajas", "Total"], [
    ["Configuración e infraestructura", str(crit_cfg), str(alta_cfg), str(media_cfg), str(baja_cfg), str(len(CONFIG))],
    *[[f"Dependencias – {k} ({v['paquetes']} paquetes)", str(v.get("CRITICAL", 0)), str(v.get("HIGH", 0)), str(v.get("MEDIUM", 0)), str(v.get("LOW", 0)), str(v["total"])] for k, v in RES.items()],
], [2.8, 0.8, 0.8, 0.8, 0.8, 0.8], sz=15)
p("**Avance al 10/12/2026 (UTC).** De los 19 hallazgos de configuración, infraestructura y código: **4 solucionados** y verificados en producción (V-01, V-02, V-09, V-17), **4 solucionados parcialmente** con la parte bajo control de ZetaWifi ya desplegada en producción (V-03, V-15, V-16, V-18) y **11 abiertos** (en diseño, en desarrollo o a coordinar con la ESU/terceros). El detalle por hallazgo está en la matriz de validación (sección 7) y las remediaciones desplegadas en las secciones 7.2 y 7.3. El estado de los hallazgos que requerían acción inmediata:")
bullets([
    "**V-02** (base de datos accesible desde Internet): **cerrado en producción** el 10/12/2026 (SC-35) — la base dejó de ser pública (PubliclyAccessible=false) y su grupo de seguridad 5432 solo admite el peering; el acceso administrativo es por túnel SSH. Era el principal pendiente crítico y queda resuelto.",
    "**V-01** (endpoints de gestión públicos): **cerrado en producción** — bloqueo en Apache y flota en loopback (R-05, 06/12), exposure.include=health aplicado el 10/12 (#34) y credenciales/JWT rotadas el 09/12 (SC-08).",
    "**V-17** (contraseñas sin sal, OWASP A07): **cerrado en producción** el 10/12 (SC-16) — hash BCrypt, límite de intentos por IP y auditoría de fallos; la cuenta osp quedó deshabilitada.",
    "**V-15** (acceso entre organizaciones, OWASP A01): **backend remediado y desplegado en producción** (R-01/R-02/R-04) con auditoría y tablero acotado (SC-13 #24, 10/12). El pentest del D9 confirmó el aislamiento salvo PT-H1 (BFLA en seg); el bloqueo general espera la decisión de la ESU sobre organizaciones duplicadas.",
    "**Dependencias (V-12/A06):** Tomcat 9.0.124, log4j 2.24.3, snakeyaml 1.33 y driver PostgreSQL en los 7 cores, más Spring Boot 3.3.13 en el gateway, **desplegados en producción** (R-12 fases 1/2/3); el 10/12 se cambiaron además 3 librerías por el escaneo OSV (SC-15 #26). Quedan residuales que solo se cierran con el salto de framework mayor (Spring 5.1/Hibernate 5.4 en los cores; rama SB 3.4/3.5 en el gateway).",
])

# ---- 3 ----
page_break()
h1("3. Hallazgos de configuración, infraestructura y código")
table(["ID", "Hallazgo", "Severidad", "Plazo"], [[r[0], r[1], r[3], r[5]] for r in CONFIG], [0.6, 4.4, 0.9, 1.4], sz=15)
for r in CONFIG:
    p(f"**{r[0]} · {r[1]}**", jc="left", after=60, keep=True)
    table(["Campo", "Detalle"], [
        ["Severidad", r[3]],
        ["Evidencia", r[2]],
        ["Remediación", r[4]],
        ["Plazo", r[5]],
        ["Validación", r[6]],
    ], [1.3, 5.7], sz=15)

# ---- 4 ----
page_break()
h1("4. Vulnerabilidades en dependencias")
h2("4.1 Resumen por componente")
table(["Componente", "Paquetes vulnerables", "Críticas", "Altas", "Medias", "Bajas", "Total"],
      [[k, str(v["paquetes"]), str(v.get("CRITICAL", 0)), str(v.get("HIGH", 0)), str(v.get("MEDIUM", 0)), str(v.get("LOW", 0)), str(v["total"])] for k, v in RES.items()],
      [2.1, 1.1, 0.8, 0.7, 0.8, 0.7, 0.8], sz=15)
p("El detalle completo (paquete, versión, identificador, CVE, severidad, versión que corrige y servicios afectados) está en evidencia/vulnerabilidades-dependencias.csv.")
h2("4.2 Vulnerabilidades críticas y aplicabilidad")
table(["Componente", "Paquete y versión", "Vulnerabilidad", "Aplicabilidad en SMPAutomotor"], [
    ["Microservicios", "jackson-databind 2.9.9", "12 CVE de deserialización polimórfica (p. ej. CVE-2019-14379, CVE-2020-8840)", "Requieren tipado polimórfico por defecto; no se encontró en el código propio, pero el framework SM no se puede revisar. Probabilidad baja, impacto alto."],
    ["Microservicios", "tomcat-embed-core 9.0.39", "7 CVE, entre ellas CVE-2025-24813 (posible ejecución remota)", "CVE-2025-24813 requiere escritura habilitada en el servlet por defecto (no es la configuración por defecto). Otras afectan autenticadores que la aplicación no usa. Probabilidad baja."],
    ["Microservicios", "spring-beans / spring-webmvc 5.1.19", "CVE-2022-22965 (Spring4Shell)", "Requiere Java 9 o superior y despliegue WAR; los servicios corren con Java 8 como JAR ejecutable. No explotable en la configuración actual."],
    ["Microservicios", "spring-web 5.1.19", "CVE-2016-1000027", "Aplica solo con HTTP Invoker, que no se usa en el código propio."],
    ["Microservicios", "spring-security 5.1.13", "CVE-2022-22978, CVE-2024-38821, CVE-2026-22732", "Dependen de la configuración de seguridad, que está dentro del framework SM. Se verifica en las pruebas de penetración (D9)."],
    ["Microservicios", "spring-boot-actuator-autoconfigure 2.1.18", "CVE-2023-20873", "Aplica a Cloud Foundry; no aplica. El riesgo real del actuator es V-01."],
    ["Microservicios", "postgresql 42.2.19", "CVE-2024-1597 (inyección SQL)", "Requiere preferQueryMode=simple, que no está configurado. No explotable con la configuración actual."],
    ["Microservicios", "liquibase-core 3.6.3", "CVE-2022-0839 (XXE)", "Requiere procesar changelogs de origen no confiable. No aplica."],
    ["API Gateway", "netty-handler 4.1.110 / spring-webflux 6.1.8", "CVE-2026-75595, CVE-2026-47892", "Aplicabilidad parcial en el gateway; se corrige con la actualización menor de Spring Boot y Spring Cloud (D5)."],
    ["Front end", "crypto-js 3.3.0", "CVE-2023-46233, CVE-2026-71851", "Solo se usa en el código de demostración de la plantilla (mock-api). Se elimina con DT-21 (D6)."],
    ["Front end", "jspdf 2.5.1", "CVE-2025-68428, CVE-2026-31938", "La primera afecta solo a ejecuciones en Node.js (no en el navegador). La segunda (inyección HTML) aplica si se generan PDF con datos del usuario."],
], [1, 1.5, 1.8, 2.7], sz=14)
p("Aunque varias vulnerabilidades críticas no son explotables en la configuración actual, su presencia es un riesgo: un cambio de configuración puede activarlas y su existencia es un hallazgo en cualquier auditoría. Se eliminan con las fases F1, F4 y F5 del plan de actualización (D5).")

# ---- 5 ----
page_break()
h1("5. Plan de remediación")
table(["Ola", "Plazo", "Acciones", "Hallazgos"], [
    ["1. Contención", "72 horas", "Bloquear en Apache las rutas de gestión y documentación del API; cerrar la regla 0.0.0.0/0 de la base de datos; desplegar la corrección del log del token en el front; activar MFA en el usuario IAM; confirmar V-15 con la prueba PT-01 del D9.", "V-01, V-02, V-04, V-07, V-15"],
    ["2. Cierre de lo crítico", "7 días", "exposure.include=health en los 7 servicios; rotación de credenciales entre microservicios, de base de datos y de la clave JWT; PubliclyAccessible=false; corrección del control de acceso por organización.", "V-01, V-02, V-03, V-15, V-16"],
    ["3. Endurecimiento", "30 días", "TLS 1.2+ en el balanceador; cabeceras de seguridad; TLS obligatorio hacia la base de datos; gestor de secretos; parches de dependencias dentro de la línea actual (D5 – F1); protección contra eliminación; límite de intentos de inicio de sesión y registro de intentos fallidos.", "V-03, V-05, V-08, V-09, V-14, V-17, V-18, dependencias"],
    ["4. Plataforma", "90 días", "WAF, GuardDuty, Security Hub, Inspector y logs del ALB; cifrado de volúmenes; rol de instancia propio; retiro de recursos heredados; correcciones de seguridad del front.", "V-06, V-10, V-12, V-13, V-19"],
    ["5. Actualización", "Según D5", "Base de datos cifrada en PostgreSQL 17; framework propio con hash de contraseñas con sal; Java 21, Spring Boot 4 y Angular 22.", "V-05, V-11, V-17, dependencias"],
], [1.2, 0.9, 3.7, 1.2], sz=15)
p("Cada acción sobre producción se ejecuta según la gestión de cambios del D4 (aprobación de la ESU, ventana, respaldo y reversión). La ola 1 se puede ejecutar como cambio de emergencia por la exposición activa de V-01 y V-02.")
h2("5.1 Mitigación inmediata de V-01 (referencia)")
p("Regla para el virtual host del API en Apache (puerto 31945), que deja pasar solo el health check usado por el balanceador:")
for linea in [
    "RewriteRule ^/api/v[12]/[a-z]+/smmng/(?!health$) - [F]",
    "RewriteRule ^/api/v[12]/[a-z]+/(v3/api-docs|swagger-ui) - [F]",
]:
    p(linea, jc="left", after=40, font="Courier New", sz=17)
p("Después de aplicarla se valida que las rutas respondan 403, que /smmng/health siga respondiendo al balanceador y que la aplicación funcione con normalidad.")

# ---- 6 ----
h1("6. Diagnóstico de los contratos 202400136, 202400137 y 202400138")
p("El diagnóstico de estos contratos es el informe \"Hallazgos y recomendaciones por áreas del aplicativo ESU – Parque Automotor\" de SoftCaribbean S.A. (versión 1, octubre de 2024). Abarca arquitectura, base de datos, código fuente, SonarQube, pruebas de carga y monitoreo, automatización de pruebas, OWASP Top 10, pruebas unitarias y usabilidad. La tabla relaciona cada hallazgo con este informe y con el registro de deuda técnica (D6), y da su estado al 10/12/2026 (UTC) según la revisión del código, la infraestructura actual y las remediaciones desplegadas (sección 7.2).")
table(["ID", "Área", "Hallazgo de SoftCaribbean (severidad)", "Relación", "Estado al 10/12/2026"], [
    ["SC-01", "Arquitectura", "Dependencia de las librerías privadas SM de OSP International (sin severidad).", "DT-01; D5 – F3", "Vigente. Decisión: reemplazo directo por smpa-commons (D5)."],
    ["SC-02", "Base de datos", "PostgreSQL 11 deprecado (Alta); recomienda la versión 16.", "DT-02; D5 – F0", "Cerrado: producción actualizada a 17.11 el 08/11/2026 sin diferencias; se adoptó 17 por su soporte hasta 2030."],
    ["SC-03", "Base de datos", "Índices faltantes (Alta) y consultas sin filtro en el tablero y en conteos generales (Media).", "DT-31; REN-03/T4", "Solucionado (índices). El catálogo de repuestos por tipo de vehículo (consulta T4, 2,7 M de filas) se optimizó con índices GIN pg_trgm y reescritura a subconsulta IN; desplegado en producción el 08/12/2026 (conteo ×10 con Bitmap Index Scan). Además se creó el índice faltante de smpaot_trazabilidadot por FK n_otid. Queda como mejora el límite/precálculo de los conteos del tablero."],
    ["SC-04", "Base de datos", "Campos no utilizados en smparep_repuesto y smparep_serie; llaves foráneas faltantes en smpaot_ordentrabajo (Baja).", "DT-32", "Vigente; no verificado en detalle."],
    ["SC-05", "Base de datos", "Sin Multi-AZ (Media); respaldos adecuados que deben revisarse periódicamente (Baja).", "D2 – Etapa 1; D4", "Vigente: la base sigue en una sola zona; respaldos automáticos de 7 días."],
    ["SC-06", "Código", "Java 8 y Angular 13 desactualizados; recomienda Java 21 y Angular 18.", "DT-05, DT-07; D5 – F4/F5", "Vigente. Objetivo: Java 21 y Angular 22 (Angular 18 ya salió de soporte)."],
    ["SC-07", "Código", "Segmentación excesiva del back end; compilación que depende de VPN y repositorios locales.", "DT-01, DT-20; D11, D18", "Vigente: las librerías SM se instalan a mano; el D11 prevé publicarlas en el repositorio institucional."],
    ["SC-08", "Código", "Prácticas de seguridad por mejorar en la gestión de credenciales y la autenticación.", "V-03, V-11; D13", "Solucionado parcial: el 09/12/2026 se rotaron la clave JWT, la clave de servicio y la clave de base de datos, externalizadas como ${...} en smpa.env (R-14/SC-08 propio). Pendiente: gestor de secretos gestionado (D13)."],
    ["SC-09", "SonarQube", "NullPointerException por getBody() sin validar, excepciones inútiles, comparaciones entre String y envolventes, FileWriter sin cerrar.", "DT-33, DT-18", "Solucionado parcial: el 09/12/2026 se desplegó el fix de nulos en getBody() de Media (y en OT/Reportes/Seguridad) por intercambio de clase. Pendiente: los flujos de archivo sin try-with-resources."],
    ["SC-10", "SonarQube", "Sanitización de Angular deshabilitada, expresiones regulares vulnerables a DoS, enlaces sin rel=\"noopener\".", "V-19", "Solucionado parcial: el 09/12/2026 se desplegaron el fix de ReDoS en repuestos (#17) y rel=\"noopener\" (#18) en el front. Pendiente: retirar los 12 usos de bypassSecurityTrust (V-19)."],
    ["SC-11", "Carga y monitoreo", "Estable a 100 solicitudes por minuto y degradado a 200; base de datos db.t3.micro con 4–9 % de RAM libre; caída del servicio de OT en la prueba 1.", "D2, D3", "Superado por el cambio de infraestructura: hoy db.t3.medium y EC2, con picos atendidos de 865 solicitudes por minuto y CPU ≈ 1 % (D2). Nuevas pruebas según el D3."],
    ["SC-12", "Automatización", "Sin scripts de pruebas automatizadas; recomienda Playwright.", "DT-10; D10", "Vigente; el D10 adopta Playwright."],
    ["SC-13", "OWASP A01", "Usuarios sin privilegios acceden a datos de otras organizaciones (Crítica).", "V-15; R-01/R-02/R-04; D9 PT-01", "Solucionado parcial: backend remediado y desplegado en producción (aislamiento por organización en OT, usuarios y entidades sobre la identidad del token), con auditoría de acceso y tablero acotado (#24, 10/12/2026). El pentest del D9 confirmó el aislamiento salvo PT-H1 (BFLA en seg/findEntriesUsuario). Pendiente: el bloqueo general espera la decisión de la ESU sobre organizaciones duplicadas."],
    ["SC-14", "OWASP A02", "JWT HS512 con clave corta guardada en archivos de propiedades (Alta).", "V-16, V-03", "Solucionado parcial: la clave JWT se rotó y externalizó como ${...} en smpa.env el 09/12/2026 (SC-08). Pendiente: gestor de secretos gestionado (D13)."],
    ["SC-15", "OWASP A06", "20 vulnerabilidades críticas en el back end y 6 en el front, en especial Spring y PostgreSQL (Crítica).", "V-12; Sección 4; R-12", "Solucionado parcial: R-12 fases 1/2/3 desplegadas en producción (Tomcat 9.0.124, log4j 2.24.3, snakeyaml 1.33, driver PostgreSQL y Spring Boot 3.3.13 en el gateway); el 10/12/2026 se cambiaron 3 librerías más por el escaneo OSV (#26) y se actualizaron las del front (SC-06, 0 críticas). Quedan residuales que exigen el salto de framework mayor."],
    ["SC-16", "OWASP A07", "Contraseñas sin sal (Alta); recomienda limitar los intentos fallidos.", "V-17; R-11; D8", "Solucionado: el 10/12/2026 se desplegó en producción el hash BCrypt de contraseñas (#27), el límite de intentos por IP (#28) y la auditoría de fallos (#29); la cuenta osp (n_id 1) quedó deshabilitada."],
    ["SC-17", "OWASP A09", "No se registran los inicios de sesión fallidos (Alta).", "V-18; D14", "Solucionado parcial: la auditoría de intentos fallidos se desplegó en producción el 10/12/2026 (#29). Pendiente: enviarlos a CloudWatch y la alarma de fuerza bruta (D14)."],
    ["SC-18", "Pruebas unitarias", "Cobertura promedio de 22,42 %; solo el subproyecto core tiene pruebas.", "DT-10; D10", "En corrección: todos los subproyectos tienen pruebas (309 pruebas, cobertura ≈ 44 %) y se ejecutan en la compilación (SC-12 #23/#30/#31, 09–10/12/2026)."],
    ["SC-19", "Usabilidad", "Sin diseño responsive; reorganizar el menú de maestros; búsqueda avanzada y validaciones; carga de facturas sin validar el tipo de archivo; imágenes que no se muestran; colores de gráficas.", "DT-34; D9 (carga de archivos)", "Solucionado parcial: el 10/12/2026 se desplegaron la lista blanca de tipo de archivo en la carga de facturas (#32) y la corrección de fotos de vehículo (#33). Pendiente: responsive, menú de maestros y colores de gráficas."],
], [0.6, 0.9, 2.3, 1.2, 2], sz=13)
p("**Diferencias con este diagnóstico:** el informe de SoftCaribbean no encontró problemas de configuración de seguridad (OWASP A05), mientras que este informe identifica la exposición de Actuator (V-01) y de la base de datos (V-02). Ambas quedaron cerradas en producción: Actuator con el bloqueo en Apache y exposure.include=health (V-01) y la base de datos con PubliclyAccessible=false y el grupo de seguridad restringido (V-02, SC-35, 10/12/2026). Por otro lado, el control de acceso roto (V-15) solo fue reportado por SoftCaribbean: su backend ya se remedió y desplegó en producción, con auditoría y tablero acotado, y el pentest del D9 lo confirmó salvo el hallazgo PT-H1.")

# ---- 7 ----
page_break()
h1("7. Matriz de validación posterior")
p("Se diligencia a medida que se cierra cada hallazgo. Una vulnerabilidad se considera **solucionada** cuando la prueba de validación se ejecuta con resultado satisfactorio en producción y la ESU revisa la evidencia; **solucionada parcial** cuando la parte bajo control de ZetaWifi ya está desplegada y verificada en producción pero resta un tramo dependiente de otro frente (rotación/ops, gestor de secretos, pentest del D9 o salto de framework).")
table(["ID", "Prueba de validación", "Estado", "Resultado / nota al 10/12/2026"],
      [[r[0], r[6], ESTADO[r[0]][0], ESTADO[r[0]][1]] for r in CONFIG] +
      [["DEP", "Nuevo análisis de dependencias: 0 críticas aplicables y 0 altas en componentes actualizados", "Solucionado parcial", "R-12 fases 1/2/3 desplegadas en producción (07/12/2026): Tomcat 9.0.124, log4j 2.24.3, snakeyaml 1.33, driver PostgreSQL y Spring Boot 3.3.13 en el gateway. Residuales abiertos (salto de framework mayor)."]],
      [0.55, 2.7, 1.25, 2.5], sz=13)

h2("7.1 Estado de ejecución al 10/12/2026")
p("Este informe dejó de ser únicamente diagnóstico y plan: recoge el avance real de la remediación. De los 19 hallazgos de configuración, infraestructura y código, **4 están solucionados** y verificados en producción (V-01, V-02, V-09, V-17), **4 solucionados parcialmente** con la parte bajo control de ZetaWifi desplegada y verificada en producción (V-03, V-15, V-16, V-18) y **11 abiertos**. Con el cierre de V-02 (base de datos pública, 10/12/2026) ya no quedan pendientes críticos de exposición. El riesgo de dependencias (sección 4) bajó con R-12 y el cambio de 3 librerías adicionales por el escaneo OSV (SC-15 #26). Cada cambio sobre producción se ejecutó según la gestión de cambios del D4 (respaldo y reversión disponibles) y sin tocar el balanceador, que quedó healthy en ambos grupos de destino. El avance se reporta además en el informe mensual (D17).")

h2("7.2 Remediaciones desplegadas en producción (olas 1–2)")
p("Las siguientes correcciones ya están en producción (clon Ubuntu detrás del ALB). El detalle técnico, las evidencias y los respaldos de reversión están en el Plan de Remediación y en la carpeta Evidencias-20261206.")
table(["Ref.", "Hallazgo / mejora", "Qué se desplegó", "Fecha (UTC)"], [
    ["R-01", "El API respondía sin token válido (SEG-10)", "Enforcement del token en los cores; la identidad sale del JWT validado (UserIdentityContext). Sin token → 401.", "06/12/2026"],
    ["R-02/R-04", "Sin aislamiento entre organizaciones y rol que no limita la consulta (V-15, SEG-14/15/17; OWASP A01)", "Confinamiento por organización sobre la identidad del token en OT, usuarios y entidades; verificado por rol (p. ej. ENTIDAD ve 2.299 vehículos, no 10.510).", "06–07/12/2026"],
    ["R-03", "La lista de usuarios devolvía el hash de contraseña (SEG-15a)", "findEntriesUsuario devuelve password=null; la edición y el re-login siguen funcionando.", "06/12/2026"],
    ["R-05", "Rutas de administración abiertas (V-01, SEG-04)", "Apache bloquea /smmng/* (salvo health) y /v3/api-docs; flota (7 cores + gateway) ligada a loopback.", "06/12/2026"],
    ["R-07", "Apache anuncia versión y faltan cabeceras (V-09, SEG-02/06)", "6 cabeceras de seguridad (HSTS, CSP, X-Frame-Options, etc.); Server sin versión.", "06/12/2026"],
    ["R-09", "Los errores mostraban detalle interno (SEG-05)", "Bean SafeErrorAttributes en los 7 cores: respuesta sin clase, traza ni listado de errores.", "06/12/2026"],
    ["R-10", "Enumeración de usuarios (SEG-09)", "Respuesta y tiempo unificados entre usuario inexistente y clave errada.", "06/12/2026"],
    ["R-11", "Sin bloqueo por intentos (V-17, SEG-08; OWASP A07)", "Bloqueo temporal: 5 fallos en 15 min → bloqueo 15 min, mensaje unificado; preserva R-10.", "06/12/2026"],
    ["R-12", "Dependencias (V-12/DEP, SEG-21; OWASP A06)", "Fases 1/2/3: Tomcat 9.0.124, log4j 2.24.3, snakeyaml 1.33, driver PostgreSQL en los 7 cores; Spring Boot 3.3.13 en el gateway.", "06–07/12/2026"],
    ["R-13", "MediaController construía la ruta con un dato del usuario (SEG-23)", "Guard validarRutaDentroDeBase: confina la ruta a la base; traversal → 404 sin entregar el archivo.", "06/12/2026"],
    ["R-14", "Posibles secretos en el repositorio (V-03, SEG-22)", ".gitignore raíz + des-trackeo de artefactos (06/12). Secretos rotados y externalizados como ${...} en smpa.env (09/12, SC-08), por lo que los valores del historial quedaron inválidos. Pendiente: limpiar el historial de git.", "06–09/12/2026"],
], [0.75, 2.5, 3.0, 0.9], sz=13)

h2("7.3 Remediaciones desplegadas en producción (ola 3, 09–10/12/2026)")
p("Segundo bloque de correcciones en producción, posterior a las olas 1–2. Cierra los dos pendientes críticos de exposición (V-01 y V-02) y endurece autenticación, archivos y dependencias. El detalle y las evidencias están en la carpeta de evidencias del Plan de Pruebas de la Plataforma.")
table(["Ref.", "Hallazgo / mejora", "Qué se desplegó", "Fecha (UTC)"], [
    ["SC-35 (#35)", "Base de datos accesible desde Internet (V-02)", "La RDS de producción dejó de ser pública (PubliclyAccessible=false) y su grupo de seguridad 5432 solo admite el peering; acceso administrativo por túnel SSH.", "10/12/2026"],
    ["#34", "Actuator y documentación aún expuestos (V-01)", "exposure.include=health en los 7 cores (drop-in de systemd) y springdoc deshabilitado; regex de Apache reforzada.", "10/12/2026"],
    ["SC-08", "Secretos y clave JWT en archivos de propiedades (V-03/V-16, SC-08/SC-14)", "Rotación de la clave JWT, la clave de servicio y la clave de base de datos; externalizadas como ${...} en smpa.env.", "09/12/2026"],
    ["SC-16 (#27/#28/#29)", "Contraseñas sin sal y sin control de fuerza bruta (V-17/V-18, SC-16/SC-17)", "Hash BCrypt de contraseñas, límite de intentos por IP y auditoría de fallos de inicio de sesión; cuenta osp (n_id 1) deshabilitada.", "10/12/2026"],
    ["SC-13 (#24)", "Acceso entre organizaciones (V-15, SC-13)", "Auditoría de acceso y tablero acotado sobre la identidad del token; el bloqueo general espera la decisión de la ESU sobre organizaciones duplicadas.", "10/12/2026"],
    ["SC-15 (#26)", "Componentes vulnerables (SC-15, OWASP A06)", "Cambio de 3 librerías del back end por el escaneo OSV; librerías del front actualizadas (0 críticas, SC-06).", "10/12/2026"],
    ["SC-19 (#32/#33)", "Carga de archivos sin validar y fotos que no se muestran (SC-19)", "Lista blanca de tipo de archivo en la carga de facturas y corrección de las fotos de vehículo.", "10/12/2026"],
    ["SC-09 (#17/#18)", "getBody() sin validar, ReDoS y enlaces sin noopener (SC-09/SC-10)", "Fix de nulos en Media/OT/Reportes/Seguridad, corrección del ReDoS en repuestos y rel=\"noopener\" en el front.", "09/12/2026"],
    ["T4/SC-03", "Catálogo de repuestos lento (REN-03, SC-03)", "Índices GIN pg_trgm + reescritura a subconsulta IN; índice faltante en smpaot_trazabilidadot (conteo ×10).", "08/12/2026"],
], [0.9, 2.4, 2.95, 0.9], sz=13)
p("**Validación por pentest (D9):** el 10/12/2026 se ejecutó la prueba de penetración sobre la réplica. Resultado: 1 hallazgo Alto (PT-H1, BFLA en seg/findEntriesUsuario), 2 Medios (CSP permisiva y vigencia del certificado) y confirmación de que el filtro de OT no es inyectable. El informe se entrega como D9.")
p("**Pendientes prioritarios (abiertos):** ya no hay pendientes críticos de exposición. Quedan V-05/V-06 (cifrado), V-07/V-12 (IAM/rol), V-08 (TLS del balanceador), V-10 (WAF y detección), V-04/V-19 (correcciones del front), la limpieza del historial de git (V-03) y el traslado de la clave JWT a un gestor de secretos gestionado (V-16). Varios dependen del gestor de secretos (D13) o del plan de actualización (D5).")
p("")
p("")

finish("Informe de Remediación de Vulnerabilidades v1.3 - SMPAutomotor")
