package com.ospinternational.sm.smpa.api.defaults.enums.seguridad;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Interfaz para las constantes de los filtros y otros sobre la entidades del componente seguridad
 * @author OSP International
 *
 */
public interface FilterSeguridadApi {

	
	public static String DEFAULT_DATE_FORMAT = "MM/dd/yyyy HH:mm:ss";
	
	/**Filtro generico   */
	public static String FILTER = "FILTER";
	
	public static final String FIELD_ID = "id";
	public static final String FIELD_NIT = "nit"; 
	public static final String FIELD_ORGANIZACION = "organizacionId"; 
	public static final String FIELD_CATEGORIATALLER = "categoriaTallerId"; 
	public static final String FIELD_OBSERVACIONES = "observaciones"; 
	public static final String FIELD_DOMINIO = "dominioId"; 
	public static final String FIELD_APELLIDOS = "apellidos"; 
	public static final String FIELD_NIVEL = "nivel"; 
	public static final String FIELD_CELULAR = "celular"; 
	public static final String FIELD_ACCION = "accion"; 
	public static final String FIELD_PERMISO = "permisoId"; 
	public static final String FIELD_AREA = "area"; 
	public static final String FIELD_CATEGORIA = "categoria"; 
	public static final String FIELD_DIRECCION = "direccion"; 
	public static final String FIELD_CREACION = "creacion"; 
	public static final String FIELD_FECHAACTUALIZACION = "fechaActualizacion"; 
	public static final String FIELD_FECHACREACION = "fechaCreacion"; 
	public static final String FIELD_PUSHKEY = "pushKey"; 
	public static final String FIELD_ROL = "rolId"; 
	public static final String FIELD_EXPIRAPASSWORD = "expiraPassword"; 
	public static final String FIELD_USUARIO = "usuarioId"; 
	public static final String FIELD_DESCRIPCION = "descripcion"; 
	public static final String FIELD_CODIGO = "codigo"; 
	public static final String FIELD_ULTIMOCAMBIO = "ultimoCambio"; 
	public static final String FIELD_EMAIL = "email"; 
	public static final String FIELD_HABILITADO = "habilitado"; 
	public static final String FIELD_NOMBRE = "nombre"; 
	public static final String FIELD_HABILITAR = "habilitar"; 
	public static final String FIELD_LOGO = "logo"; 
	public static final String FIELD_CORREOSNOTIFICACION = "correosNotificacion"; 
	public static final String FIELD_FECHA = "fecha"; 

/* Lista complementaria de filtros con key por tabla */

/** Dominio.nombre: String*/
	public static final String DOMINIO_NOMBRE = "nombre"; 
/** Dominio.habilitado: Boolean*/
	public static final String DOMINIO_HABILITADO = "habilitado"; 
/** Dominio.codigo: String*/
	public static final String DOMINIO_CODIGO = "codigo"; 
/** Rol.codigo: String*/
	public static final String ROL_CODIGO = "codigo"; 
/** Rol.nombre: String*/
	public static final String ROL_NOMBRE = "nombre"; 
/** Rol.categoria: Enum*/
	public static final String ROL_CATEGORIA = "categoria"; 
/** Rol.nivel: Integer*/
	public static final String ROL_NIVEL = "nivel"; 
/** Rol.descripcion: String*/
	public static final String ROL_DESCRIPCION = "descripcion"; 
/** Rol.ultimoCambio: LocalDateTime*/
	public static final String ROL_ULTIMOCAMBIO = "ultimoCambio"; 
/** Rol.creacion: LocalDateTime*/
	public static final String ROL_CREACION = "creacion"; 
/** Organizacion.codigo: String*/
	public static final String ORGANIZACION_CODIGO = "codigo"; 
/** Organizacion.nombre: String*/
	public static final String ORGANIZACION_NOMBRE = "nombre"; 
/** Organizacion.categoria: Enum*/
	public static final String ORGANIZACION_CATEGORIA = "categoria"; 
/** Organizacion.categoriaTaller: Entity*/
	public static final String ORGANIZACION_CATEGORIATALLER = "categoriaTallerId"; 
/** Organizacion.logo: String*/
	public static final String ORGANIZACION_LOGO = "logo"; 
/** Organizacion.email: String*/
	public static final String ORGANIZACION_EMAIL = "email"; 
/** Organizacion.direccion: String*/
	public static final String ORGANIZACION_DIRECCION = "direccion"; 
/** Organizacion.nit: String*/
	public static final String ORGANIZACION_NIT = "nit"; 
/** Organizacion.observaciones: String*/
	public static final String ORGANIZACION_OBSERVACIONES = "observaciones"; 
/** Organizacion.correosNotificacion: String*/
	public static final String ORGANIZACION_CORREOSNOTIFICACION = "correosNotificacion"; 
/** Usuario.email: String*/
	public static final String USUARIO_EMAIL = "email"; 
/** Usuario.rol: Entity*/
	public static final String USUARIO_ROL = "rolId"; 
/** Usuario.organizacion: Entity*/
	public static final String USUARIO_ORGANIZACION = "organizacionId"; 
/** Usuario.habilitar: Boolean*/
	public static final String USUARIO_HABILITAR = "habilitar"; 
/** Usuario.nombre: String*/
	public static final String USUARIO_NOMBRE = "nombre"; 
/** Usuario.apellidos: String*/
	public static final String USUARIO_APELLIDOS = "apellidos"; 
/** Usuario.celular: String*/
	public static final String USUARIO_CELULAR = "celular"; 
/** Usuario.expiraPassword: LocalDateTime*/
	public static final String USUARIO_EXPIRAPASSWORD = "expiraPassword"; 
/** Usuario.fechaActualizacion: LocalDateTime*/
	public static final String USUARIO_FECHAACTUALIZACION = "fechaActualizacion"; 
/** Usuario.fechaCreacion: LocalDateTime*/
	public static final String USUARIO_FECHACREACION = "fechaCreacion"; 
/** Usuario.area: String*/
	public static final String USUARIO_AREA = "area"; 
/** Usuario.dominio: Entity*/
	public static final String USUARIO_DOMINIO = "dominioId"; 
/** Usuario.pushKey: String*/
	public static final String USUARIO_PUSHKEY = "pushKey"; 
/** Permiso.codigo: String*/
	public static final String PERMISO_CODIGO = "codigo"; 
/** Permiso.descripcion: String*/
	public static final String PERMISO_DESCRIPCION = "descripcion"; 
/** PermisoRol.rol: Entity*/
	public static final String PERMISOROL_ROL = "rolId"; 
/** PermisoRol.permiso: Entity*/
	public static final String PERMISOROL_PERMISO = "permisoId"; 
/** PermisoRol.fechaCreacion: LocalDateTime*/
	public static final String PERMISOROL_FECHACREACION = "fechaCreacion"; 
/** AuditoriaUsuarios.accion: Enum*/
	public static final String AUDITORIAUSUARIOS_ACCION = "accion"; 
/** AuditoriaUsuarios.fecha: LocalDateTime*/
	public static final String AUDITORIAUSUARIOS_FECHA = "fecha"; 
/** AuditoriaUsuarios.usuario: Entity*/
	public static final String AUDITORIAUSUARIOS_USUARIO = "usuarioId"; 
/** CategoriaTaller.codigo: String*/
	public static final String CATEGORIATALLER_CODIGO = "codigo"; 
/** CategoriaTaller.descripcion: String*/
	public static final String CATEGORIATALLER_DESCRIPCION = "descripcion"; 
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
