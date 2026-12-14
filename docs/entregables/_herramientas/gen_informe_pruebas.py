"""Genera el Informe de Pruebas y Validaciones de la Remediacion (Parque Automotor).

Uso: python3 gen_informe_pruebas.py <dir_plantilla_descomprimida> <dir_salida> <salida.docx>

Lee la matriz de la hoja 'Cruce vulnerabilidades' del libro
Verificacion_remediacion_Parque_Automotor.xlsx y la reproduce tal cual
(Solucionado / Solucionado parcial / Recomendacion), con una nota de alcance
a medida en cada item parcial. No incluye las hojas de analisis critico.
"""
import os, sys, zipfile
import xml.etree.ElementTree as ET
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from docx_lib import *

init(*sys.argv[1:4])

VERDE = "1E7D34"
AMBAR = "B8651A"
GRIS = "6B6B6B"

SCRIPT = os.path.dirname(os.path.abspath(__file__))
XLSX = os.path.join(SCRIPT, "..", "Plan-Pruebas-Plataforma",
                    "Verificacion_remediacion_Parque_Automotor.xlsx")

# ---- Lector xlsx puro (sin dependencias) ----
NS = "{http://schemas.openxmlformats.org/spreadsheetml/2006/main}"
def leer_hoja(path, nombre):
    z = zipfile.ZipFile(path)
    ss = []
    if "xl/sharedStrings.xml" in z.namelist():
        t = ET.fromstring(z.read("xl/sharedStrings.xml"))
        for si in t.findall(NS + "si"):
            ss.append("".join(n.text or "" for n in si.iter(NS + "t")))
    wbx = ET.fromstring(z.read("xl/workbook.xml"))
    RELNS = "{http://schemas.openxmlformats.org/officeDocument/2006/relationships}"
    sheets = [(s.get("name"), s.get(RELNS + "id")) for s in wbx.find(NS + "sheets")]
    rels = ET.fromstring(z.read("xl/_rels/workbook.xml.rels"))
    relmap = {r.get("Id"): r.get("Target") for r in rels}
    import re
    def colnum(ref):
        m = re.match(r"([A-Z]+)(\d+)", ref)
        c = 0
        for ch in m.group(1):
            c = c * 26 + (ord(ch) - 64)
        return c - 1
    rid = dict(sheets)[nombre]
    tgt = relmap[rid]
    spath = "xl/" + tgt if not tgt.startswith("/") else tgt[1:]
    sx = ET.fromstring(z.read(spath))
    filas = []
    for row in sx.find(NS + "sheetData").findall(NS + "row"):
        cells = {}
        maxc = -1
        for c in row.findall(NS + "c"):
            ci = colnum(c.get("r"))
            t = c.get("t"); v = c.find(NS + "v"); isn = c.find(NS + "is")
            val = ""
            if t == "s" and v is not None:
                val = ss[int(v.text)]
            elif isn is not None:
                val = "".join(n.text or "" for n in isn.iter(NS + "t"))
            elif v is not None:
                val = v.text or ""
            cells[ci] = val
            maxc = max(maxc, ci)
        filas.append([cells.get(i, "") for i in range(maxc + 1)])
    return filas

filas = leer_hoja(XLSX, "Cruce vulnerabilidades")

# Items: filas cuyo primer campo es un entero (N.)
items = []
for f in filas:
    if f and str(f[0]).strip().isdigit():
        g = (f + [""] * 12)[:12]
        items.append([str(x).strip() for x in g])

# ---- Nota de alcance a medida para los 6 parciales (motivo real) ----
NOTA_ALCANCE = {
 "23": "Nota de alcance (14/12/2026): las pruebas automatizadas en los tres niveles (unitarias, integracion y end-to-end con Playwright) quedaron implementadas, integradas al CI y protegen las correcciones recientes. Elevar la cobertura global es trabajo evolutivo adicional (ampliacion de casos del D10, fase F2 del D05) que excede el alcance minimo del Componente 3; se documenta como evolucion futura.",
 "24": "Nota de alcance (14/12/2026): la autorizacion por organizacion esta desplegada en produccion (modo auditoria) y el tablero quedo acotado. El bloqueo estricto general no se activa por una decision pendiente de la ESU sobre los registros duplicados de entidades/talleres (no es una limitacion tecnica del proveedor); la extension a los demas cores y la validacion por pentest independiente (D9) completan el cierre. Queda a la espera de la decision de la ESU.",
 "28": "Nota de alcance (14/12/2026): el limite de intentos por cuenta y por IP esta desplegado en produccion. Lo pendiente —persistencia distribuida del contador y una regla equivalente en WAF/ALB— depende de infraestructura de la ESU, y la confirmacion final requiere el pentest independiente (D9). Fuera del control exclusivo del proveedor.",
 "30": "Nota de alcance (14/12/2026): todas las pruebas se ejecutan en cada build y la cobertura subio de 22,42 % a 44,03 %. Alcanzar el objetivo del 80 % exige escribir pruebas nuevas de la capa core (controladores y negocio): es trabajo evolutivo adicional (D10, fase F2 del D05) que excede el alcance minimo del Componente 3; se documenta como evolucion futura.",
}

def estado_norm(e):
    el = e.lower()
    if "parcial" in el:
        return "Solucionado parcial", AMBAR
    if "recomend" in el or "no se implementa" in el:
        return e, GRIS
    return "Solucionado", VERDE

# ---- Conteos ----
n_sol = sum(1 for it in items if estado_norm(it[7])[0] == "Solucionado")
n_par = sum(1 for it in items if estado_norm(it[7])[0] == "Solucionado parcial")
n_rec = len(items) - n_sol - n_par
TOTAL = len(items)

# ================= PORTADA =================
for _ in range(2):
    p("")
p("INFORME DE PRUEBAS Y VALIDACIONES DE LA REMEDIACION", jc="center", after=200, b=True, sz=32, color=AZUL)
p("SMPAutomotor - Parque Automotor", jc="center", after=60, b=True, sz=30)
p("Matriz de verificacion de remediacion (cruce con el diagnostico)", jc="center", after=600, sz=24)
table(["Campo", "Valor"], [
    ["Cliente", "ESU - Empresa para la Seguridad y Soluciones Urbanas"],
    ["Contrato", "Clausula Adicional 01, Contrato 202500112 - Componente 3: Remediacion y Actualizacion de Aplicativos (Parque Automotor)"],
    ["Documento", "Informe de pruebas realizadas y validaciones de la remediacion, con la matriz de verificacion y el indice de evidencias"],
    ["Version", "1.0 - Estado de ejecucion al 10/12/2026"],
    ["Fecha", "14 de diciembre de 2026"],
    ["Elaborado por", "ZetaWifi S.A.S."],
    ["Evidencias", "Carpeta Evidencias-remediacion (archivos de soporte por item)"],
    ["Clasificacion", "CONFIDENCIAL - Contiene informacion de seguridad. Distribucion restringida."],
], [1, 3])
page_break()

# ================= CONTROL DE CAMBIOS =================
h1("Control de cambios")
table(["Fecha", "Version", "Descripcion", "Autor"], [
    ["14/12/2026", "1.0", "Version inicial. Reproduce la matriz de verificacion de remediacion (hoja 'Cruce vulnerabilidades') con el estado de ejecucion al 10/12/2026 e indice de evidencias de soporte.", "ZetaWifi S.A.S."],
], [1.2, 0.8, 4.5, 1.8])
h2("Revision y aprobacion")
table(["Rol", "Nombre", "Firma", "Fecha"], [
    ["Elaboro (contratista)", "Jhon Barrera - ZetaWifi S.A.S.", "", ""],
    ["Reviso (ESU)", "", "", ""],
    ["Aprobo (ESU)", "", "", ""],
], [1.6, 2.6, 1.4, 1.4])
page_break()

# ================= 1. INTRODUCCION =================
h1("1. Objeto y alcance")
p("Este informe presenta las pruebas realizadas y las validaciones efectuadas sobre la remediacion del aplicativo Parque Automotor (SMPAutomotor), y reproduce la matriz de verificacion de remediacion tal como la mantiene el proveedor. Para cada hallazgo se indica el estado (Solucionado o Solucionado parcial), lo que se realizo y se verifico, la nota de alcance cuando aplica, y el documento de soporte (evidencia) que respalda la prueba.")
bullets([
    "**Fuente de hallazgos:** 'Hallazgos y recomendaciones por areas del aplicativo ESU - Parque Automotor', SoftCaribbean S.A. (octubre de 2024), mas los hallazgos criticos adicionales encontrados por ZetaWifi (V-01 y V-02, D07).",
    "**Alcance:** solo se incluyen las vulnerabilidades exigibles segun la Clausula Adicional 01 (Componente 3). Las historias de usuario del diagnostico no son vulnerabilidades y no se incluyen.",
    "**Criterio de estado:** 'Solucionado' cuando la accion fue ejecutada, desplegada y verificada en produccion. 'Solucionado parcial' cuando la parte a cargo del proveedor esta desplegada y verificada, pero resta un tramo que depende de una decision o autorizacion de la ESU, del dueno del repositorio, de la validacion por pentest independiente (D9) o de trabajo evolutivo (salto de framework mayor / fases del D05) no contemplado en el alcance minimo.",
    "**Evidencias:** cada item referencia su archivo de soporte; todos se entregan en la carpeta de evidencias que acompana a este informe (ver seccion 4).",
])

# ================= 2. RESUMEN =================
h1("2. Resumen de resultados")
table(["Estado", "Cantidad", "% sobre el total"], [
    ["Solucionado", str(n_sol), f"{round(100*n_sol/TOTAL)} %"],
    ["Solucionado parcial", str(n_par), f"{round(100*n_par/TOTAL)} %"],
    ["Recomendacion (no se implementa por decision de la ESU)", str(n_rec), f"{round(100*n_rec/TOTAL)} %"],
    ["Total de vulnerabilidades exigibles", str(TOTAL), "100 %"],
], [4, 1.2, 1.8])
p(f"De las {TOTAL} vulnerabilidades exigibles al proveedor, **{n_sol} quedaron solucionadas** y verificadas en produccion y **{n_par} solucionadas parcialmente** (con la parte a cargo del proveedor desplegada; el tramo restante depende de la ESU, del pentest independiente o es trabajo evolutivo fuera del alcance minimo). Un item corresponde a una recomendacion que la ESU decidio no implementar en este alcance. Los dos hallazgos criticos de exposicion encontrados por ZetaWifi (V-01 Actuator y V-02 base de datos publica) quedaron cerrados en produccion.")

# ================= 3. MATRIZ POR AREA =================
h1("3. Matriz de verificacion de remediacion")
p("Se reproduce la matriz por area. Cada item conserva su numero, referencia (SC-xx del diagnostico o V-xx de ZetaWifi), severidad, obligacion contractual, estado, lo realizado/verificado, la nota de alcance cuando aplica, el plan y el documento de soporte.")

area_actual = None
for it in items:
    n, area, ref, vuln, sev, oblig, fund, estado, realizado, motivo, plan, soporte = it
    if area != area_actual:
        area_actual = area
        h2(area)
    est_txt, est_col = estado_norm(estado)
    ref_txt = ref if ref and ref != "—" else "(hallazgo ZetaWifi)"
    p(f"N.{n} - {ref_txt}: {vuln}", b=True, color=AZUL, after=40, keep=True)
    p(f"Estado: {est_txt}", b=True, color=est_col, after=60, keep=True)
    motivo_full = motivo
    if n in NOTA_ALCANCE:
        motivo_full = (motivo + "\n\n" if motivo and motivo != "—" else "") + NOTA_ALCANCE[n]
    rows = [
        ["Severidad", sev or "No indicada"],
        ["Obligacion contractual", f"{oblig}. {fund}" if fund else oblig],
        ["Pruebas y validaciones realizadas", realizado or "—"],
        ["Motivo / nota de alcance", motivo_full or "—"],
        ["Plan / plazo", plan or "—"],
        ["Documento soporte (evidencia)", soporte or "—"],
    ]
    table(["Campo", "Detalle"], rows, [1.5, 5.5], sz=14)

# ================= 4. EVIDENCIAS =================
page_break()
h1("4. Indice de evidencias")
p("Los archivos de soporte de cada prueba se entregan en la carpeta **Evidencias-remediacion** que acompana a este informe, organizados por item (N.xx). La siguiente tabla relaciona cada item con su referencia, estado y archivo(s) de soporte declarado(s) en la matriz.")
ev_rows = []
for it in items:
    n, area, ref, vuln, sev, oblig, fund, estado, realizado, motivo, plan, soporte = it
    est_txt, _ = estado_norm(estado)
    ref_txt = ref if ref and ref != "—" else "V (ZetaWifi)"
    ev_rows.append([f"N.{n}", ref_txt, est_txt, soporte or "—"])
table(["Item", "Ref.", "Estado", "Documento soporte"], ev_rows, [0.6, 0.9, 1.5, 4.0], sz=13)

p("")
p("Nota: la numeracion y el contenido de esta matriz corresponden al libro de verificacion del proveedor (hoja 'Cruce vulnerabilidades'); este informe no incluye las hojas de analisis contractual del mismo libro.", sz=16)
p("")
p("")

finish("Informe de Pruebas y Validaciones de la Remediacion v1.0 - SMPAutomotor")
