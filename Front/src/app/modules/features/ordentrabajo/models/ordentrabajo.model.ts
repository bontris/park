/**
 * Modelo Entidad ordenTrabajo
 */

import { Contratos } from "../../contratos/models/contratos.model";
import { Entidad } from "../../entidad/models/entidad.model";
import { Taller } from "../../taller/models/taller.model";
import { Tipomantenimiento } from "../../tipomantenimiento/models/tipomantenimiento.model";



//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

export interface OrdenTrabajo {

	/** Id del registro */
	id: number;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***
	entidad: Entidad;
//*** SM-APPBUILDER:USER-CONTENT:END ***
	/** Placa Vehiculo de la orden de trabajo */
	placa: string;

	/** Fecha Creación */
	creacion: Date;

	/** Codigo del usuario que crea la OT */
	usuarioCreacion: string;

	/** Estado de la OT */
	estado: EstadoOt;

	/** Descripción de la solicitud de la Orden de Trabajo */
	descripcion: string;

	/** Taller */
	taller: Taller;

	/** Formulario Ingreso */
	formularioIngresoId: number;

	/** Formulario Salida */
	// formularioSalida: FormularioSalida;

	/** Fecha Cierre */
	cierre: Date;

	/** Notas posteriores a la ceracion de la OT */
	notas: string;

	/** Total Cotizado */
	totalCotizado: number;

	/** Total Cerrado */
	totalCerrado: number;

	/** id formulario salida */
	formularioSalidaId: number;

	/** Factura */
	facturaRepuestos: string;

	facturaServicios: string;

	/** reicidencia */
	reincidente: number;

	/** contrato */
	contrato?:Contratos

	/** Tipo Mantenimiento */
	tipoMantenimiento?:Tipomantenimiento
	
	/** Fecha Creación */
	fechaAnsEstado?: Date;
	

}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:models: ***

export interface OrdenTrabajoExport {

	/** Id del registro */
	id: number;
	/** Nombre de la entidad */
	entidad: string;
	/** Placa Vehiculo de la orden de trabajo */
	placa: string;
	/** Fecha Creación */
	creacion: Date;
	/** Codigo del usuario que crea la OT */
	usuarioCreacion: string;
	/** Estado de la OT */
	estado: EstadoOt;
	/** Descripción de la solicitud de la Orden de Trabajo */
	descripcion: string;
	/** Nombre del Taller */
	taller: string;
	/** Formulario Ingreso */
	formularioIngresoId: number;
	/** Fecha Cierre */
	cierre: Date;
	/** Notas posteriores a la ceracion de la OT */
	notas: string;
	/** Total Cotizado */
	totalCotizado: number;
	/** Total Cerrado */
	totalCerrado: number;
	/** id formulario salida */
	formularioSalidaId: number;
	/** Factura repuestos */
	facturaRepuestos: string;
	/** Factura servicios */
	facturaServicios: string;

}

export interface DownloadPdfOrdenTrabajo extends Partial<OrdenTrabajo> { }

export interface ShowDtoOrdenTrabajo extends Partial<OrdenTrabajo> { }

export interface ActualizarOrdenTrabajo {
	otId: number;
	nuevoEstado	: string;
	notas: string;
	parametros?: {};
}

export interface FacturaOT{
	detalle: string;
}

//*** SM-APPBUILDER:USER-CONTENT:END ***


export interface FormularioIngreso {
	id: number;
	otId: number;
	fecha: Date;
	usuario: string;
	placa: string;
	marca: string;
	serie: string;
	claseVehiculo: string;
	tipoCombustible: string;
	responsable: string;
	celularResponsable: string;
	emailResponsable: string;
	kilometraje: number;
	fotoPlaca: string;
	fotoKilometraje: string;
	notas: string;
	firma: string;
	tieneHerramientas: boolean;
}

export interface FormularioSalida {
	id: number;
	otId: number;
	fecha: Date;
	usuario: string;
	notas: string;
	formularioIngreso: FormularioIngreso;
	firma:string;
	recibeASatisfaccion: boolean;

}

export interface EditarDescripcionOrdenTrabajo {
	otId: number;
	descripcion?: string;
	tipoMantenimientoId?:number;

}

/**trazabilidad ot */
export interface Trazabilidad {
	id: number;
	otId: number;
	fecha: Date;
	usuario: string;
	descripcion: string;
	notas: string;
}

export interface ShowDtoTrazabilidad extends Partial<Trazabilidad> { }

/** ENUMERARION PARA CAMPO estado: Estado Orden de Trabajp */
export enum EstadoOt {
	/** Creación */
	CREACION = "ESTADOOT.CREACION"
	/** Asignada */
	,ASIGNADA = "ESTADOOT.ASIGNADA"
	/** Diagnóstico */
	,DIAGNOSTICO = "ESTADOOT.DIAGNOSTICO"
	/** Pendiente Aprobar */
	,PENDIENTE_APROBAR = "ESTADOOT.PENDIENTE_APROBAR"
	/** Aprobado */
	,APROBADO = "ESTADOOT.APROBADO"
	/** En proceso */
	,EN_PROCESO = "ESTADOOT.EN_PROCESO"
	/** Listo para entrega */
	,LISTO_PARA_ENTREGA = "ESTADOOT.LISTO_PARA_ENTREGA"
	/** Facturada */
	,FACTURADA = "ESTADOOT.FACTURADA"
	/** Cerrada */
	,CERRADA = "ESTADOOT.CERRADA"
	/** Cancelada */
	,CANCELADA = "ESTADOOT.CANCELADA"
	/** Pendiente Aprobar entidad*/
	,PENDIENTE_APROBAR_ENTIDAD = "ESTADOOT.PENDIENTE_APROBAR_ENTIDAD"
}


export enum EstadoOtApi {
	/** Creación */
	CREACION = "CREACION"
	/** Asignada */
	,ASIGNADA = "ASIGNADA"
	/** Diagnóstico */
	,DIAGNOSTICO = "DIAGNOSTICO"
	/** Pendiente Aprobar */
	,PENDIENTE_APROBAR = "PENDIENTE_APROBAR"
	/** Aprobado */
	,APROBADO = "APROBADO"
	/** En proceso */
	,EN_PROCESO = "EN_PROCESO"
	/** Listo para entrega */
	,LISTO_PARA_ENTREGA = "LISTO_PARA_ENTREGA"
	/** Cerrada */
	,CERRADA = "CERRADA"
	/** Facturada */
	,FACTURADA = "FACTURADA"
    /** Cancelada */
	,CANCELADA = "CANCELADA"
	/** Pendiente Aprobar */
	,PENDIENTE_APROBAR_ENTIDAD = "PENDIENTE_APROBAR_ENTIDAD"
}
