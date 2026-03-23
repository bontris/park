export interface Contratos {
    /** Id en DB del registro */
	id:number;

	/** Codigo Unico */
	codigo:string;

	/** Descripción del contrato */
	descripcion:string;

	/** Inicio contrato */
	fechaInicio:Date;

	/** Fecha fin del contrato */
	fechaFin:Date;

	/**activo */
	activo?:boolean;

	/**correosNotificacion */
	correosNotificacion:string
}
