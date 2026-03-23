package com.ospinternational.sm.smpa.api.parameter.media;

import com.ospinternational.sm.api.parameter.SmBaseParameter;


import java.time.LocalDateTime;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Parametro de entrada para funcion SmpamedArchivoCreateParameter 
 * @author OSP International
 *
 */
public class SmpamedArchivoCreateParameter extends SmBaseParameter {


	/** Nombre archivo */
	private String nombre;

	/** Codigo Unico */
	private String codigo;

	/** Tipo del archivo (MIME Type) */
	private String tipo;

	/** Archivo es publico. Se puede descargar sin autenticacion */
	private Boolean publico;

	/** Descripcion */
	private String descripcion;

	/** Usuario que sube el archivo */
	private String usuario;


	/**
	 * Get Value
	 * @return {@link SmpamedArchivoCreateParameter#nombre}
	 */
	public String getNombre() {
		return nombre;
	}

	/**
	 * Set Value
	 * @param nombre {@link SmpamedArchivoCreateParameter#nombre}
	 */
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	/**
	 * Get Value
	 * @return {@link SmpamedArchivoCreateParameter#codigo}
	 */
	public String getCodigo() {
		return codigo;
	}

	/**
	 * Set Value
	 * @param codigo {@link SmpamedArchivoCreateParameter#codigo}
	 */
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	/**
	 * Get Value
	 * @return {@link SmpamedArchivoCreateParameter#tipo}
	 */
	public String getTipo() {
		return tipo;
	}

	/**
	 * Set Value
	 * @param tipo {@link SmpamedArchivoCreateParameter#tipo}
	 */
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	/**
	 * Get Value
	 * @return {@link SmpamedArchivoCreateParameter#publico}
	 */
	public Boolean getPublico() {
		return publico;
	}

	/**
	 * Set Value
	 * @param publico {@link SmpamedArchivoCreateParameter#publico}
	 */
	public void setPublico(Boolean publico) {
		this.publico = publico;
	}
	/**
	 * Get Value
	 * @return {@link SmpamedArchivoCreateParameter#descripcion}
	 */
	public String getDescripcion() {
		return descripcion;
	}

	/**
	 * Set Value
	 * @param descripcion {@link SmpamedArchivoCreateParameter#descripcion}
	 */
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	/**
	 * Get Value
	 * @return {@link SmpamedArchivoCreateParameter#usuario}
	 */
	public String getUsuario() {
		return usuario;
	}

	/**
	 * Set Value
	 * @param usuario {@link SmpamedArchivoCreateParameter#usuario}
	 */
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
