"""Genera D8 - Matriz de cumplimiento ISO/IEC 27001:2022 (Anexo A) y Ley 1581 de 2012.

Uso: python3 gen_d8.py <dir_plantilla_descomprimida> <dir_salida> <salida.docx>
Exporta además <dir_salida>/matriz-iso27001-anexo-a.csv (93 controles) para seguimiento.
Evaluación del 27/10/2026 basada en la evidencia de D1, D2, D6 y D7.
"""
import csv, collections, os, sys
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from docx_lib import *

init(*sys.argv[1:4])
SALIDA = sys.argv[2]

IMP, PAR, NO, ESU, AWS, NA = "Implementado", "Parcial", "No implementado", "Responsabilidad ESU", "Responsabilidad AWS", "No aplica"

# Control, nombre, estado, observación / brecha, entregable que lo atiende
ANEXO_A = [
    # 5 Organizacionales
    ["5.1", "Políticas de seguridad de la información", ESU, "La ESU define y aprueba las políticas del SGSI; la plataforma se alinea a ellas.", "—"],
    ["5.2", "Roles y responsabilidades de seguridad", PAR, "Roles del contrato definidos en el SLA (D4); falta designar responsables de seguridad por parte de la ESU y del contratista.", "D4, D15"],
    ["5.3", "Segregación de funciones", PAR, "Roles diferenciados en la aplicación; en AWS un mismo usuario administra todo.", "D7 (V-07)"],
    ["5.4", "Responsabilidades de la dirección", ESU, "—", "—"],
    ["5.5", "Contacto con las autoridades", ESU, "Incluye el reporte de incidentes a la SIC (Ley 1581).", "—"],
    ["5.6", "Contacto con grupos de interés especial", ESU, "—", "—"],
    ["5.7", "Inteligencia de amenazas", NO, "Sin GuardDuty ni fuentes de amenazas configuradas.", "D7 (V-10), D14"],
    ["5.8", "Seguridad en la gestión de proyectos", PAR, "Los entregables del Componente 3 incorporan seguridad; falta formalizarlo en el ciclo de desarrollo.", "D11"],
    ["5.9", "Inventario de información y activos", PAR, "Inventario técnico en el D1; falta el inventario de bases de datos personales y su clasificación.", "D1, D8"],
    ["5.10", "Uso aceptable de la información", ESU, "—", "—"],
    ["5.11", "Devolución de activos", PAR, "Entrega del código y accesos al final del contrato.", "D18"],
    ["5.12", "Clasificación de la información", NO, "La información de la plataforma no está clasificada.", "ESU con apoyo del contratista"],
    ["5.13", "Etiquetado de la información", NO, "Los documentos del contrato se marcan como confidenciales; los datos de la plataforma no.", "ESU"],
    ["5.14", "Transferencia de información", PAR, "HTTPS hacia el usuario; HTTP interno y conexiones a la BD sin TLS obligatorio.", "D7 (V-05, V-11)"],
    ["5.15", "Control de acceso", PAR, "Roles y permisos por organización, reforzados en el servidor sobre la identidad del token (R-01/R-02/R-04, desplegado), con auditoría de acceso y tablero acotado (#24, 10/12); los endpoints de gestión ya no son públicos (R-05) y exposure.include=health quedó aplicado (#34, 10/12). Pendiente: el bloqueo general espera la decisión de la ESU sobre organizaciones duplicadas.", "D7 (V-01, V-15)"],
    ["5.16", "Gestión de identidades", PAR, "Usuarios nominales en la aplicación; cuenta técnica compartida en AWS y en servidores.", "D7 (V-07), D13"],
    ["5.17", "Información de autenticación", NO, "Credenciales en texto plano en el repositorio y en el front; hash de contraseñas sin evidencia de algoritmo con sal. R-14 añadió .gitignore y des-trackeo de artefactos, pero los secretos siguen en el historial y sin rotar.", "D7 (V-03), D13"],
    ["5.18", "Derechos de acceso", PAR, "Asignación por roles; sin revisión periódica de usuarios y permisos.", "D15"],
    ["5.19", "Seguridad en relaciones con proveedores", ESU, "Incluye al contratista y a los administradores de la cuenta de AWS.", "—"],
    ["5.20", "Seguridad en acuerdos con proveedores", ESU, "Debe incluir el contrato de transmisión de datos personales (sección 3.6).", "—"],
    ["5.21", "Seguridad en la cadena de suministro TIC", PAR, "Dependencia de un framework binario de un tercero y de librerías con vulnerabilidades; las fases 1/2/3 de R-12 (tomcat 9.0.124, log4j 2.24.3, snakeyaml 1.33, driver PostgreSQL y Spring Boot 3.3.13 en el gateway) están desplegadas. Residuales por el salto de framework mayor.", "D5, D7"],
    ["5.22", "Seguimiento de servicios de proveedores", ESU, "Informe mensual del contratista (D17).", "D17"],
    ["5.23", "Seguridad en el uso de servicios en la nube", PAR, "Cuenta de AWS administrada por varios actores sin gobierno documentado; cambios sin coordinación el 16/10/2026.", "D12, D15"],
    ["5.24", "Planificación de la gestión de incidentes", PAR, "Severidades, tiempos y escalamiento definidos en el D4.", "D4"],
    ["5.25", "Evaluación de eventos de seguridad", PAR, "Procedimiento de clasificación en el D4; falta monitoreo de eventos de seguridad.", "D4, D14"],
    ["5.26", "Respuesta a incidentes", PAR, "Flujo de atención en el D4; falta un procedimiento específico para incidentes de seguridad y datos personales.", "D15"],
    ["5.27", "Aprendizaje de los incidentes", PAR, "Análisis de causa raíz para incidentes críticos (D4).", "D4"],
    ["5.28", "Recolección de evidencia", NO, "Logs locales sin retención ni protección contra modificación.", "D14"],
    ["5.29", "Seguridad durante la interrupción", NO, "Sin plan de continuidad ni de recuperación ante desastres.", "D2, D15"],
    ["5.30", "Preparación TIC para la continuidad", NO, "Un solo servidor y una sola zona; sin pruebas de restauración.", "D2"],
    ["5.31", "Requisitos legales y contractuales", PAR, "Este documento identifica los requisitos de la Ley 1581.", "D8"],
    ["5.32", "Derechos de propiedad intelectual", PAR, "Parte del sistema depende de librerías binarias de OSP International.", "D5 (F3), D18"],
    ["5.33", "Protección de los registros", PAR, "Trazabilidad de OT y auditoría de usuarios en la BD; la lista de usuarios ya no expone el hash de contraseña (R-03); sin cifrado ni respaldo de logs.", "D7, D14"],
    ["5.34", "Privacidad y protección de datos personales", PAR, "Brechas frente a la Ley 1581 (sección 3).", "D8"],
    ["5.35", "Revisión independiente de la seguridad", ESU, "Diagnósticos de los contratos 202400136-138 y pruebas del D9.", "D9"],
    ["5.36", "Cumplimiento de políticas y normas", ESU, "—", "—"],
    ["5.37", "Procedimientos operativos documentados", PAR, "Procedimientos parciales en el repositorio; el manual se entrega en el D15.", "D15"],
    # 6 Personas
    ["6.1", "Selección", ESU, "Aplica al personal de la ESU y del contratista según el contrato.", "—"],
    ["6.2", "Términos y condiciones de empleo", ESU, "—", "—"],
    ["6.3", "Concienciación y formación en seguridad", PAR, "El contrato incluye capacitación al equipo de la ESU (CI/CD y operación).", "D11, D15"],
    ["6.4", "Proceso disciplinario", ESU, "—", "—"],
    ["6.5", "Responsabilidades tras la terminación", PAR, "Retiro de accesos del contratista al final del contrato.", "D18"],
    ["6.6", "Acuerdos de confidencialidad", ESU, "Cláusulas del contrato con ZetaWifi.", "—"],
    ["6.7", "Trabajo remoto", PAR, "Acceso administrativo remoto por SSH con llave compartida y desde IP puntuales.", "D13"],
    ["6.8", "Reporte de eventos de seguridad", PAR, "Canales de reporte definidos en el D4.", "D4"],
    # 7 Físicos
    *[[f"7.{i}", n, AWS, "Centros de datos de AWS (modelo de responsabilidad compartida; AWS cuenta con certificación ISO/IEC 27001).", "—"] for i, n in [
        (1, "Perímetros de seguridad física"), (2, "Controles de entrada física"), (3, "Seguridad de oficinas, salas e instalaciones"),
        (4, "Monitoreo de la seguridad física"), (5, "Protección contra amenazas físicas y ambientales"), (6, "Trabajo en áreas seguras")]],
    ["7.7", "Escritorio y pantalla limpios", ESU, "Aplica a los equipos de los usuarios de la ESU y del contratista.", "—"],
    ["7.8", "Ubicación y protección de equipos", AWS, "Infraestructura de AWS.", "—"],
    ["7.9", "Seguridad de activos fuera de las instalaciones", ESU, "Equipos portátiles con acceso a la plataforma.", "—"],
    ["7.10", "Medios de almacenamiento", PAR, "Copias de la BD con datos reales en equipos de desarrollo.", "D16"],
    ["7.11", "Servicios de suministro", AWS, "Infraestructura de AWS.", "—"],
    ["7.12", "Seguridad del cableado", AWS, "Infraestructura de AWS.", "—"],
    ["7.13", "Mantenimiento de equipos", AWS, "Infraestructura de AWS.", "—"],
    ["7.14", "Eliminación o reutilización segura de equipos", AWS, "AWS para sus medios; la ESU para sus equipos.", "—"],
    # 8 Tecnológicos
    ["8.1", "Dispositivos de usuario final", ESU, "Equipos de los usuarios.", "—"],
    ["8.2", "Derechos de acceso privilegiado", NO, "Usuario IAM con AdministratorAccess sin MFA; sudo sin clave en los servidores.", "D7 (V-07)"],
    ["8.3", "Restricción del acceso a la información", PAR, "Permisos por rol y organización, confinados en el servidor por la organización del token (R-02/R-04); los endpoints de gestión ya no exponen la configuración (R-05).", "D7 (V-01, V-15)"],
    ["8.4", "Acceso al código fuente", PAR, "Repositorio con control de acceso; cambios de producción sin confirmar y credenciales en el código.", "D18, D13"],
    ["8.5", "Autenticación segura", PAR, "JWT con expiración; contraseñas con hash BCrypt (#27), límite de intentos por IP (#28) y auditoría de fallos (#29) desplegados el 10/12, sobre el bloqueo temporal (R-11) y la respuesta unificada sin enumeración (R-10); clave JWT rotada (SC-08, 09/12). Pendiente: MFA y el token en localStorage/consola del front (V-04).", "D7 (V-04)"],
    ["8.6", "Gestión de la capacidad", PAR, "Plan de capacidad en el D2; alarmas sobre recursos que ya no existen.", "D2, D14"],
    ["8.7", "Protección contra malware", NO, "Sin antimalware ni escaneo de vulnerabilidades en los servidores.", "D7 (V-10)"],
    ["8.8", "Gestión de vulnerabilidades técnicas", PAR, "Diagnóstico en el D7; remediación de las olas 1–2 y 3 desplegada (dependencias R-12, PostgreSQL 17 y cambio de librerías por el escaneo OSV #26); pentest del D9 ejecutado (10/12). Falta un proceso periódico automatizado (D11).", "D7, D9, D11"],
    ["8.9", "Gestión de la configuración", NO, "Infraestructura y servidores configurados a mano, sin línea base.", "D12"],
    ["8.10", "Eliminación de la información", NO, "Sin política de retención ni procedimiento de eliminación de datos personales.", "ESU + D15"],
    ["8.11", "Enmascaramiento de datos", NO, "Copias de la BD con datos reales en ambientes de pruebas y desarrollo.", "D16"],
    ["8.12", "Prevención de fuga de datos", PAR, "La configuración ya no se expone en los endpoints de gestión (R-05) y los errores no muestran detalle interno (R-09); pendiente el token impreso en la consola del navegador (V-04) y sin herramienta de DLP.", "D7 (V-01, V-04)"],
    ["8.13", "Copias de seguridad de la información", PAR, "Respaldo diario de RDS (7 días); archivos sin snapshots; sin pruebas de restauración.", "D2, D15"],
    ["8.14", "Redundancia de las instalaciones", NO, "Un solo servidor y una sola zona de disponibilidad.", "D2"],
    ["8.15", "Registro de eventos", PAR, "Trazabilidad de OT, auditoría de usuarios y CloudTrail; logs de aplicación locales sin centralizar.", "D14"],
    ["8.16", "Actividades de seguimiento", PAR, "Alarmas desalineadas; sin verificación sintética.", "D14"],
    ["8.17", "Sincronización de relojes", IMP, "EC2 y RDS sincronizan con Amazon Time Sync Service.", "—"],
    ["8.18", "Uso de programas utilitarios privilegiados", PAR, "Acceso root/sudo sin registro centralizado.", "D13, D14"],
    ["8.19", "Instalación de software en sistemas en producción", PAR, "Instalación manual sin control de cambios formal.", "D11, D12"],
    ["8.20", "Seguridad de las redes", PAR, "Grupos de seguridad; la flota de servicios quedó ligada a loopback (R-05); la base de datos de producción dejó de ser pública y su grupo de seguridad 5432 solo admite el peering (V-02/SC-35, 10/12). Pendiente: TLS del balanceador y WAF.", "D7 (V-02)"],
    ["8.21", "Seguridad de los servicios de red", PAR, "TLS en el balanceador; cabeceras de seguridad aplicadas y versión del servidor ocultada (R-07); protocolos obsoletos aún aceptados (V-08); sin WAF.", "D7 (V-08, V-10)"],
    ["8.22", "Segregación de redes", PAR, "Redes separadas para cómputo y datos; servidor en subred pública y BD pública.", "D2, D7"],
    ["8.23", "Filtrado web", NA, "No aplica a la plataforma; corresponde a la red de la ESU.", "—"],
    ["8.24", "Uso de criptografía", PAR, "TLS hacia los usuarios; sin cifrado en reposo; TripleDES en el framework.", "D7 (V-05, V-06, V-11)"],
    ["8.25", "Ciclo de vida de desarrollo seguro", NO, "Sin revisión de seguridad ni análisis automático en el desarrollo.", "D11"],
    ["8.26", "Requisitos de seguridad de las aplicaciones", PAR, "Autenticación y autorización por roles, reforzadas con el enforcement del token y el aislamiento por organización (R-01/R-02/R-04) y el confinamiento de rutas en Media (R-13); requisitos de seguridad no documentados.", "D15"],
    ["8.27", "Arquitectura y principios de ingeniería seguros", PAR, "Arquitectura documentada (D1) y objetivo de alta disponibilidad (D2).", "D1, D2"],
    ["8.28", "Codificación segura", PAR, "Hallazgos de código en el D6 (manejo de errores, logs, credenciales); correcciones desplegadas en producción: errores sin fuga de detalle (R-09), confinamiento de rutas contra path traversal (R-13) y la lista de usuarios ya no devuelve el hash (R-03).", "D6"],
    ["8.29", "Pruebas de seguridad en desarrollo y aceptación", NO, "Sin pruebas SAST/DAST ni pentest previos a los despliegues.", "D9, D11"],
    ["8.30", "Desarrollo contratado externamente", ESU, "Supervisión del contratista por la ESU.", "—"],
    ["8.31", "Separación de ambientes de desarrollo, pruebas y producción", NO, "El ambiente de pruebas está detenido y estuvo conectado a la base de datos de producción.", "D16"],
    ["8.32", "Gestión de cambios", PAR, "Procedimiento definido en el D4; despliegues manuales sin pipeline.", "D4, D11"],
    ["8.33", "Información de pruebas", NO, "Pruebas con datos personales reales.", "D16"],
    ["8.34", "Protección durante las pruebas de auditoría", PAR, "El diagnóstico D7 se hizo sin intrusión; las reglas para el pentest se definen en el D9.", "D9"],
]
assert len(ANEXO_A) == 93, len(ANEXO_A)

DATOS = [
    ["Usuarios de la plataforma", "Nombre, apellidos, correo electrónico, celular, credenciales (hash), rol y organización.", "Funcionarios ESU, entidades y talleres", "BD seguridad (smpaseg_usuario)"],
    ["Responsable que entrega o recibe el vehículo", "Nombre, celular, correo electrónico y firma manuscrita digitalizada.", "Conductores y funcionarios de las entidades", "BD ot (smpaot_formularioingreso, smpaot_formulariosalida)"],
    ["Fotografías", "Fotos del vehículo, la placa y el kilometraje; adjuntos de las OT.", "Pueden incluir personas o datos de terceros de forma incidental", "Volumen /sm/files y BD media"],
    ["Trazabilidad y auditoría", "Usuario, acción, fecha y detalle de cada operación.", "Usuarios de la plataforma", "BD ot (smpaot_trazabilidadot), BD seguridad (smpaseg_auditoriausuarios)"],
    ["Contactos institucionales", "Correos de notificación, dirección y correo de organizaciones y contratos.", "Funcionarios de contacto", "BD seguridad y BD ot"],
    ["Vehículos", "Placa y características; pueden asociarse a un funcionario asignado.", "Indirectamente, personas asignadas al vehículo", "BD entidades y BD ot"],
]

# ---- Portada ----
for _ in range(2):
    p("")
p("MATRIZ DE CUMPLIMIENTO ISO/IEC 27001 Y LEY 1581 DE 2012", jc="center", after=200, b=True, sz=30, color=AZUL)
p("SMPAutomotor", jc="center", after=60, b=True, sz=30)
p("Sistema de Mantenimiento del Parque Automotor", jc="center", after=600, sz=24)
table(["Campo", "Valor"], [
    ["Cliente", "ESU – Empresa para la Seguridad y Soluciones Urbanas"],
    ["Contrato", "Componente 3: Remediación y Actualización de Aplicativos – Parque Automotor"],
    ["Entregable", "D8 – Cumplimiento de estándares de seguridad de la información (ISO/IEC 27001) y de protección de datos personales (Ley 1581 de 2012)"],
    ["Versión", "1.2"],
    ["Fecha", "8 de diciembre de 2026"],
    ["Elaborado por", "ZetaWifi S.A.S."],
    ["Anexo", "matriz-iso27001-anexo-a.csv (93 controles, editable)"],
    ["Clasificación", "CONFIDENCIAL – Distribución restringida."],
], [1, 3])
page_break()

h1("Control de cambios")
table(["Fecha", "Versión", "Descripción", "Autor"], [
    ["27/10/2026", "1.0", "Evaluación inicial de los 93 controles del Anexo A de ISO/IEC 27001:2022 y de los requisitos de la Ley 1581 de 2012 aplicables a SMPAutomotor; plan de cierre de brechas.", "ZetaWifi S.A.S."],
    ["08/12/2026", "1.1", "Reevaluación tras la remediación de seguridad desplegada en producción (olas 1–2, R-01 a R-14) y la actualización a PostgreSQL 17: el control 8.12 pasa de No implementado a Parcial y se actualizan las observaciones de 5.15, 5.17, 5.21, 5.33, 8.3, 8.5, 8.8, 8.20, 8.21, 8.26 y 8.28; se ajustan las secciones 3 y 4 (V-01 mitigado; base de datos pública aún abierta).", "ZetaWifi S.A.S."],
    ["14/12/2026", "1.2", "Reevaluación tras la ola 3 (09–10/12/2026): la base de datos de producción dejó de ser pública (V-02/SC-35) y se cerró la brecha crítica de red; contraseñas con hash BCrypt y auditoría de fallos (SC-16) en 8.5; exposure.include=health (#34) y rotación de secretos (SC-08) completan 5.15/8.12; escaneo OSV y pentest del D9 en 8.8. Se actualizan las secciones 3 y 4: no quedan brechas críticas de exposición abiertas.", "ZetaWifi S.A.S."],
], [1.2, 0.8, 4.5, 1.8])
h2("Revisión y aprobación")
table(["Rol", "Nombre", "Firma", "Fecha"], [
    ["Elaboró (contratista)", "Jhon Barrera – ZetaWifi S.A.S.", "", ""],
    ["Oficial de seguridad / protección de datos (ESU)", "", "", ""],
    ["Aprobó (ESU)", "", "", ""],
], [2, 2.4, 1.4, 1.2])
page_break()
p("Contenido", jc="left", after=160, b=True, sz=28, color=AZUL)
toc()
page_break()

# ---- 1 ----
h1("1. Introducción")
h2("1.1 Propósito")
p("El contrato exige \"asegurar el cumplimiento de estándares internacionales de seguridad de la información como ISO 27001 y de la Ley 1581 de 2012 sobre protección de datos personales, considerando que los aplicativos gestionan información sensible\". Este documento evalúa el estado de SMPAutomotor frente a ambos marcos, identifica las brechas y define cómo y en qué entregable se cierran.")
h2("1.2 Alcance y responsabilidades")
table(["Actor", "Rol", "Responsabilidades en este alcance"], [
    ["ESU", "Responsable del tratamiento (Ley 1581) y dueña del Sistema de Gestión de Seguridad de la Información (SGSI).", "Políticas, autorizaciones de los titulares, atención de derechos, registro de bases de datos, reporte de incidentes a la SIC, supervisión de proveedores."],
    ["ZetaWifi S.A.S.", "Encargado del tratamiento y responsable técnico de la plataforma.", "Implementar y operar los controles técnicos de la aplicación y la infraestructura, reportar incidentes, aplicar las instrucciones de la ESU."],
    ["Amazon Web Services", "Proveedor de infraestructura en la nube (subencargado).", "Seguridad física y de la infraestructura subyacente, según el modelo de responsabilidad compartida."],
], [1.4, 2.4, 3.2], sz=15)
p("La certificación ISO/IEC 27001 aplica a una organización y a su SGSI, no a un aplicativo aislado. Este documento evalúa los controles del Anexo A que dependen de la plataforma SMPAutomotor e indica cuáles corresponden a la ESU o a AWS. Sirve como insumo para el SGSI de la ESU.")
h2("1.3 Escala de evaluación")
table(["Estado", "Significado"], [
    [IMP, "El control está implementado y hay evidencia."],
    [PAR, "Existe una implementación incompleta o sin evidencia formal."],
    [NO, "El control no está implementado en la plataforma."],
    [ESU, "Corresponde a la organización o a los procesos de la ESU."],
    [AWS, "Lo cubre el proveedor de nube en el modelo de responsabilidad compartida."],
    [NA, "No aplica a la plataforma."],
], [2, 5])

# ---- 2 ----
page_break()
h1("2. Datos personales tratados por SMPAutomotor")
p("Inventario construido a partir del modelo de datos de la aplicación:")
table(["Categoría", "Datos", "Titulares", "Ubicación"], DATOS, [1.5, 2.6, 1.6, 1.7], sz=15)
bullets([
    "**No se identificaron datos sensibles** en los términos del artículo 5 de la Ley 1581 (origen racial, orientación política, salud, biométricos usados para identificación, entre otros).",
    "La **firma manuscrita digitalizada** y las fotografías son datos personales que requieren controles reforzados de acceso y conservación.",
    "Los datos se almacenan en AWS, región us-east-1 (Estados Unidos), lo que constituye una **transmisión internacional** de datos personales (sección 3.6).",
])

# ---- 3 ----
page_break()
h1("3. Cumplimiento de la Ley 1581 de 2012")
h2("3.1 Principios del tratamiento (artículo 4)")
table(["Principio", "Estado", "Situación y brecha", "Acción"], [
    ["Legalidad", PAR, "El tratamiento responde a la operación del contrato de mantenimiento; no está documentado en una política de tratamiento visible en la aplicación.", "La ESU publica o enlaza su política de tratamiento."],
    ["Finalidad", PAR, "La finalidad es implícita (gestión del mantenimiento); no se informa al titular.", "Aviso de privacidad con la finalidad."],
    ["Libertad", NO, "Se capturan datos y firma del responsable del vehículo sin solicitar autorización.", "Autorización en el formulario de ingreso y en el registro de usuarios."],
    ["Veracidad o calidad", PAR, "Los usuarios pueden actualizar sus datos a través del administrador; hay inconsistencias en datos de vehículos.", "Homologación de datos (D6, DT-15)."],
    ["Transparencia", NO, "No hay un canal en la aplicación para que el titular conozca los datos que se tratan.", "Canal de consultas y reclamos de la ESU, enlazado en la aplicación."],
    ["Acceso y circulación restringida", PAR, "Acceso por roles y organización, reforzado en el servidor (R-02/R-04); los endpoints de gestión ya no son públicos (R-05); persisten las copias en ambientes de prueba.", "D16."],
    ["Seguridad", PAR, "Controles técnicos parciales (sección 4).", "Plan de remediación (D7)."],
    ["Confidencialidad", PAR, "Acuerdos contractuales; faltan controles de fuga de información.", "D7 y acuerdos de confidencialidad."],
], [1.4, 1, 2.6, 2], sz=14)
h2("3.2 Autorización y aviso de privacidad")
p("La aplicación **no muestra un aviso de privacidad ni solicita autorización** al capturar los datos del responsable del vehículo (incluida la firma) ni al crear usuarios. La Ley 1581 (artículo 9) y el Decreto 1377 de 2013, compilado en el Decreto 1074 de 2015, exigen una autorización previa, expresa e informada, y conservar prueba de ella.")
bullets([
    "Incluir en el formulario de ingreso y salida un texto de autorización con la finalidad, los derechos del titular y el canal de la ESU, y registrar la aceptación con fecha y usuario.",
    "Incluir el aviso de privacidad en la pantalla de inicio de sesión y en el registro de usuarios.",
    "El texto de la autorización y del aviso lo define la ESU como responsable del tratamiento; el contratista lo implementa.",
])
h2("3.3 Derechos de los titulares (artículo 8)")
table(["Derecho", "Soporte en la plataforma", "Brecha"], [
    ["Conocer, actualizar y rectificar", "El administrador puede consultar y editar usuarios.", "Los datos del responsable en formularios de ingreso no tienen opción de corrección; no hay procedimiento documentado."],
    ["Solicitar prueba de la autorización", "No hay registro de autorizaciones.", "Registrar la autorización (sección 3.2)."],
    ["Ser informado del uso de sus datos", "No disponible.", "Reporte de datos por titular a solicitud de la ESU."],
    ["Revocar la autorización y solicitar supresión", "No hay eliminación ni anonimización controlada.", "Procedimiento de supresión o anonimización compatible con la trazabilidad de las OT."],
    ["Presentar quejas ante la SIC", "Depende de la ESU.", "—"],
], [1.8, 2.4, 2.8], sz=15)
p("La ESU debe atender consultas en máximo 10 días hábiles y reclamos en máximo 15 días hábiles (artículos 14 y 15). El contratista apoya con la extracción o corrección de datos dentro de los tiempos del SLA (D4, sección 6.3).")
h2("3.4 Deberes del encargado del tratamiento (artículo 18)")
table(["Deber", "Estado", "Observación"], [
    ["Garantizar al titular el ejercicio del hábeas data", PAR, "Depende de los procedimientos de la sección 3.3."],
    ["Conservar la información con seguridad para impedir su adulteración, pérdida, consulta, uso o acceso no autorizado", PAR, "Mejoras desplegadas (D7, olas 1–2 y 3): aislamiento por organización, endpoints de gestión cerrados, base de datos no pública (SC-35), contraseñas con BCrypt (SC-16) y dependencias actualizadas. Persiste la falta de cifrado en reposo."],
    ["Actualizar, rectificar o suprimir los datos oportunamente", PAR, "Sin procedimiento formal."],
    ["Tramitar consultas y reclamos en los términos de la ley", PAR, "Coordinado con la ESU."],
    ["Abstenerse de circular información controvertida o bloqueada por orden de la SIC", PAR, "Sin mecanismo de bloqueo de registros; se implementa si la ESU lo requiere."],
    ["Permitir el acceso solo a personas autorizadas", PAR, "Roles en la aplicación; acceso técnico compartido."],
    ["Informar a la SIC sobre violaciones a los códigos de seguridad y riesgos en la administración de la información", PAR, "El contratista informa a la ESU (responsable) para que esta reporte a la SIC."],
], [3, 1, 3], sz=15)
h2("3.5 Registro Nacional de Bases de Datos (RNBD)")
p("La ESU, como responsable, debe verificar que las bases de datos de SMPAutomotor estén inscritas en el RNBD de la Superintendencia de Industria y Comercio y que la inscripción refleje las categorías de la sección 2, el encargado (ZetaWifi) y la ubicación en el exterior (AWS, Estados Unidos).")
h2("3.6 Transmisión internacional de datos")
p("Los datos se alojan en servidores de AWS en Estados Unidos. Se requiere:")
bullets([
    "Un **contrato de transmisión de datos personales** entre la ESU (responsable) y ZetaWifi (encargado), que incluya a AWS como subencargado y las obligaciones del artículo 25 del Decreto 1377 de 2013.",
    "Verificar el nivel adecuado de protección del país de destino según el listado vigente de la SIC, o las garantías contractuales de AWS (Data Processing Addendum).",
    "Documentar la región de alojamiento en la política de tratamiento y en el RNBD.",
])
h2("3.7 Incidentes de seguridad con datos personales")
p("Las violaciones a los códigos de seguridad que pongan en riesgo datos personales deben reportarse a la SIC en los plazos que esta define. El procedimiento de incidentes (D4 y D15) incluirá la evaluación de impacto sobre datos personales y la notificación a la ESU para que realice el reporte.")
p("**Recomendación:** la exposición de los endpoints de gestión (D7, V-01) publicó la configuración de los servicios, incluidos datos de conexión a la base de datos, aunque no la clave de la base. Esa exposición se mitigó en producción el 06/12/2026 (D7, R-05); no obstante, el oficial de protección de datos de la ESU debe evaluar si la exposición previa corresponde a un incidente reportable a la SIC.")

# ---- 4 ----
page_break()
h1("4. Evaluación frente a ISO/IEC 27001:2022 – Anexo A")
h2("4.1 Resumen")
temas = [("5", "Organizacionales"), ("6", "Personas"), ("7", "Físicos"), ("8", "Tecnológicos")]
orden = [IMP, PAR, NO, ESU, AWS, NA]
filas = []
for t, nombre in temas:
    c = collections.Counter(r[2] for r in ANEXO_A if r[0].split(".")[0] == t)
    filas.append([f"{t}. {nombre}", str(sum(c.values()))] + [str(c.get(e, 0)) for e in orden])
c = collections.Counter(r[2] for r in ANEXO_A)
filas.append(["**Total**", f"**{len(ANEXO_A)}**"] + [f"**{c.get(e, 0)}**" for e in orden])
table(["Tema", "Controles", "Implem.", "Parcial", "No implem.", "ESU", "AWS", "No aplica"], filas, [1.6, 0.8, 0.7, 0.7, 0.8, 0.6, 0.6, 0.7], sz=15)
aplic = c.get(IMP, 0) + c.get(PAR, 0) + c.get(NO, 0)
p(f"De los {aplic} controles que dependen de la plataforma, {c.get(IMP, 0)} están implementados, {c.get(PAR, 0)} parcialmente y {c.get(NO, 0)} no están implementados. Los controles físicos los cubre AWS, que cuenta con certificación ISO/IEC 27001, y los organizacionales y de personas son en su mayoría del SGSI de la ESU.")
h2("4.2 Brechas prioritarias")
table(["Control", "Brecha", "Acción", "Entregable"], [
    ["8.12 · 8.3 · 5.15", "Configuración de los servicios expuesta en Internet.", "Cerrado (R-05 + #34, 10/12): endpoints de gestión bloqueados, flota en loopback, exposure.include=health y credenciales rotadas (SC-08).", "D7 (V-01)"],
    ["8.20 · 8.22", "Base de datos accesible desde Internet.", "Cerrada el 10/12 (SC-35): RDS no pública y grupo de seguridad 5432 solo peering.", "D7 (V-02)"],
    ["5.17 · 8.4", "Credenciales en texto plano.", "Gestor de secretos y rotación.", "D13"],
    ["8.2 · 5.16", "Acceso privilegiado sin MFA y cuentas compartidas.", "MFA, permisos mínimos, cuentas nominales.", "D7 (V-07), D13"],
    ["8.24", "Sin cifrado en reposo ni TLS obligatorio a la base de datos.", "Cifrado KMS y TLS obligatorio.", "D5 (F0), D7"],
    ["8.14 · 5.29 · 5.30", "Sin redundancia ni plan de continuidad.", "Alta disponibilidad y plan de recuperación.", "D2, D15"],
    ["8.31 · 8.33 · 8.11", "Pruebas con datos reales y sin ambiente separado.", "Ambiente de pruebas independiente con datos anonimizados.", "D16"],
    ["8.25 · 8.29 · 8.8", "Sin desarrollo seguro ni pruebas de seguridad.", "Pipeline con SAST, análisis de dependencias y pentest.", "D9, D11"],
    ["8.15 · 8.16 · 5.28", "Registros locales y monitoreo desalineado.", "Logs centralizados con retención y alarmas.", "D14"],
    ["5.34", "Brechas de la Ley 1581.", "Autorización, aviso, derechos, transmisión internacional.", "D8 (sección 3)"],
], [1.3, 2.2, 2.3, 1.2], sz=15)

# ---- 5 ----
page_break()
h1("5. Plan de cierre de brechas")
table(["Acción", "Responsable", "Plazo", "Entregable"], [
    ["Evaluar con el oficial de protección de datos la exposición previa V-01 (ya mitigada).", "ESU", "Inmediato", "D7"],
    ["Cerrar el acceso público a la base de datos (V-02).", "ZetaWifi (con aprobación ESU)", "Hecho: cerrado el 10/12/2026 (SC-35)", "D7"],
    ["Texto de autorización y aviso de privacidad.", "ESU", "30 días", "D8"],
    ["Implementar autorización registrada en formularios y aviso en el inicio de sesión.", "ZetaWifi", "30 días desde el texto aprobado", "Evolutivo"],
    ["Contrato de transmisión de datos y revisión del RNBD.", "ESU", "60 días", "D8"],
    ["Gestor de secretos, MFA y cuentas nominales.", "ZetaWifi", "30 días", "D7, D13"],
    ["Cifrado en reposo y TLS obligatorio a la base de datos.", "ZetaWifi", "Con la fase F0 del D5", "D5, D7"],
    ["Procedimiento de atención de derechos de titulares y de supresión o anonimización.", "ESU y ZetaWifi", "60 días", "D15"],
    ["Ambiente de pruebas con datos anonimizados.", "ZetaWifi", "90 días", "D16"],
    ["Logs centralizados, retención y monitoreo de seguridad.", "ZetaWifi", "90 días", "D14"],
    ["Alta disponibilidad y plan de recuperación ante desastres.", "ZetaWifi", "Según D2", "D2, D15"],
    ["Revisión semestral de esta matriz.", "ESU y ZetaWifi", "Semestral", "D8"],
], [3.2, 1.5, 1.4, 0.9], sz=15)

# ---- Anexo ----
page_break()
h1("Anexo A. Matriz de controles ISO/IEC 27001:2022")
table(["Control", "Nombre", "Estado", "Observación", "Entregable"], ANEXO_A, [0.6, 1.8, 1.1, 2.7, 0.8], sz=14)
p("")
p("")

finish("Matriz de Cumplimiento ISO 27001 y Ley 1581 v1.2 - SMPAutomotor")

with open(os.path.join(SALIDA, "matriz-iso27001-anexo-a.csv"), "w", encoding="utf-8-sig", newline="") as fh:
    w = csv.writer(fh, delimiter=";")
    w.writerow(["Control", "Nombre", "Estado", "Observación", "Entregable", "Responsable seguimiento", "Fecha revisión"])
    for r in ANEXO_A:
        w.writerow(r + ["", "08/12/2026"])
print("csv ok")
