/**
 * Modelo Entidad repuesto
 */
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################
import { TipoRepuesto } from '../../tiporepuesto/models/tiporepuesto.model';
import { Sistema } from '../../sistema/models/sistema.model';
import { Subsistema } from '../../subsistema/models/subsistema.model';
import { Categoriatallerrep } from '../../categoriatallerrep/models/categoriatallerrep.model';

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

export interface Repuesto {

	/** Id del registro */
	id: number;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/** Codigo Unico */
	codigo: string;

	/** Nombre */
	nombre: string;

	/** Tipo Respuesta */
	tipo: TipoRepuesto;

	/** Tipo Unidad */
	unidad: Unidades;

	/** Precio Unidad */
	precioUnidad: number;

	/** Sistema */
	sistema: Sistema;

	/** subsistema */
	subsistema: Subsistema;

	/** periodo garantia */
	periodoGarantia: number;

	/** notas */
	 notas:string

	/** aprobado */
	aprobado:boolean

	/*categoriaTaller*/
	categoriaTaller?:Categoriatallerrep


}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:models: ***


export interface DownloadPdfRepuesto extends Partial<Repuesto> { }

export interface ShowDtoRepuesto extends Partial<Repuesto> { }

/** ENUMERARION PARA CAMPO unidad: Unidades Repuestos */
export enum Unidades {
	/** UNIDAD */
	UNIDAD = "UNIDADES.UNIDAD"
	/** METRO */
	,METRO = "UNIDADES.METRO"
	/** LITRO */
	,LITRO = "UNIDADES.LITRO"
	/** GALON */
	,GALON = "UNIDADES.GALON"
	/** KILO */
	,KILO = "UNIDADES.KILO"
	/** LIBRA */
	,LIBRA = "UNIDADES.LIBRA"
	/** GRAMO */
	,GRAMO = "UNIDADES.GRAMO"
}
//*** SM-APPBUILDER:USER-CONTENT:END ***
