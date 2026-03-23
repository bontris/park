/**
 * Modelo Entidad vehiculo
 */
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################
import { Entidad } from '../../entidad/models/entidad.model';
//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

export interface Vehiculo {

	/** Id del registro */
	id: number;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/** Placa */
	placa: string;

	/** Entidad */
	entidad: Entidad;

	/** Alias o Identificador Alterno */
	alias: string;

	/** Marca */
	marca: string;

	/** Serie */
	serie: string;

	/** Modelo */
	modelo: number;

	/** Clase Vehiculo */
	claseVehiculo: string;

	/** Tipo Combustible */
	tipoCombustible: string;

	/** Activo */
	activo: boolean;

	/** Creacion */
	creacion: Date;

	/** Fecha Inicio Servicio */
	inicioServicio: Date;

	/** Fecha Fin Servicio */
	finServicio: Date;

	/** Observaciones */
	observaciones: string;

}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:models: ***

export interface DownloadPdfVehiculo extends Partial<Vehiculo> { }

export interface ShowDtoVehiculo extends Partial<Vehiculo> { }

//*** SM-APPBUILDER:USER-CONTENT:END ***
