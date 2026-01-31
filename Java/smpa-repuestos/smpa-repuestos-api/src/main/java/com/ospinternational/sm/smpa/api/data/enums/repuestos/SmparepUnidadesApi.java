package com.ospinternational.sm.smpa.api.data.enums.repuestos;

/** 
* Unidades Repuestos
*/
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
public enum SmparepUnidadesApi {

	/**UNIDAD*/
	UNIDAD("smpa_repuestos_service.enum.unidades.unidad"
		),
	/**METRO*/
	METRO("smpa_repuestos_service.enum.unidades.metro"
		),
	/**LITRO*/
	LITRO("smpa_repuestos_service.enum.unidades.litro"
		),
	/**GALON*/
	GALON("smpa_repuestos_service.enum.unidades.galon"
		),
	/**KILO*/
	KILO("smpa_repuestos_service.enum.unidades.kilo"
		),
	/**LIBRA*/
	LIBRA("smpa_repuestos_service.enum.unidades.libra"
		),
	/**GRAMO*/
	GRAMO("smpa_repuestos_service.enum.unidades.gramo"
		),

	;

	/** tag para internacionalizacion */
	private String tag;

	/** constructor de la enumeracion */
	SmparepUnidadesApi(String tag
		){
		this.tag=tag;
	}

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	/**
	 * Get Value
	 * @return {@link SmparepUnidadesApi#tag}
	 */
	public String getTag() {
		return tag;
	}


}
