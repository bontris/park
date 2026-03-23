package com.ospinternational.sm.smpa.api.defaults.enums.repuestos;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Interfaz para las constantes de los filtros y otros sobre la entidades del componente repuestos
 * @author OSP International
 *
 */
public interface FilterRepuestosApi {

	
	public static String DEFAULT_DATE_FORMAT = "MM/dd/yyyy HH:mm:ss";
	
	/**Filtro generico   */
	public static String FILTER = "FILTER";
	
	public static final String FIELD_ID = "id";
	public static final String FIELD_UNIDAD = "unidad"; 
	public static final String FIELD_PRECIO = "precio"; 
	public static final String FIELD_CATEGORIATALLER = "categoriaTallerId"; 
	public static final String FIELD_TIPOVEHICULO = "tipoVehiculoId"; 
	public static final String FIELD_SISTEMA = "sistemaId"; 
	public static final String FIELD_TIPOVEHICULO_SERIE = "tipoVehiculo.serieId"; 
	public static final String FIELD_REPUESTO_CODIGO = "repuesto.codigo"; 
	public static final String FIELD_REPUESTO_SUBSISTEMA = "repuesto.subsistemaId"; 
	public static final String FIELD_SERIE = "serieId"; 
	public static final String FIELD_SERVICIO_CODIGO = "servicio.codigo"; 
	public static final String FIELD_APROBADO = "aprobado"; 
	public static final String FIELD_TIPOVEHICULO_CODIGO = "tipoVehiculo.codigo"; 
	public static final String FIELD_SERVICIO = "servicioId"; 
	public static final String FIELD_SERVICIO_NOMBRE = "servicio.nombre"; 
	public static final String FIELD_MARCA = "marcaId"; 
	public static final String FIELD_SUBSISTEMA = "subsistemaId"; 
	public static final String FIELD_TIPOVEHICULO_TIPOCOMBUSTIBLE = "tipoVehiculo.tipoCombustible"; 
	public static final String FIELD_REPUESTO = "repuestoId"; 
	public static final String FIELD_SERVICIO_ID = "servicio.id"; 
	public static final String FIELD_SERVICIO_SUBSISTEMA = "servicio.subsistemaId"; 
	public static final String FIELD_REPUESTO_NOMBRE = "repuesto.nombre"; 
	public static final String FIELD_TIPOVEHICULO_MARCA = "tipoVehiculo.marcaId"; 
	public static final String FIELD_PERIODOGARANTIA = "periodoGarantia"; 
	public static final String FIELD_PRECIOUNIDAD = "precioUnidad"; 
	public static final String FIELD_SERVICIO_SISTEMA = "servicio.sistemaId"; 
	public static final String FIELD_DESCRIPCION = "descripcion"; 
	public static final String FIELD_CODIGO = "codigo"; 
	public static final String FIELD_SERVICIO_APROBADO = "servicio.aprobado"; 
	public static final String FIELD_SERVICIO_CATEGORIATALLER = "servicio.categoriaTallerId"; 
	public static final String FIELD_REPUESTO_TIPO = "repuesto.tipoId"; 
	public static final String FIELD_TIPOVEHICULO_ID = "tipoVehiculo.id"; 
	public static final String FIELD_NOMBRE = "nombre"; 
	public static final String FIELD_TIPOVEHICULO_CLASE = "tipoVehiculo.clase"; 
	public static final String FIELD_REPUESTO_CATEGORIATALLER = "repuesto.categoriaTallerId"; 
	public static final String FIELD_TIPO = "tipoId"; 
	public static final String FIELD_CLASE = "clase"; 
	public static final String FIELD_NOTAS = "notas"; 
	public static final String FIELD_PORCENTAJEIVA = "porcentajeIva"; 
	public static final String FIELD_REPUESTO_APROBADO = "repuesto.aprobado"; 
	public static final String FIELD_TIPOCOMBUSTIBLE = "tipoCombustible"; 
	public static final String FIELD_REPUESTO_ID = "repuesto.id"; 
	public static final String FIELD_REPUESTO_SISTEMA = "repuesto.sistemaId"; 

/* Lista complementaria de filtros con key por tabla */

/** Sistema.codigo: String*/
	public static final String SISTEMA_CODIGO = "codigo"; 
/** Sistema.nombre: String*/
	public static final String SISTEMA_NOMBRE = "nombre"; 
/** Subsistema.codigo: String*/
	public static final String SUBSISTEMA_CODIGO = "codigo"; 
/** Subsistema.nombre: String*/
	public static final String SUBSISTEMA_NOMBRE = "nombre"; 
/** Subsistema.sistema: Entity*/
	public static final String SUBSISTEMA_SISTEMA = "sistemaId"; 
/** TipoRepuesto.codigo: String*/
	public static final String TIPOREPUESTO_CODIGO = "codigo"; 
/** TipoRepuesto.nombre: String*/
	public static final String TIPOREPUESTO_NOMBRE = "nombre"; 
/** CategoriaTaller.codigo: String*/
	public static final String CATEGORIATALLER_CODIGO = "codigo"; 
/** CategoriaTaller.descripcion: String*/
	public static final String CATEGORIATALLER_DESCRIPCION = "descripcion"; 
/** Marca.nombre: String*/
	public static final String MARCA_NOMBRE = "nombre"; 
/** Marca.codigo: String*/
	public static final String MARCA_CODIGO = "codigo"; 
/** Serie.nombre: String*/
	public static final String SERIE_NOMBRE = "nombre"; 
/** Serie.codigo: String*/
	public static final String SERIE_CODIGO = "codigo"; 
/** Serie.marca: Entity*/
	public static final String SERIE_MARCA = "marcaId"; 
/** TipoVehiculo.codigo: String*/
	public static final String TIPOVEHICULO_CODIGO = "codigo"; 
/** TipoVehiculo.marca: Entity*/
	public static final String TIPOVEHICULO_MARCA = "marcaId"; 
/** TipoVehiculo.serie: Entity*/
	public static final String TIPOVEHICULO_SERIE = "serieId"; 
/** TipoVehiculo.clase: Enum*/
	public static final String TIPOVEHICULO_CLASE = "clase"; 
/** TipoVehiculo.tipoCombustible: Enum*/
	public static final String TIPOVEHICULO_TIPOCOMBUSTIBLE = "tipoCombustible"; 
/** Repuesto.codigo: String*/
	public static final String REPUESTO_CODIGO = "codigo"; 
/** Repuesto.nombre: String*/
	public static final String REPUESTO_NOMBRE = "nombre"; 
/** Repuesto.sistema: Entity*/
	public static final String REPUESTO_SISTEMA = "sistemaId"; 
/** Repuesto.subsistema: Entity*/
	public static final String REPUESTO_SUBSISTEMA = "subsistemaId"; 
/** Repuesto.tipo: Entity*/
	public static final String REPUESTO_TIPO = "tipoId"; 
/** Repuesto.categoriaTaller: Entity*/
	public static final String REPUESTO_CATEGORIATALLER = "categoriaTallerId"; 
/** Repuesto.unidad: Enum*/
	public static final String REPUESTO_UNIDAD = "unidad"; 
/** Repuesto.precioUnidad: Double*/
	public static final String REPUESTO_PRECIOUNIDAD = "precioUnidad"; 
/** Repuesto.porcentajeIva: Double*/
	public static final String REPUESTO_PORCENTAJEIVA = "porcentajeIva"; 
/** Repuesto.periodoGarantia: Integer*/
	public static final String REPUESTO_PERIODOGARANTIA = "periodoGarantia"; 
/** Repuesto.notas: String*/
	public static final String REPUESTO_NOTAS = "notas"; 
/** Repuesto.aprobado: Boolean*/
	public static final String REPUESTO_APROBADO = "aprobado"; 
/** RepuestosPorTipoVehiculo.tipoVehiculo.id: Long*/
	public static final String REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_ID = "tipoVehiculo.id"; 
/** RepuestosPorTipoVehiculo.tipoVehiculo.codigo: String*/
	public static final String REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_CODIGO = "tipoVehiculo.codigo"; 
/** RepuestosPorTipoVehiculo.tipoVehiculo.marca: Entity*/
	public static final String REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_MARCA = "tipoVehiculo.marcaId"; 
/** RepuestosPorTipoVehiculo.tipoVehiculo.serie: Entity*/
	public static final String REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_SERIE = "tipoVehiculo.serieId"; 
/** RepuestosPorTipoVehiculo.tipoVehiculo.clase: Enum*/
	public static final String REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_CLASE = "tipoVehiculo.clase"; 
/** RepuestosPorTipoVehiculo.tipoVehiculo.tipoCombustible: Enum*/
	public static final String REPUESTOSPORTIPOVEHICULO_TIPOVEHICULO_TIPOCOMBUSTIBLE = "tipoVehiculo.tipoCombustible"; 
/** RepuestosPorTipoVehiculo.repuesto.id: Long*/
	public static final String REPUESTOSPORTIPOVEHICULO_REPUESTO_ID = "repuesto.id"; 
/** RepuestosPorTipoVehiculo.repuesto.codigo: String*/
	public static final String REPUESTOSPORTIPOVEHICULO_REPUESTO_CODIGO = "repuesto.codigo"; 
/** RepuestosPorTipoVehiculo.repuesto.nombre: String*/
	public static final String REPUESTOSPORTIPOVEHICULO_REPUESTO_NOMBRE = "repuesto.nombre"; 
/** RepuestosPorTipoVehiculo.repuesto.sistema: Entity*/
	public static final String REPUESTOSPORTIPOVEHICULO_REPUESTO_SISTEMA = "repuesto.sistemaId"; 
/** RepuestosPorTipoVehiculo.repuesto.subsistema: Entity*/
	public static final String REPUESTOSPORTIPOVEHICULO_REPUESTO_SUBSISTEMA = "repuesto.subsistemaId"; 
/** RepuestosPorTipoVehiculo.repuesto.tipo: Entity*/
	public static final String REPUESTOSPORTIPOVEHICULO_REPUESTO_TIPO = "repuesto.tipoId"; 
/** RepuestosPorTipoVehiculo.repuesto.aprobado: Boolean*/
	public static final String REPUESTOSPORTIPOVEHICULO_REPUESTO_APROBADO = "repuesto.aprobado"; 
/** RepuestosPorTipoVehiculo.repuesto.categoriaTaller: Entity*/
	public static final String REPUESTOSPORTIPOVEHICULO_REPUESTO_CATEGORIATALLER = "repuesto.categoriaTallerId"; 
/** Servicio.codigo: String*/
	public static final String SERVICIO_CODIGO = "codigo"; 
/** Servicio.nombre: String*/
	public static final String SERVICIO_NOMBRE = "nombre"; 
/** Servicio.sistema: Entity*/
	public static final String SERVICIO_SISTEMA = "sistemaId"; 
/** Servicio.subsistema: Entity*/
	public static final String SERVICIO_SUBSISTEMA = "subsistemaId"; 
/** Servicio.categoriaTaller: Entity*/
	public static final String SERVICIO_CATEGORIATALLER = "categoriaTallerId"; 
/** Servicio.precio: Double*/
	public static final String SERVICIO_PRECIO = "precio"; 
/** Servicio.porcentajeIva: Double*/
	public static final String SERVICIO_PORCENTAJEIVA = "porcentajeIva"; 
/** Servicio.notas: String*/
	public static final String SERVICIO_NOTAS = "notas"; 
/** Servicio.aprobado: Boolean*/
	public static final String SERVICIO_APROBADO = "aprobado"; 
/** ServiciosPorTipoVehiculo.tipoVehiculo.id: Long*/
	public static final String SERVICIOSPORTIPOVEHICULO_TIPOVEHICULO_ID = "tipoVehiculo.id"; 
/** ServiciosPorTipoVehiculo.tipoVehiculo.codigo: String*/
	public static final String SERVICIOSPORTIPOVEHICULO_TIPOVEHICULO_CODIGO = "tipoVehiculo.codigo"; 
/** ServiciosPorTipoVehiculo.tipoVehiculo.marca: Entity*/
	public static final String SERVICIOSPORTIPOVEHICULO_TIPOVEHICULO_MARCA = "tipoVehiculo.marcaId"; 
/** ServiciosPorTipoVehiculo.tipoVehiculo.serie: Entity*/
	public static final String SERVICIOSPORTIPOVEHICULO_TIPOVEHICULO_SERIE = "tipoVehiculo.serieId"; 
/** ServiciosPorTipoVehiculo.tipoVehiculo.clase: Enum*/
	public static final String SERVICIOSPORTIPOVEHICULO_TIPOVEHICULO_CLASE = "tipoVehiculo.clase"; 
/** ServiciosPorTipoVehiculo.tipoVehiculo.tipoCombustible: Enum*/
	public static final String SERVICIOSPORTIPOVEHICULO_TIPOVEHICULO_TIPOCOMBUSTIBLE = "tipoVehiculo.tipoCombustible"; 
/** ServiciosPorTipoVehiculo.servicio.id: Long*/
	public static final String SERVICIOSPORTIPOVEHICULO_SERVICIO_ID = "servicio.id"; 
/** ServiciosPorTipoVehiculo.servicio.codigo: String*/
	public static final String SERVICIOSPORTIPOVEHICULO_SERVICIO_CODIGO = "servicio.codigo"; 
/** ServiciosPorTipoVehiculo.servicio.nombre: String*/
	public static final String SERVICIOSPORTIPOVEHICULO_SERVICIO_NOMBRE = "servicio.nombre"; 
/** ServiciosPorTipoVehiculo.servicio.sistema: Entity*/
	public static final String SERVICIOSPORTIPOVEHICULO_SERVICIO_SISTEMA = "servicio.sistemaId"; 
/** ServiciosPorTipoVehiculo.servicio.subsistema: Entity*/
	public static final String SERVICIOSPORTIPOVEHICULO_SERVICIO_SUBSISTEMA = "servicio.subsistemaId"; 
/** ServiciosPorTipoVehiculo.servicio.aprobado: Boolean*/
	public static final String SERVICIOSPORTIPOVEHICULO_SERVICIO_APROBADO = "servicio.aprobado"; 
/** ServiciosPorTipoVehiculo.servicio.categoriaTaller: Entity*/
	public static final String SERVICIOSPORTIPOVEHICULO_SERVICIO_CATEGORIATALLER = "servicio.categoriaTallerId"; 
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
