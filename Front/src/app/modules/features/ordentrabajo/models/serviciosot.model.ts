/**
 * Modelo Entidad serviciosOt
 */
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

export interface ServiciosOt {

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
	codigoServicio: string;

	/** Nombre servicio */
	nombreServicio: string;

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

	/** evidencia */
	evidencia: string;

	/** Unidades */
	unidades: number;

}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:models: ***

export interface ServiciosOtCode{
    codigo: string;
}

export interface DownloadPdfServiciosOt extends Partial<ServiciosOt> { }

export interface ShowDtoServiciosOt extends Partial<ServiciosOt> { }

//*** SM-APPBUILDER:USER-CONTENT:END ***
