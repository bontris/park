package com.ospinternational.sm.smpa.api.defaults.enums.entidades;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Interfaz para las constantes de los filtros y otros sobre la entidades del componente entidades
 * @author OSP International
 *
 */
public interface FilterEntidadesApi {

	
	public static String DEFAULT_DATE_FORMAT = "MM/dd/yyyy HH:mm:ss";
	
	/**Filtro generico   */
	public static String FILTER = "FILTER";
	
	public static final String FIELD_ID = "id";


	public static final String FIELD_CLASEVEHICULO = "claseVehiculo"; 
	public static final String FIELD_OBSERVACIONES = "observaciones"; 
	public static final String FIELD_CODIGO = "codigo"; 
	public static final String FIELD_PLACA = "placa"; 
	public static final String FIELD_ALIAS = "alias"; 
	public static final String FIELD_SERIE = "serie"; 
	public static final String FIELD_MODELO = "modelo"; 
	public static final String FIELD_ENTIDAD = "entidadId"; 
	public static final String FIELD_MARCA = "marca"; 
	public static final String FIELD_NOMBRE = "nombre"; 
	public static final String FIELD_FINSERVICIO = "finServicio"; 
	public static final String FIELD_INICIOSERVICIO = "inicioServicio"; 
	public static final String FIELD_CREACION = "creacion"; 
	public static final String FIELD_TIPOCOMBUSTIBLE = "tipoCombustible"; 
	public static final String FIELD_ACTIVO = "activo"; 

/* Lista complementaria de filtros con key por tabla */

/** Entidad.codigo: String*/
	public static final String ENTIDAD_CODIGO = "codigo"; 
/** Entidad.nombre: String*/
	public static final String ENTIDAD_NOMBRE = "nombre"; 
/** Vehiculo.placa: String*/
	public static final String VEHICULO_PLACA = "placa"; 
/** Vehiculo.entidad: Entity*/
	public static final String VEHICULO_ENTIDAD = "entidadId"; 
/** Vehiculo.alias: String*/
	public static final String VEHICULO_ALIAS = "alias"; 
/** Vehiculo.marca: String*/
	public static final String VEHICULO_MARCA = "marca"; 
/** Vehiculo.serie: String*/
	public static final String VEHICULO_SERIE = "serie"; 
/** Vehiculo.modelo: Integer*/
	public static final String VEHICULO_MODELO = "modelo"; 
/** Vehiculo.claseVehiculo: String*/
	public static final String VEHICULO_CLASEVEHICULO = "claseVehiculo"; 
/** Vehiculo.tipoCombustible: String*/
	public static final String VEHICULO_TIPOCOMBUSTIBLE = "tipoCombustible"; 
/** Vehiculo.activo: Boolean*/
	public static final String VEHICULO_ACTIVO = "activo"; 
/** Vehiculo.creacion: LocalDateTime*/
	public static final String VEHICULO_CREACION = "creacion"; 
/** Vehiculo.inicioServicio: LocalDate*/
	public static final String VEHICULO_INICIOSERVICIO = "inicioServicio"; 
/** Vehiculo.finServicio: LocalDate*/
	public static final String VEHICULO_FINSERVICIO = "finServicio"; 
/** Vehiculo.observaciones: String*/
	public static final String VEHICULO_OBSERVACIONES = "observaciones"; 
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
