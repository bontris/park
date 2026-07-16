package com.ospinternational.sm.smpa.api.data.enums.ot;

/** 
* Categoria para Presupuesto
*/
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
public enum SmpaotCategoriaPresupuestoApi {

	/**Entidad*/
	ENTIDAD("smpa_ot_service.enum.categoriapresupuesto.entidad"
		),
	/**Taller*/
	TALLER("smpa_ot_service.enum.categoriapresupuesto.taller"
		),
	/**Presupuesto combinado Taller-Entidad*/
	TALLER_ENTIDAD("smpa_ot_service.enum.categoriapresupuesto.taller_entidad"
		),

	;

	/** tag para internacionalizacion */
	private String tag;

	/** constructor de la enumeracion */
	SmpaotCategoriaPresupuestoApi(String tag
		){
		this.tag=tag;
	}

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	/**
	 * Get Value
	 * @return {@link SmpaotCategoriaPresupuestoApi#tag}
	 */
	public String getTag() {
		return tag;
	}


}
