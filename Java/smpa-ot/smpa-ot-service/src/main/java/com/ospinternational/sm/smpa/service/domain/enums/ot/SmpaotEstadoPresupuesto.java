package com.ospinternational.sm.smpa.service.domain.enums.ot;

/** 
* Estado Presupuesto
*/
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
public enum SmpaotEstadoPresupuesto {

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

	/** constructor de la clase */
	SmpaotEstadoPresupuesto(String tag
		){
		this.tag=tag;
	}

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	/**
	 * Get Value
	 * @return {@link SmpaotEstadoPresupuesto#tag}
	 */
	public String getTag() {
		return tag;
	}


}
