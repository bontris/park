package com.ospinternational.sm.smpa.api.defaults.enums.parametros;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Interfaz para las constantes de los filtros y otros sobre la entidades del componente parametros
 * @author OSP International
 *
 */
public interface FilterParametrosApi {

	
	public static String DEFAULT_DATE_FORMAT = "MM/dd/yyyy HH:mm:ss";
	
	/**Filtro generico   */
	public static String FILTER = "FILTER";
	
	public static final String FIELD_ID = "id";


	public static final String FIELD_DESCRIPCION = "descripcion"; 
	public static final String FIELD_CODIGO = "codigo"; 
	public static final String FIELD_VALOR = "valor"; 

/* Lista complementaria de filtros con key por tabla */

/** Parametro.codigo: String*/
	public static final String PARAMETRO_CODIGO = "codigo"; 
/** Parametro.valor: String*/
	public static final String PARAMETRO_VALOR = "valor"; 
/** Parametro.descripcion: String*/
	public static final String PARAMETRO_DESCRIPCION = "descripcion"; 
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
