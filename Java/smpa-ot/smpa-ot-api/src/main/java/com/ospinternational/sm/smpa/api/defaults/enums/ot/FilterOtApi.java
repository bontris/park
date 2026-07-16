package com.ospinternational.sm.smpa.api.defaults.enums.ot;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Interfaz para las constantes de los filtros y otros sobre la entidades del componente ot
 * @author OSP International
 *
 */
public interface FilterOtApi {

	
	public static String DEFAULT_DATE_FORMAT = "MM/dd/yyyy HH:mm:ss";
	
	/**Filtro generico   */
	public static String FILTER = "FILTER";
	
	public static final String FIELD_ID = "id";
	public static final String FIELD_OTID = "otId"; 
	public static final String FIELD_FECHAFIN = "fechaFin"; 
	public static final String FIELD_TIENEHERRAMIENTAS = "tieneHerramientas"; 
	public static final String FIELD_SERIE = "serie"; 
	public static final String FIELD_VALORCERRADO = "valorCerrado"; 
	public static final String FIELD_VALORRESERVADO = "valorReservado"; 
	public static final String FIELD_FECHAFINGARANTIA = "fechaFinGarantia"; 
	public static final String FIELD_CODIGOSERVICIO = "codigoServicio"; 
	public static final String FIELD_ANSENPROCESO = "ansEnProceso"; 
	public static final String FIELD_MARCA = "marca"; 
	public static final String FIELD_FIRMA = "firma"; 
	public static final String FIELD_CREACION = "creacion"; 
	public static final String FIELD_FACTURASERVICIOS = "facturaServicios"; 
	public static final String FIELD_FORMULARIOSALIDAID = "formularioSalidaId"; 
	public static final String FIELD_CODIGOREPUESTO = "codigoRepuesto"; 
	public static final String FIELD_CELULARRESPONSABLE = "celularResponsable"; 
	public static final String FIELD_USUARIO = "usuario"; 
	public static final String FIELD_ULTIMAACTUALIZACION = "ultimaActualizacion"; 
	public static final String FIELD_EVIDENCIA = "evidencia"; 
	public static final String FIELD_VALORSINIVA = "valorSinIva"; 
	public static final String FIELD_PLACA = "placa"; 
	public static final String FIELD_TALLER = "tallerId"; 
	public static final String FIELD_CIERRE = "cierre"; 
	public static final String FIELD_VALORIVA = "valorIva"; 
	public static final String FIELD_FORMULARIOINGRESOID = "formularioIngresoId"; 
	public static final String FIELD_ADICIONAL = "adicional"; 
	public static final String FIELD_FECHAANSESTADO = "fechaAnsEstado"; 
	public static final String FIELD_FECHA = "fecha"; 
	public static final String FIELD_CORREOSNOTIFICACION = "correosNotificacion"; 
	public static final String FIELD_DATOSEXTRAVEHICULO = "datosExtraVehiculo"; 
	public static final String FIELD_UNIDADES = "unidades"; 
	public static final String FIELD_KILOMETRAJE = "kilometraje"; 
	public static final String FIELD_FOTOKILOMETRAJE = "fotoKilometraje"; 
	public static final String FIELD_MENSAJESSISTEMA = "mensajesSistema"; 
	public static final String FIELD_SUBTOTALSERVICIOS = "subtotalServicios"; 
	public static final String FIELD_RESPONSABLE = "responsable"; 
	public static final String FIELD_ALIAS = "alias"; 
	public static final String FIELD_FORMULARIOINGRESO = "formularioIngresoId"; 
	public static final String FIELD_NOMBREREPUESTO = "nombreRepuesto"; 
	public static final String FIELD_APROBADO = "aprobado"; 
	public static final String FIELD_RECIBEASATISFACCION = "recibeASatisfaccion"; 
	public static final String FIELD_CATEGORIA = "categoria"; 
	public static final String FIELD_NOMBRESERVICIO = "nombreServicio"; 
	public static final String FIELD_FECHAINICIO = "fechaInicio"; 
	public static final String FIELD_FOTOPLACA = "fotoPlaca"; 
	public static final String FIELD_TOTALCERRADO = "totalCerrado"; 
	public static final String FIELD_FECHALIMITE = "fechaLimite"; 
	public static final String FIELD_REINCIDENTE = "reincidente"; 
	public static final String FIELD_CLASEVEHICULO = "claseVehiculo"; 
	public static final String FIELD_PRIORIDAD = "prioridad"; 
	public static final String FIELD_DESCRIPCION = "descripcion"; 
	public static final String FIELD_ALARMA = "alarma"; 
	public static final String FIELD_CODIGO = "codigo"; 
	public static final String FIELD_CONTRATO = "contratoId"; 
	public static final String FIELD_FECHAANSCANCELACION = "fechaAnsCancelacion"; 
	public static final String FIELD_ALARMAGENERADA = "alarmaGenerada"; 
	public static final String FIELD_ENTIDAD = "entidadId"; 
	public static final String FIELD_EMAILRESPONSABLE = "emailResponsable"; 
	public static final String FIELD_VALORPRESUPUESTO = "valorPresupuesto"; 
	public static final String FIELD_TIPOMANTENIMIENTO = "tipoMantenimientoId"; 
	public static final String FIELD_NOMBRE = "nombre"; 
	public static final String FIELD_SUBTOTALREPUESTOS = "subtotalRepuestos"; 
	public static final String FIELD_ESTADO = "estado"; 
	public static final String FIELD_NOTAS = "notas"; 
	public static final String FIELD_USUARIOCREACION = "usuarioCreacion"; 
	public static final String FIELD_TOTALCOTIZADO = "totalCotizado"; 
	public static final String FIELD_TIPOCOMBUSTIBLE = "tipoCombustible"; 
	public static final String FIELD_ACTIVO = "activo"; 
	public static final String FIELD_FACTURAREPUESTOS = "facturaRepuestos"; 

/* Lista complementaria de filtros con key por tabla */

/** OrdenTrabajo.placa: String*/
	public static final String ORDENTRABAJO_PLACA = "placa"; 
/** OrdenTrabajo.alias: String*/
	public static final String ORDENTRABAJO_ALIAS = "alias"; 
/** OrdenTrabajo.marca: String*/
	public static final String ORDENTRABAJO_MARCA = "marca"; 
/** OrdenTrabajo.serie: String*/
	public static final String ORDENTRABAJO_SERIE = "serie"; 
/** OrdenTrabajo.claseVehiculo: String*/
	public static final String ORDENTRABAJO_CLASEVEHICULO = "claseVehiculo"; 
/** OrdenTrabajo.datosExtraVehiculo: String*/
	public static final String ORDENTRABAJO_DATOSEXTRAVEHICULO = "datosExtraVehiculo"; 
/** OrdenTrabajo.tipoMantenimiento: Entity*/
	public static final String ORDENTRABAJO_TIPOMANTENIMIENTO = "tipoMantenimientoId"; 
/** OrdenTrabajo.creacion: LocalDateTime*/
	public static final String ORDENTRABAJO_CREACION = "creacion"; 
/** OrdenTrabajo.usuarioCreacion: String*/
	public static final String ORDENTRABAJO_USUARIOCREACION = "usuarioCreacion"; 
/** OrdenTrabajo.entidad: Entity*/
	public static final String ORDENTRABAJO_ENTIDAD = "entidadId"; 
/** OrdenTrabajo.prioridad: Enum*/
	public static final String ORDENTRABAJO_PRIORIDAD = "prioridad"; 
/** OrdenTrabajo.estado: Enum*/
	public static final String ORDENTRABAJO_ESTADO = "estado"; 
/** OrdenTrabajo.descripcion: String*/
	public static final String ORDENTRABAJO_DESCRIPCION = "descripcion"; 
/** OrdenTrabajo.taller: Entity*/
	public static final String ORDENTRABAJO_TALLER = "tallerId"; 
/** OrdenTrabajo.contrato: Entity*/
	public static final String ORDENTRABAJO_CONTRATO = "contratoId"; 
/** OrdenTrabajo.formularioIngresoId: Long*/
	public static final String ORDENTRABAJO_FORMULARIOINGRESOID = "formularioIngresoId"; 
/** OrdenTrabajo.formularioSalidaId: Long*/
	public static final String ORDENTRABAJO_FORMULARIOSALIDAID = "formularioSalidaId"; 
/** OrdenTrabajo.cierre: LocalDateTime*/
	public static final String ORDENTRABAJO_CIERRE = "cierre"; 
/** OrdenTrabajo.notas: String*/
	public static final String ORDENTRABAJO_NOTAS = "notas"; 
/** OrdenTrabajo.alarma: Boolean*/
	public static final String ORDENTRABAJO_ALARMA = "alarma"; 
/** OrdenTrabajo.subtotalRepuestos: Double*/
	public static final String ORDENTRABAJO_SUBTOTALREPUESTOS = "subtotalRepuestos"; 
/** OrdenTrabajo.subtotalServicios: Double*/
	public static final String ORDENTRABAJO_SUBTOTALSERVICIOS = "subtotalServicios"; 
/** OrdenTrabajo.totalCotizado: Double*/
	public static final String ORDENTRABAJO_TOTALCOTIZADO = "totalCotizado"; 
/** OrdenTrabajo.totalCerrado: Double*/
	public static final String ORDENTRABAJO_TOTALCERRADO = "totalCerrado"; 
/** OrdenTrabajo.facturaRepuestos: String*/
	public static final String ORDENTRABAJO_FACTURAREPUESTOS = "facturaRepuestos"; 
/** OrdenTrabajo.facturaServicios: String*/
	public static final String ORDENTRABAJO_FACTURASERVICIOS = "facturaServicios"; 
/** OrdenTrabajo.reincidente: Integer*/
	public static final String ORDENTRABAJO_REINCIDENTE = "reincidente"; 
/** OrdenTrabajo.fechaAnsEstado: LocalDateTime*/
	public static final String ORDENTRABAJO_FECHAANSESTADO = "fechaAnsEstado"; 
/** OrdenTrabajo.fechaAnsCancelacion: LocalDateTime*/
	public static final String ORDENTRABAJO_FECHAANSCANCELACION = "fechaAnsCancelacion"; 
/** Entidad.codigo: String*/
	public static final String ENTIDAD_CODIGO = "codigo"; 
/** Entidad.nombre: String*/
	public static final String ENTIDAD_NOMBRE = "nombre"; 
/** Taller.codigo: String*/
	public static final String TALLER_CODIGO = "codigo"; 
/** Taller.nombre: String*/
	public static final String TALLER_NOMBRE = "nombre"; 
/** TipoMantenimiento.codigo: String*/
	public static final String TIPOMANTENIMIENTO_CODIGO = "codigo"; 
/** TipoMantenimiento.nombre: String*/
	public static final String TIPOMANTENIMIENTO_NOMBRE = "nombre"; 
/** TipoMantenimiento.ansEnProceso: Integer*/
	public static final String TIPOMANTENIMIENTO_ANSENPROCESO = "ansEnProceso"; 
/** TrazabilidadOt.otId: Long*/
	public static final String TRAZABILIDADOT_OTID = "otId"; 
/** TrazabilidadOt.fecha: LocalDateTime*/
	public static final String TRAZABILIDADOT_FECHA = "fecha"; 
/** TrazabilidadOt.fechaFin: LocalDateTime*/
	public static final String TRAZABILIDADOT_FECHAFIN = "fechaFin"; 
/** TrazabilidadOt.usuario: String*/
	public static final String TRAZABILIDADOT_USUARIO = "usuario"; 
/** TrazabilidadOt.descripcion: String*/
	public static final String TRAZABILIDADOT_DESCRIPCION = "descripcion"; 
/** TrazabilidadOt.notas: String*/
	public static final String TRAZABILIDADOT_NOTAS = "notas"; 
/** TrazabilidadOt.fechaLimite: LocalDateTime*/
	public static final String TRAZABILIDADOT_FECHALIMITE = "fechaLimite"; 
/** FormularioIngreso.otId: Long*/
	public static final String FORMULARIOINGRESO_OTID = "otId"; 
/** FormularioIngreso.fecha: LocalDateTime*/
	public static final String FORMULARIOINGRESO_FECHA = "fecha"; 
/** FormularioIngreso.usuario: String*/
	public static final String FORMULARIOINGRESO_USUARIO = "usuario"; 
/** FormularioIngreso.placa: String*/
	public static final String FORMULARIOINGRESO_PLACA = "placa"; 
/** FormularioIngreso.marca: String*/
	public static final String FORMULARIOINGRESO_MARCA = "marca"; 
/** FormularioIngreso.serie: String*/
	public static final String FORMULARIOINGRESO_SERIE = "serie"; 
/** FormularioIngreso.claseVehiculo: String*/
	public static final String FORMULARIOINGRESO_CLASEVEHICULO = "claseVehiculo"; 
/** FormularioIngreso.tipoCombustible: String*/
	public static final String FORMULARIOINGRESO_TIPOCOMBUSTIBLE = "tipoCombustible"; 
/** FormularioIngreso.responsable: String*/
	public static final String FORMULARIOINGRESO_RESPONSABLE = "responsable"; 
/** FormularioIngreso.celularResponsable: String*/
	public static final String FORMULARIOINGRESO_CELULARRESPONSABLE = "celularResponsable"; 
/** FormularioIngreso.emailResponsable: String*/
	public static final String FORMULARIOINGRESO_EMAILRESPONSABLE = "emailResponsable"; 
/** FormularioIngreso.kilometraje: Integer*/
	public static final String FORMULARIOINGRESO_KILOMETRAJE = "kilometraje"; 
/** FormularioIngreso.fotoPlaca: String*/
	public static final String FORMULARIOINGRESO_FOTOPLACA = "fotoPlaca"; 
/** FormularioIngreso.fotoKilometraje: String*/
	public static final String FORMULARIOINGRESO_FOTOKILOMETRAJE = "fotoKilometraje"; 
/** FormularioIngreso.notas: String*/
	public static final String FORMULARIOINGRESO_NOTAS = "notas"; 
/** FormularioIngreso.firma: String*/
	public static final String FORMULARIOINGRESO_FIRMA = "firma"; 
/** FormularioIngreso.tieneHerramientas: Boolean*/
	public static final String FORMULARIOINGRESO_TIENEHERRAMIENTAS = "tieneHerramientas"; 
/** FormularioSalida.otId: Long*/
	public static final String FORMULARIOSALIDA_OTID = "otId"; 
/** FormularioSalida.fecha: LocalDateTime*/
	public static final String FORMULARIOSALIDA_FECHA = "fecha"; 
/** FormularioSalida.usuario: String*/
	public static final String FORMULARIOSALIDA_USUARIO = "usuario"; 
/** FormularioSalida.formularioIngreso: Entity*/
	public static final String FORMULARIOSALIDA_FORMULARIOINGRESO = "formularioIngresoId"; 
/** FormularioSalida.notas: String*/
	public static final String FORMULARIOSALIDA_NOTAS = "notas"; 
/** FormularioSalida.firma: String*/
	public static final String FORMULARIOSALIDA_FIRMA = "firma"; 
/** FormularioSalida.recibeASatisfaccion: Boolean*/
	public static final String FORMULARIOSALIDA_RECIBEASATISFACCION = "recibeASatisfaccion"; 
/** RepuestosOt.otId: Long*/
	public static final String REPUESTOSOT_OTID = "otId"; 
/** RepuestosOt.fecha: LocalDateTime*/
	public static final String REPUESTOSOT_FECHA = "fecha"; 
/** RepuestosOt.usuario: String*/
	public static final String REPUESTOSOT_USUARIO = "usuario"; 
/** RepuestosOt.codigoRepuesto: String*/
	public static final String REPUESTOSOT_CODIGOREPUESTO = "codigoRepuesto"; 
/** RepuestosOt.nombreRepuesto: String*/
	public static final String REPUESTOSOT_NOMBREREPUESTO = "nombreRepuesto"; 
/** RepuestosOt.unidades: Integer*/
	public static final String REPUESTOSOT_UNIDADES = "unidades"; 
/** RepuestosOt.valorSinIva: Double*/
	public static final String REPUESTOSOT_VALORSINIVA = "valorSinIva"; 
/** RepuestosOt.valorIva: Double*/
	public static final String REPUESTOSOT_VALORIVA = "valorIva"; 
/** RepuestosOt.fechaFinGarantia: LocalDate*/
	public static final String REPUESTOSOT_FECHAFINGARANTIA = "fechaFinGarantia"; 
/** RepuestosOt.notas: String*/
	public static final String REPUESTOSOT_NOTAS = "notas"; 
/** RepuestosOt.adicional: Boolean*/
	public static final String REPUESTOSOT_ADICIONAL = "adicional"; 
/** RepuestosOt.aprobado: Boolean*/
	public static final String REPUESTOSOT_APROBADO = "aprobado"; 
/** RepuestosOt.evidencia: String*/
	public static final String REPUESTOSOT_EVIDENCIA = "evidencia"; 
/** ServiciosOt.otId: Long*/
	public static final String SERVICIOSOT_OTID = "otId"; 
/** ServiciosOt.fecha: LocalDateTime*/
	public static final String SERVICIOSOT_FECHA = "fecha"; 
/** ServiciosOt.usuario: String*/
	public static final String SERVICIOSOT_USUARIO = "usuario"; 
/** ServiciosOt.codigoServicio: String*/
	public static final String SERVICIOSOT_CODIGOSERVICIO = "codigoServicio"; 
/** ServiciosOt.nombreServicio: String*/
	public static final String SERVICIOSOT_NOMBRESERVICIO = "nombreServicio"; 
/** ServiciosOt.valorSinIva: Double*/
	public static final String SERVICIOSOT_VALORSINIVA = "valorSinIva"; 
/** ServiciosOt.valorIva: Double*/
	public static final String SERVICIOSOT_VALORIVA = "valorIva"; 
/** ServiciosOt.notas: String*/
	public static final String SERVICIOSOT_NOTAS = "notas"; 
/** ServiciosOt.adicional: Boolean*/
	public static final String SERVICIOSOT_ADICIONAL = "adicional"; 
/** ServiciosOt.aprobado: Boolean*/
	public static final String SERVICIOSOT_APROBADO = "aprobado"; 
/** ServiciosOt.unidades: Integer*/
	public static final String SERVICIOSOT_UNIDADES = "unidades"; 
/** ServiciosOt.evidencia: String*/
	public static final String SERVICIOSOT_EVIDENCIA = "evidencia"; 
/** Contrato.codigo: String*/
	public static final String CONTRATO_CODIGO = "codigo"; 
/** Contrato.descripcion: String*/
	public static final String CONTRATO_DESCRIPCION = "descripcion"; 
/** Contrato.fechaInicio: LocalDate*/
	public static final String CONTRATO_FECHAINICIO = "fechaInicio"; 
/** Contrato.fechaFin: LocalDate*/
	public static final String CONTRATO_FECHAFIN = "fechaFin"; 
/** Contrato.activo: Boolean*/
	public static final String CONTRATO_ACTIVO = "activo"; 
/** Contrato.correosNotificacion: String*/
	public static final String CONTRATO_CORREOSNOTIFICACION = "correosNotificacion"; 
/** Presupuesto.contrato: Entity*/
	public static final String PRESUPUESTO_CONTRATO = "contratoId"; 
/** Presupuesto.categoria: Enum*/
	public static final String PRESUPUESTO_CATEGORIA = "categoria"; 
/** Presupuesto.entidad: Entity*/
	public static final String PRESUPUESTO_ENTIDAD = "entidadId"; 
/** Presupuesto.taller: Entity*/
	public static final String PRESUPUESTO_TALLER = "tallerId"; 
/** Presupuesto.valorPresupuesto: Double*/
	public static final String PRESUPUESTO_VALORPRESUPUESTO = "valorPresupuesto"; 
/** Presupuesto.estado: Enum*/
	public static final String PRESUPUESTO_ESTADO = "estado"; 
/** Presupuesto.notas: String*/
	public static final String PRESUPUESTO_NOTAS = "notas"; 
/** Presupuesto.ultimaActualizacion: LocalDateTime*/
	public static final String PRESUPUESTO_ULTIMAACTUALIZACION = "ultimaActualizacion"; 
/** Presupuesto.valorCerrado: Double*/
	public static final String PRESUPUESTO_VALORCERRADO = "valorCerrado"; 
/** Presupuesto.valorReservado: Double*/
	public static final String PRESUPUESTO_VALORRESERVADO = "valorReservado"; 
/** Presupuesto.mensajesSistema: String*/
	public static final String PRESUPUESTO_MENSAJESSISTEMA = "mensajesSistema"; 
/** Presupuesto.alarmaGenerada: Boolean*/
	public static final String PRESUPUESTO_ALARMAGENERADA = "alarmaGenerada"; 
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
