# Resumen de cambios — Parque Automotor (SMPA)

> Documento generado el **2026-07-06** a partir del diff del branch `main` frente al último commit (`58679f9 bug fix`).
> Cubre el trabajo aún **sin commitear** en el working tree.
>
> Alcance global: **489 archivos** modificados (~**+49.261 / −40.396** líneas), repartidos entre el
> backend Java (microservicios AppBuilder) y algunos ajustes de front/gateway.

---

## 1. Visión general

El proyecto es un conjunto de microservicios Java (patrón AppBuilder de OSP International)
para gestión de parque automotor / taller. Los cambios de esta tanda añaden **nuevas entidades
de negocio, servicios y validaciones** a casi todos los módulos, siendo **seguridad** y **OT
(órdenes de trabajo)** los de mayor impacto.

Módulos afectados: `smpa-seguridad`, `smpa-ot`, `smpa-parametros`, `smpa-reportes`,
`smpa-repuestos`, `smpa-entidades`, `smpa-media` y `smpa-apigateway`.

---

## 2. Cambios por módulo

### 2.1 Seguridad (`smpa-seguridad`) — mayor impacto
Refactor y ampliación grande del núcleo de seguridad. `SmpasegSeguridadDaoImpl` se reduce
~2.352 líneas (limpieza/reorganización) y `SeguridadServiceImpl` crece ~575 líneas.

Nuevas entidades de dominio:
- **`SmpasegOrganizacion`** — soporte de organizaciones/organismos (multi-tenant).
- **`SmpasegPermisoRol`** — relación permiso ↔ rol.
- **`SmpasegAuditoriaUsuarios`** — auditoría de usuarios (listar/contar por filtros).
- **`SmpasegCategoriaTaller`** — categorías de taller (CRUD completo: create, save,
  validate, delete, `canDelete`, count, findEntries).

Nuevos repositorios: `SmpasegOrganizacionRepository`, `SmpasegPermisoRepository`.
Ampliación de `SeguridadService` / `SmpasegSeguridadDao` con métodos de auditoría y
categoría de taller. Nuevos mensajes de excepción en `messages-service_es.properties`.

### 2.2 Órdenes de Trabajo (`smpa-ot`)
Nuevas entidades y flujos:
- **`SmpaotContrato`** y **`SmpaotContratoSla`** — contratos y sus SLA (con `SaveSlaListParameter`,
  `ConsultarContratosParameter`, responses asociadas).
- **`SmpaotTipoMantenimiento`** — tipos de mantenimiento.
- **Parámetros nuevos**: `ActualizarDatosVehiculoParameter`, `ActualizarPresupuestoParameter`.
- Nuevos estados/categorías de presupuesto y OT (p. ej. `pendiente_aprobar_entidad`,
  `categoriapresupuesto.taller_entidad`).
- Repositorios: `SmpaotContratoRepository`, `SmpaotContratoSlaRepository`,
  `SmpaotTipoMantenimientoRepository`.

### 2.3 Parámetros (`smpa-parametros`)
- **`SmpaparFestivos`** — calendario de festivos (entidad + repositorio + responses).
- **`CalcularAnsParameter`** — cálculo de ANS/SLA (días hábiles considerando festivos).

### 2.4 Reportes (`smpa-reportes`)
- **`SmpadataReportes`** + `GenerarReporteParameter` / `GenerarReporteData` — generación de reportes.
- **Notificaciones**: `SmpadataNotificacion`, `SmpadataSuscripcionTema`, `SmpadataTema`,
  `SmpadataMensaje`, con parámetros de suscripción y cambio de estado.
- **`EnviarNotificacionEmailParameter`** — envío de notificaciones por email.
- Nuevos enums de tipo de notificación: `SmpadataTipoNotificacion`, `SmpadataEMAIL`, `SmpadataWEB`.

### 2.5 Repuestos (`smpa-repuestos`)
Nuevo modelo de catálogo:
- **`SmparepMarca`**, **`SmparepSerie`**, **`SmparepSistema`**, **`SmparepSubsistema`**,
  **`SmparepTipoVehiculo`**, **`SmparepTipoRepuesto`**.
- Relaciones **`SmparepRepuestosPorTipoVehiculo`** y **`SmparepServiciosPorTipoVehiculo`**.
- Parámetros de búsqueda `BuscarRepuestoParameter`, `BuscarServicioParameter`.

### 2.6 Entidades (`smpa-entidades`) y Media (`smpa-media`)
- Ajustes en `SmpaentEntidad` / `SmpaentVehiculo` y nuevo `SmpaentEntidadesDataModelUtil`.
- Media: nuevo `SmpamedMediaDataModelUtil` y validación de código duplicado.

### 2.7 API Gateway (`smpa-apigateway`)
- Ajustes en `ApigatewayCoreMain` (arranque/configuración del gateway).

---

## 3. Temas transversales
- **Validación de código único**: nuevo mensaje `exception.code_duplicated` en varios módulos
  (entidades, media, ot) para evitar códigos repetidos.
- **Tests ampliados**: crecen notablemente las suites de pruebas, sobre todo
  `SmpasegSeguridadServiceTest` (+~1.911 líneas) y las de OT.
- **Ruido de fin de línea (CRLF/LF)**: varios `CHANGELOG.md`, `README.md` y `.properties`
  aparecen como modificados solo por cambio de terminación de línea, sin contenido nuevo.
  Conviene normalizar con `.gitattributes` antes de commitear para no ensuciar el diff.

---

## 4. Estado y recomendaciones
- Los cambios están **sin commitear** y los `CHANGELOG.md` de cada módulo **siguen vacíos**
  (plantilla AppBuilder). Este documento suple esa falta de forma temporal.
- Sugerencias antes de subir:
  1. Añadir un `.gitattributes` (`* text=auto`) para eliminar el ruido CRLF/LF.
  2. Rellenar los `CHANGELOG.md` por módulo con las secciones Added/Changed/Fixed.
  3. Dividir en commits temáticos (seguridad, ot, reportes, repuestos…) en lugar de un
     único "bug fix", para facilitar revisión y trazabilidad.
