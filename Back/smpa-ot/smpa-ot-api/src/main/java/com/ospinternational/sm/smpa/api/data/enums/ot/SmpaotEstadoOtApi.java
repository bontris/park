package com.ospinternational.sm.smpa.api.data.enums.ot;

/** 
* Estado Orden de Trabajp
*/
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
public enum SmpaotEstadoOtApi {

	/**OT en creación*/
	CREACION("smpa_ot_service.enum.estadoot.creacion"
		),
	/**OT Asignada a taller*/
	ASIGNADA("smpa_ot_service.enum.estadoot.asignada"
		),
	/**Diagnóstico*/
	DIAGNOSTICO("smpa_ot_service.enum.estadoot.diagnostico"
		),
	/**Pendiente Aprobar Diagnostico*/
	PENDIENTE_APROBAR("smpa_ot_service.enum.estadoot.pendiente_aprobar"
		),
	/**Pendiente aprobar organismo*/
	PENDIENTE_APROBAR_ENTIDAD("smpa_ot_service.enum.estadoot.pendiente_aprobar_entidad"
		),
	/**Aprobado la reparación*/
	APROBADO("smpa_ot_service.enum.estadoot.aprobado"
		),
	/**En proceso de repración*/
	EN_PROCESO("smpa_ot_service.enum.estadoot.en_proceso"
		),
	/**Listo para entrega*/
	LISTO_PARA_ENTREGA("smpa_ot_service.enum.estadoot.listo_para_entrega"
		),
	/**OT Cerrada*/
	CERRADA("smpa_ot_service.enum.estadoot.cerrada"
		),
	/**OT Facturada.  es el ecrrado final*/
	FACTURADA("smpa_ot_service.enum.estadoot.facturada"
		),
	/**OT Cancelada*/
	CANCELADA("smpa_ot_service.enum.estadoot.cancelada"
		),

	;

	/** tag para internacionalizacion */
	private String tag;

	/** constructor de la enumeracion */
	SmpaotEstadoOtApi(String tag
		){
		this.tag=tag;
	}

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	/**
	 * Get Value
	 * @return {@link SmpaotEstadoOtApi#tag}
	 */
	public String getTag() {
		return tag;
	}


}
