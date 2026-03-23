package com.ospinternational.sm.smpa.api.data.enums.repuestos;

/** 
* Tipo Combustible
*/
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
public enum SmparepTipoCombustibleApi {

	/**Gasolina*/
	GASOLINA("smpa_repuestos_service.enum.tipocombustible.gasolina"
		),
	/**Diesel*/
	DIESEL("smpa_repuestos_service.enum.tipocombustible.diesel"
		),
	/**GNV Gas Natural*/
	GNV("smpa_repuestos_service.enum.tipocombustible.gnv"
		),
	/**Mixto GAS GASOL*/
	GAS_GASOL("smpa_repuestos_service.enum.tipocombustible.gas_gasol"
		),
	/**ELECTRICO*/
	ELECTRICO("smpa_repuestos_service.enum.tipocombustible.electrico"
		),
	/**GASO ELEC*/
	GASO_ELEC("smpa_repuestos_service.enum.tipocombustible.gaso_elec"
		),
	/**DIES ELEC*/
	DIES_ELEC("smpa_repuestos_service.enum.tipocombustible.dies_elec"
		),
	/**HIDROGENO*/
	HIDROGENO("smpa_repuestos_service.enum.tipocombustible.hidrogeno"
		),
	/**ETANOL*/
	ETANOL("smpa_repuestos_service.enum.tipocombustible.etanol"
		),
	/**BIODIESEL*/
	BIODIESEL("smpa_repuestos_service.enum.tipocombustible.biodiesel"
		),
	/**GLP*/
	GLP("smpa_repuestos_service.enum.tipocombustible.glp"
		),

	;

	/** tag para internacionalizacion */
	private String tag;

	/** constructor de la enumeracion */
	SmparepTipoCombustibleApi(String tag
		){
		this.tag=tag;
	}

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	/**
	 * Get Value
	 * @return {@link SmparepTipoCombustibleApi#tag}
	 */
	public String getTag() {
		return tag;
	}


}
