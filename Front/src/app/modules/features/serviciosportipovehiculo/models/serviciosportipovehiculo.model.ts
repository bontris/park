/**
 * Modelo Entidad serviciosPorTipoVehiculo
 */
import {TipoVehiculo } from '../../tipovehiculo/models/tipovehiculo.model';

import {Servicio } from '../../servicio/models/servicio.model';

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

export interface ServiciosPorTipoVehiculo {

	/** Id del registro */
	id: number;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/** Tipo Vehiculo */
	tipoVehiculo: TipoVehiculo;

	/** Servicio - Mano de Obra */
	servicio: Servicio;

}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:models: ***


export interface DownloadPdfServiciosPorTipoVehiculo extends Partial<ServiciosPorTipoVehiculo> { }

export interface ShowDtoServiciosPorTipoVehiculo extends Partial<ServiciosPorTipoVehiculo> { }

//*** SM-APPBUILDER:USER-CONTENT:END ***
