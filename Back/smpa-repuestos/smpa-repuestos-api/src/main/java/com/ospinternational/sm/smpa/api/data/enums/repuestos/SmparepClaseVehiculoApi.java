package com.ospinternational.sm.smpa.api.data.enums.repuestos;

/** 
* Clase de Vehiculo
*/
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
public enum SmparepClaseVehiculoApi {

	/**AUTOMOVIL*/
	AUTOMOVIL("smpa_repuestos_service.enum.clasevehiculo.automovil"
		),
	/**CAMIONETA*/
	CAMIONETA("smpa_repuestos_service.enum.clasevehiculo.camioneta"
		),
	/**CAMPERO*/
	CAMPERO("smpa_repuestos_service.enum.clasevehiculo.campero"
		),
	/**MOTOCICLETA*/
	MOTOCICLETA("smpa_repuestos_service.enum.clasevehiculo.motocicleta"
		),
	/**BUS*/
	BUS("smpa_repuestos_service.enum.clasevehiculo.bus"
		),
	/**MICROBUS*/
	MICROBUS("smpa_repuestos_service.enum.clasevehiculo.microbus"
		),
	/**CAMION*/
	CAMION("smpa_repuestos_service.enum.clasevehiculo.camion"
		),
	/**VOLQUETA*/
	VOLQUETA("smpa_repuestos_service.enum.clasevehiculo.volqueta"
		),
	/**TRACTOCAMION*/
	TRACTOCAMION("smpa_repuestos_service.enum.clasevehiculo.tractocamion"
		),
	/**MAQ. CONSTRUCCION O MINERA*/
	MAQ_CONSTRUCCION_MINERA("smpa_repuestos_service.enum.clasevehiculo.maq_construccion_minera"
		),
	/**REMOLQUE*/
	REMOLQUE("smpa_repuestos_service.enum.clasevehiculo.remolque"
		),
	/**SEMIREMOLQUE*/
	SEMIREMOLQUE("smpa_repuestos_service.enum.clasevehiculo.semiremolque"
		),
	/**MOTOTRICICLO*/
	MOTOTRICICLO("smpa_repuestos_service.enum.clasevehiculo.mototriciclo"
		),
	/**CUATRIMOTO*/
	CUATRIMOTO("smpa_repuestos_service.enum.clasevehiculo.cuatrimoto"
		),
	/**CICLOMOTOR*/
	CICLOMOTOR("smpa_repuestos_service.enum.clasevehiculo.ciclomotor"
		),
	/**TRICIMOTO*/
	TRICIMOTO("smpa_repuestos_service.enum.clasevehiculo.tricimoto"
		),
	/**CUADRICICLO*/
	CUADRICICLO("smpa_repuestos_service.enum.clasevehiculo.cuadriciclo"
		),
	/**MOTOCARRO*/
	MOTOCARRO("smpa_repuestos_service.enum.clasevehiculo.motocarro"
		),
	/**SIN CLASE*/
	SIN_CLASE("smpa_repuestos_service.enum.clasevehiculo.sin_clase"
		),

	;

	/** tag para internacionalizacion */
	private String tag;

	/** constructor de la enumeracion */
	SmparepClaseVehiculoApi(String tag
		){
		this.tag=tag;
	}

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	/**
	 * Get Value
	 * @return {@link SmparepClaseVehiculoApi#tag}
	 */
	public String getTag() {
		return tag;
	}


}
