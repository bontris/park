package com.ospinternational.sm.smpa.api.data.enums.ot;

/** 
* Estado Presupuesto
*/
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
public enum SmpaotEstadoPresupuestoApi {

	/**Borrador*/
	BORRADOR("smpa_ot_service.enum.estadopresupuesto.borrador"
		),
	/**Activo*/
	ACTIVO("smpa_ot_service.enum.estadopresupuesto.activo"
		),
	/**Cerrado*/
	CERRADO("smpa_ot_service.enum.estadopresupuesto.cerrado"
		),
	/**Advertencia*/
	ADVERTENCIA("smpa_ot_service.enum.estadopresupuesto.advertencia"
		),

	;

	/** tag para internacionalizacion */
	private String tag;

	/** constructor de la enumeracion */
	SmpaotEstadoPresupuestoApi(String tag
		){
		this.tag=tag;
	}

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	/**
	 * Get Value
	 * @return {@link SmpaotEstadoPresupuestoApi#tag}
	 */
	public String getTag() {
		return tag;
	}


}
