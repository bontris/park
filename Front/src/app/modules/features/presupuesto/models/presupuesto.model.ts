/**
 * Modelo Entidad presupuesto
 */
import { Contratos } from "../../contratos/models/contratos.model";
import { Entidadot } from "../../entidadot/models/entidadot.model";
import { Tallerot } from "../../tallerot/models/tallerot.model";


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

export interface Presupuesto {

	/** Id del registro */
	id: number;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/** Categoria del presupuesto */
	categoria: CategoriaPresupuesto;

	/** Entidad u Organizacion */
	entidad: Entidadot;

	/** Taller */
	taller: Tallerot;

	/** Valor presupuesto */
	valorPresupuesto: number;

	/** Fecha Inicio */
	fechaInicio?: Date;

	/** Fecha Fin */
	fechaFin?: Date;

	/** Estado del presupuesto */
	estado?: EstadoPresupuesto;

	/** Notas u Observaciones */
	notas: string;

	/** Ultima Actualización */
	ultimaActualizacion: Date;

	/** Valor Cerrado */
	valorCerrado: number;

	/** Valor Reservado */
	valorReservado: number;

	/** Mensajes Sistema */
	mensajesSistema: string;

	find: String;

	contrato?:Contratos

}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:models: ***


export interface DownloadPdfPresupuesto extends Partial<Presupuesto> { }

export interface ShowDtoPresupuesto extends Partial<Presupuesto> { }

//*** SM-APPBUILDER:USER-CONTENT:END ***

/** ENUMERARION PARA CAMPO categoria: Categoria para Presupuesto */
export enum CategoriaPresupuesto {
	/** Entidad */
	ENTIDAD = "CATEGORIAPRESUPUESTO.ENTIDAD"
	/** Taller entidad */
	
	,TALLER_ENTIDAD = "CATEGORIAPRESUPUESTO.TALLER_ENTIDAD"
}

/** ENUMERARION PARA CAMPO estado: Estado Presupuesto */

export enum EstadoPresupuesto {
  /** Borrador */
  BORRADOR = "ESTADOPRESUPUESTO.BORRADOR"
  /** Activo */
  ,
  ACTIVO = "ESTADOPRESUPUESTO.ACTIVO"
  /** Cerrado */
  ,
  CERRADO = "ESTADOPRESUPUESTO.CERRADO"
  /** Advertencia */
  ,
  ADVERTENCIA = "ESTADOPRESUPUESTO.ADVERTENCIA",
}

export enum EstadoPresupuesto2 {
	/** Borrador */
	BORRADOR = "ESTADOPRESUPUESTO.BORRADOR"
	/** Activo */
	,
	ACTIVO = "ESTADOPRESUPUESTO.ACTIVO"
	/** Cerrado */
  }

