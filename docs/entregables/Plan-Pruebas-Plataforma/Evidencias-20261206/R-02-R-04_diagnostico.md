# R-02 / R-04 — Diagnóstico de la capa de consulta (2026-12-06)

Confirmado por análisis de código (solo lectura). Ambos hallazgos comparten la misma
causa raíz: **los listados filtran exclusivamente por valores que vienen del cuerpo de
la petición (controlados por el cliente); ninguno deriva la organización del token en el
servidor.**

## Hecho clave habilitante
- El **JWT solo transporta** `username` (email) + **rol** (código). **No lleva organización.**
  Generación en `smpa-seguridad .../SeguridadController.java` (`tokauth`, ~:1419-1520):
  authorities = solo código de rol (:1445); orgId/tenant/entidadId/tallerId se devuelven en
  el **cuerpo** del login (:1459-1517), no en el token → el front los reenvía en cada
  petición = valor forzable por el cliente.
- No se usa `SecurityContextHolder` en ningún core. La identidad del usuario no queda en el
  contexto de Spring. `AuthenticateTokenFilter` (R-01) **valida** el token pero no extrae ni
  publica username/rol/organización.

## R-02 — Listado de OTs (smpa-ot)
- `findItemsOrdenesTrabajo` / `countItemsOrdenesTrabajo` / `findAllItemsOrdenesTrabajo`
  (OtController.java ~:1854-1905). Filtro = `ItemsOtsParameter` (body): fecha, estados,
  `contratoId`, `entidadId`, `tallerId`, tipo, texto. **Sin campo de organización.**
  `buildWhere(...)` (~:2021-2059): entidad/taller salen del body; si el cliente los omite,
  no hay cláusula que restrinja → devuelve ítems de todas las organizaciones.
- `getReportesDashboard` (~:2125) con `buildWhereDashboard` (~:2223-2255): mismo patrón.
- `findEntriesOrdenTrabajo` (CRUD genérico, :175) usa `parameter.getFilterList()` del cliente.
- Única consulta con filtro de organización: `consultarContratos` →
  `contratoRepository.findByOrganizacionId(parameter.getOrganizacionId())` — pero el
  `organizacionId` **lo pone el cliente en el body** (ConsultarContratosParameter) → forzable.

## R-04 — Listado de usuarios (smpa-seguridad)
- `findEntriesUsuario` / `countUsuario` (SeguridadController.java ~:542-563) →
  business (~:679-713) → service (~:242-253) → DAO `SmpasegSeguridadDaoImpl`
  (`getCriteriaForUsuarioCompositeFilter`, ~:443-451) que itera SOLO sobre el `filterList`
  del body. Bloques USER-CONTENT vacíos: **no hay criterio fijo de organización.**
- Existe el filtro opcional `USUARIO_ORGANIZACION = "organizacionId"` pero solo se aplica si
  el cliente lo envía → un rol Taller que no lo mande lista usuarios de todas las orgs.

## Qué se necesita para remediar sin confiar en el cliente
1. **Publicar la identidad del usuario server-side:** extender `AuthenticateTokenFilter`
   (ya presente en los 7 cores) para extraer `getUsernameFromToken` + `getRolesFromToken`
   del token ya validado y dejarlos en un contexto por-request (request attribute/ThreadLocal).
2. **Resolver la organización del usuario en el servidor** (consulta a BD por email; en OT,
   vía la tabla usuario↔organización o un llamado a seguridad), NO desde el body.
3. **Forzar el filtro de organización** en `buildWhere`/`buildWhereDashboard` (OT) y en
   `getCriteriaForUsuarioCompositeFilter`/filterList (usuarios), **ignorando** cualquier
   organización enviada por el cliente. El filtro del cliente solo puede estrechar.
4. Para roles con alcance multi-organización (p.ej. administrador ESU) respetar su alcance;
   para Taller/Entidad, confinar a su organización.

## Naturaleza y riesgo
- **Es desarrollo, no parche en caliente.** Cambia la lógica de consulta (SQL nativo en OT,
  Criteria de Hibernate en seguridad) y requiere **recompilar los jars** y **regresión por rol**
  en réplica antes de prod. No se puede inyectar una sola clase como en R-01.
- Alcance mínimo viable: OT (listado de ítems/dashboard) + seguridad (listado de usuarios).
  Otros cores (entidades, repuestos, media, parámetros, reportes) pueden tener listados
  equivalentes a revisar en una segunda pasada.
