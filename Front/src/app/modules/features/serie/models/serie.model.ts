/**
 * Modelo Entidad serie
 */
import { Marca } from '../../marca/models/marca.model';


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

export interface Serie {

	/** Id del registro */
	id: number;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/** Nombre */
	nombre: string;

	/** Codigo Unico */
	codigo: string;

	/** Marca */
	marca: Marca;

}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:models: ***


export interface DownloadPdfSerie extends Partial<Serie> { }

export interface ShowDtoSerie extends Partial<Serie> { }

//*** SM-APPBUILDER:USER-CONTENT:END ***
