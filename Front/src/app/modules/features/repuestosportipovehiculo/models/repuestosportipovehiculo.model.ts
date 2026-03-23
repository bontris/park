/**
 * Modelo Entidad repuestosPorTipoVehiculo
 */
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

import { Repuesto } from '../../repuesto/models/repuesto.model';
import { TipoVehiculo } from 'app/modules/features/tipovehiculo/models/tipovehiculo.model';


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

export interface RepuestosPorTipoVehiculo {

	/** Id del registro */
	id: number;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/** Tipo Vehiculo */
	tipoVehiculo: TipoVehiculo;

	/** Repuesto */
	repuesto: Repuesto;

}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:models: ***


export interface DownloadPdfRepuestosPorTipoVehiculo extends Partial<RepuestosPorTipoVehiculo> { }

export interface ShowDtoRepuestosPorTipoVehiculo extends Partial<RepuestosPorTipoVehiculo> { }

//*** SM-APPBUILDER:USER-CONTENT:END ***
