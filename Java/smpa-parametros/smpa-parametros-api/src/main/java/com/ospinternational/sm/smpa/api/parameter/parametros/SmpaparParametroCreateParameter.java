package com.ospinternational.sm.smpa.api.parameter.parametros;

import com.ospinternational.sm.api.parameter.SmBaseParameter;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Parametro de entrada para funcion SmpaparParametroCreateParameter 
 * @author OSP International
 *
 */
public class SmpaparParametroCreateParameter extends SmBaseParameter {


	/** Codigo Unico */
	private String codigo;

	/** Valor del parametro */
	private String valor;

	/** Descripción */
	private String descripcion;


	/**
	 * Get Value
	 * @return {@link SmpaparParametroCreateParameter#codigo}
	 */
	public String getCodigo() {
		return codigo;
	}

	/**
	 * Set Value
	 * @param codigo {@link SmpaparParametroCreateParameter#codigo}
	 */
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	/**
	 * Get Value
	 * @return {@link SmpaparParametroCreateParameter#valor}
	 */
	public String getValor() {
		return valor;
	}

	/**
	 * Set Value
	 * @param valor {@link SmpaparParametroCreateParameter#valor}
	 */
	public void setValor(String valor) {
		this.valor = valor;
	}
	/**
	 * Get Value
	 * @return {@link SmpaparParametroCreateParameter#descripcion}
	 */
	public String getDescripcion() {
		return descripcion;
	}

	/**
	 * Set Value
	 * @param descripcion {@link SmpaparParametroCreateParameter#descripcion}
	 */
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
