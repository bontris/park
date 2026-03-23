/**
 * Modelo Entidad repuestosOt
 */
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

export interface RepuestosOt {

	/** Id del registro */
	id: number;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/** Id Orden de Trabajo */
	otId: number;

	/** Fecha */
	fecha: Date;

	/** Usuario */
	usuario: string;

	/** Codigo */
	codigoRepuesto: string;

	/** Nombre servicio */
	nombreRepuesto: string;

	/** Unidades */
	unidades: number;

	/** Valor sin IVA */
	valorSinIva: number;

	/** Valor IVA */
	valorIva: number;

	/** Descripción */
	notas: string;

	/** Es adicional */
	adicional: boolean;

	/** Aprobado */
	aprobado: boolean;

	/** Fecha Fin Garantia */
	fechaFinGarantia: Date

	/** url de evidencia */
	evidencia: string

}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:models: ***


export interface DownloadPdfRepuestosOt extends Partial<RepuestosOt> { }

export interface ShowDtoRepuestosOt extends Partial<RepuestosOt> { }

//*** SM-APPBUILDER:USER-CONTENT:END ***
