package com.ospinternational.sm.smpa.api.parameter.entidades;

import com.ospinternational.sm.api.parameter.SmBaseParameter;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Parametro de entrada para funcion SmpaentEntidadCreateParameter 
 * @author OSP International
 *
 */
public class SmpaentEntidadCreateParameter extends SmBaseParameter {


	/** Codigo Unico */
	private String codigo;

	/** Nombre */
	private String nombre;


	/**
	 * Get Value
	 * @return {@link SmpaentEntidadCreateParameter#codigo}
	 */
	public String getCodigo() {
		return codigo;
	}

	/**
	 * Set Value
	 * @param codigo {@link SmpaentEntidadCreateParameter#codigo}
	 */
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	/**
	 * Get Value
	 * @return {@link SmpaentEntidadCreateParameter#nombre}
	 */
	public String getNombre() {
		return nombre;
	}

	/**
	 * Set Value
	 * @param nombre {@link SmpaentEntidadCreateParameter#nombre}
	 */
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
