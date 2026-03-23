package com.ospinternational.sm.smpa.api.parameter.media;

import com.ospinternational.sm.api.parameter.SmBaseParameter;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Parametro de entrada para funcion CrearArchivoParameter 
 * @author OSP International
 *
 */
public class CrearArchivoParameter extends SmBaseParameter {


//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***
	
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

	public CrearArchivoParameter() {
		super();
	}
	
	
	public CrearArchivoParameter(String nombre, String codigo, String tipo, Boolean publico, String descripcion,
			String usuario) {
		super();
		this.nombre = nombre;
		this.codigo = codigo;
		this.tipo = tipo;
		this.publico = publico;
		this.descripcion = descripcion;
		this.usuario = usuario;
	}
	

	public CrearArchivoParameter(String nombre, Boolean publico, String usuario) {
		super();
		this.nombre = nombre;
		this.publico = publico;
		this.usuario = usuario;
	}


	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("CrearArchivoParameter [nombre=").append(nombre).append(", codigo=").append(codigo)
				.append(", tipo=").append(tipo).append(", publico=").append(publico).append(", descripcion=")
				.append(descripcion).append(", usuario=").append(usuario).append("]");
		return builder.toString();
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public Boolean getPublico() {
		return publico;
	}

	public void setPublico(Boolean publico) {
		this.publico = publico;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	
	

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
