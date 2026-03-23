package com.ospinternational.sm.smpa.api.parameter.ot;

import com.ospinternational.sm.api.parameter.SmBaseParameter;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Parametro de entrada para funcion SmpaotEntidadCreateParameter 
 * @author OSP International
 *
 */
public class SmpaotEntidadCreateParameter extends SmBaseParameter {


	/** Codigo Unico */
	private String codigo;

	/** Nombre entidad u organización */
	private String nombre;


	/**
	 * Get Value
	 * @return {@link SmpaotEntidadCreateParameter#codigo}
	 */
	public String getCodigo() {
		return codigo;
	}

	/**
	 * Set Value
	 * @param codigo {@link SmpaotEntidadCreateParameter#codigo}
	 */
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotEntidadCreateParameter#nombre}
	 */
	public String getNombre() {
		return nombre;
	}

	/**
	 * Set Value
	 * @param nombre {@link SmpaotEntidadCreateParameter#nombre}
	 */
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
