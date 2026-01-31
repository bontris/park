package com.ospinternational.sm.smpa.api.defaults.enums.media;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Interfaz para las constantes de los filtros y otros sobre la entidades del componente media
 * @author OSP International
 *
 */
public interface FilterMediaApi {

	
	public static String DEFAULT_DATE_FORMAT = "MM/dd/yyyy HH:mm:ss";
	
	/**Filtro generico   */
	public static String FILTER = "FILTER";
	
	public static final String FIELD_ID = "id";


	public static final String FIELD_USUARIO = "usuario"; 
	public static final String FIELD_NOMBRE = "nombre"; 
	public static final String FIELD_TIPO = "tipo"; 
	public static final String FIELD_DESCRIPCION = "descripcion"; 
	public static final String FIELD_CODIGO = "codigo"; 
	public static final String FIELD_CREACION = "creacion"; 
	public static final String FIELD_RUTA = "ruta"; 
	public static final String FIELD_PUBLICO = "publico"; 

/* Lista complementaria de filtros con key por tabla */

/** Archivo.nombre: String*/
	public static final String ARCHIVO_NOMBRE = "nombre"; 
/** Archivo.codigo: String*/
	public static final String ARCHIVO_CODIGO = "codigo"; 
/** Archivo.tipo: String*/
	public static final String ARCHIVO_TIPO = "tipo"; 
/** Archivo.publico: Boolean*/
	public static final String ARCHIVO_PUBLICO = "publico"; 
/** Archivo.descripcion: String*/
	public static final String ARCHIVO_DESCRIPCION = "descripcion"; 
/** Archivo.usuario: String*/
	public static final String ARCHIVO_USUARIO = "usuario"; 
/** Archivo.ruta: String*/
	public static final String ARCHIVO_RUTA = "ruta"; 
/** Archivo.creacion: LocalDateTime*/
	public static final String ARCHIVO_CREACION = "creacion"; 
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
