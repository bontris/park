package com.ospinternational.sm.smpa.api.parameter.repuestos;

import com.ospinternational.sm.api.parameter.SmBaseParameter;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Parametro de entrada para funcion SmparepCategoriaTallerCreateParameter 
 * @author OSP International
 *
 */
public class SmparepCategoriaTallerCreateParameter extends SmBaseParameter {


	/** Codigo Unico */
	private String codigo;

	/** Descripción */
	private String descripcion;


	/**
	 * Get Value
	 * @return {@link SmparepCategoriaTallerCreateParameter#codigo}
	 */
	public String getCodigo() {
		return codigo;
	}

	/**
	 * Set Value
	 * @param codigo {@link SmparepCategoriaTallerCreateParameter#codigo}
	 */
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	/**
	 * Get Value
	 * @return {@link SmparepCategoriaTallerCreateParameter#descripcion}
	 */
	public String getDescripcion() {
		return descripcion;
	}

	/**
	 * Set Value
	 * @param descripcion {@link SmparepCategoriaTallerCreateParameter#descripcion}
	 */
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
