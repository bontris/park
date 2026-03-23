package com.ospinternational.sm.smpa.api.data.enums.ot;

/** 
* Prioridad Orden de Trabajo
*/
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
public enum SmpaotPrioridadOtApi {

	/**Normal*/
	NORMAL("smpa_ot_service.enum.prioridadot.normal"
		),
	/**Alta*/
	ALTA("smpa_ot_service.enum.prioridadot.alta"
		),
	/**Critica*/
	CRITICA("smpa_ot_service.enum.prioridadot.critica"
		),

	;

	/** tag para internacionalizacion */
	private String tag;

	/** constructor de la enumeracion */
	SmpaotPrioridadOtApi(String tag
		){
		this.tag=tag;
	}

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	/**
	 * Get Value
	 * @return {@link SmpaotPrioridadOtApi#tag}
	 */
	public String getTag() {
		return tag;
	}


}
