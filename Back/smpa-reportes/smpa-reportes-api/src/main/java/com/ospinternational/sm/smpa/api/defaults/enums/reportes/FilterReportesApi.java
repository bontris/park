package com.ospinternational.sm.smpa.api.defaults.enums.reportes;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Interfaz para las constantes de los filtros y otros sobre la entidades del componente reportes
 * @author OSP International
 *
 */
public interface FilterReportesApi {

	
	public static String DEFAULT_DATE_FORMAT = "MM/dd/yyyy HH:mm:ss";
	
	/**Filtro generico   */
	public static String FILTER = "FILTER";
	
	public static final String FIELD_ID = "id";
	public static final String FIELD_HABILITADOPERFILADMINISTRADOR = "habilitadoPerfilAdministrador"; 
	public static final String FIELD_MENSAJE = "mensajeId"; 
	public static final String FIELD_ASUNTO = "asunto"; 
	public static final String FIELD_PROCESADO = "procesado"; 
	public static final String FIELD_ENTREGADO = "entregado"; 
	public static final String FIELD_TEMA = "temaId"; 
	public static final String FIELD_CODIGOMEDIA = "codigoMedia"; 
	public static final String FIELD_FECHAENTREGADO = "fechaEntregado"; 
	public static final String FIELD_HABILITADOEMAIL = "habilitadoEmail"; 
	public static final String FIELD_USUARIOID = "usuarioId"; 
	public static final String FIELD_LEIDO = "leido"; 
	public static final String FIELD_HABILITADOPERFILTALLER = "habilitadoPerfilTaller"; 
	public static final String FIELD_HABILITADOPERFILENTIDAD = "habilitadoPerfilEntidad"; 
	public static final String FIELD_CREACION = "creacion"; 
	public static final String FIELD_CORREO = "correo"; 
	public static final String FIELD_FECHALEIDO = "fechaLeido"; 
	public static final String FIELD_AVANCE = "avance"; 
	public static final String FIELD_CODIGO = "codigo"; 
	public static final String FIELD_LOG = "log"; 
	public static final String FIELD_CONTENIDO = "contenido"; 
	public static final String FIELD_PARAMETROS = "parametros"; 
	public static final String FIELD_HABILITADO = "habilitado"; 
	public static final String FIELD_NOMBRE = "nombre"; 
	public static final String FIELD_HABILITADOPERFILSUPERVISOR = "habilitadoPerfilSupervisor"; 
	public static final String FIELD_TIPO = "tipo"; 
	public static final String FIELD_FECHAENVIO = "fechaEnvio"; 
	public static final String FIELD_FECHA = "fecha"; 
	public static final String FIELD_USUARIOCREACION = "usuarioCreacion"; 
	public static final String FIELD_TIPONOTIFICACION = "tipoNotificacion"; 
	public static final String FIELD_ERROR = "error"; 

/* Lista complementaria de filtros con key por tabla */

/** Tema.codigo: String*/
	public static final String TEMA_CODIGO = "codigo"; 
/** Tema.nombre: String*/
	public static final String TEMA_NOMBRE = "nombre"; 
/** Tema.habilitado: Boolean*/
	public static final String TEMA_HABILITADO = "habilitado"; 
/** Tema.habilitadoPerfilAdministrador: Boolean*/
	public static final String TEMA_HABILITADOPERFILADMINISTRADOR = "habilitadoPerfilAdministrador"; 
/** Tema.habilitadoPerfilSupervisor: Boolean*/
	public static final String TEMA_HABILITADOPERFILSUPERVISOR = "habilitadoPerfilSupervisor"; 
/** Tema.habilitadoPerfilEntidad: Boolean*/
	public static final String TEMA_HABILITADOPERFILENTIDAD = "habilitadoPerfilEntidad"; 
/** Tema.habilitadoPerfilTaller: Boolean*/
	public static final String TEMA_HABILITADOPERFILTALLER = "habilitadoPerfilTaller"; 
/** Tema.habilitadoEmail: Boolean*/
	public static final String TEMA_HABILITADOEMAIL = "habilitadoEmail"; 
/** SuscripcionTema.tema: Entity*/
	public static final String SUSCRIPCIONTEMA_TEMA = "temaId"; 
/** SuscripcionTema.usuarioId: Long*/
	public static final String SUSCRIPCIONTEMA_USUARIOID = "usuarioId"; 
/** Mensaje.tema: Entity*/
	public static final String MENSAJE_TEMA = "temaId"; 
/** Mensaje.asunto: String*/
	public static final String MENSAJE_ASUNTO = "asunto"; 
/** Mensaje.contenido: String*/
	public static final String MENSAJE_CONTENIDO = "contenido"; 
/** Mensaje.fechaEnvio: LocalDateTime*/
	public static final String MENSAJE_FECHAENVIO = "fechaEnvio"; 
/** Mensaje.creacion: LocalDateTime*/
	public static final String MENSAJE_CREACION = "creacion"; 
/** Mensaje.usuarioCreacion: String*/
	public static final String MENSAJE_USUARIOCREACION = "usuarioCreacion"; 
/** Mensaje.procesado: Boolean*/
	public static final String MENSAJE_PROCESADO = "procesado"; 
/** Notificacion.mensaje: Entity*/
	public static final String NOTIFICACION_MENSAJE = "mensajeId"; 
/** Notificacion.tipoNotificacion: Enum*/
	public static final String NOTIFICACION_TIPONOTIFICACION = "tipoNotificacion"; 
/** Notificacion.usuarioId: Long*/
	public static final String NOTIFICACION_USUARIOID = "usuarioId"; 
/** Notificacion.correo: String*/
	public static final String NOTIFICACION_CORREO = "correo"; 
/** Notificacion.fecha: LocalDateTime*/
	public static final String NOTIFICACION_FECHA = "fecha"; 
/** Notificacion.entregado: Boolean*/
	public static final String NOTIFICACION_ENTREGADO = "entregado"; 
/** Notificacion.fechaEntregado: LocalDateTime*/
	public static final String NOTIFICACION_FECHAENTREGADO = "fechaEntregado"; 
/** Notificacion.leido: Boolean*/
	public static final String NOTIFICACION_LEIDO = "leido"; 
/** Notificacion.fechaLeido: LocalDateTime*/
	public static final String NOTIFICACION_FECHALEIDO = "fechaLeido"; 
/** Notificacion.log: String*/
	public static final String NOTIFICACION_LOG = "log"; 
/** Reportes.tipo: String*/
	public static final String REPORTES_TIPO = "tipo"; 
/** Reportes.parametros: String*/
	public static final String REPORTES_PARAMETROS = "parametros"; 
/** Reportes.codigo: String*/
	public static final String REPORTES_CODIGO = "codigo"; 
/** Reportes.creacion: LocalDateTime*/
	public static final String REPORTES_CREACION = "creacion"; 
/** Reportes.avance: Integer*/
	public static final String REPORTES_AVANCE = "avance"; 
/** Reportes.codigoMedia: String*/
	public static final String REPORTES_CODIGOMEDIA = "codigoMedia"; 
/** Reportes.error: String*/
	public static final String REPORTES_ERROR = "error"; 
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
