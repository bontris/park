package com.ospinternational.sm.smpa.api.data.media;

import java.io.Serializable;
import java.time.LocalDateTime;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * POJO con mapea de la entidad Archivo
 * @author OSP International
 *
 */
public class SmpamedArchivoApi implements Serializable {

	private static final long serialVersionUID = 1L;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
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

	/** Ruta relativa del archivo */
	private String ruta;

	/** Fecha y hora carga archivo */
	private LocalDateTime creacion;


	/**
	 * Get Value
	 * @return {@link SmpamedArchivoApi#nombre}
	 */
	public String getNombre() {
		return nombre;
	}

	/**
	 * Set Value
	 * @param nombre {@link SmpamedArchivoApi#nombre}
	 */
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	/**
	 * Get Value
	 * @return {@link SmpamedArchivoApi#codigo}
	 */
	public String getCodigo() {
		return codigo;
	}

	/**
	 * Set Value
	 * @param codigo {@link SmpamedArchivoApi#codigo}
	 */
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	/**
	 * Get Value
	 * @return {@link SmpamedArchivoApi#tipo}
	 */
	public String getTipo() {
		return tipo;
	}

	/**
	 * Set Value
	 * @param tipo {@link SmpamedArchivoApi#tipo}
	 */
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	/**
	 * Get Value
	 * @return {@link SmpamedArchivoApi#publico}
	 */
	public Boolean getPublico() {
		return publico;
	}

	/**
	 * Set Value
	 * @param publico {@link SmpamedArchivoApi#publico}
	 */
	public void setPublico(Boolean publico) {
		this.publico = publico;
	}
	/**
	 * Get Value
	 * @return {@link SmpamedArchivoApi#descripcion}
	 */
	public String getDescripcion() {
		return descripcion;
	}

	/**
	 * Set Value
	 * @param descripcion {@link SmpamedArchivoApi#descripcion}
	 */
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	/**
	 * Get Value
	 * @return {@link SmpamedArchivoApi#usuario}
	 */
	public String getUsuario() {
		return usuario;
	}

	/**
	 * Set Value
	 * @param usuario {@link SmpamedArchivoApi#usuario}
	 */
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	/**
	 * Get Value
	 * @return {@link SmpamedArchivoApi#ruta}
	 */
	public String getRuta() {
		return ruta;
	}

	/**
	 * Set Value
	 * @param ruta {@link SmpamedArchivoApi#ruta}
	 */
	public void setRuta(String ruta) {
		this.ruta = ruta;
	}
	/**
	 * Get Value
	 * @return {@link SmpamedArchivoApi#creacion}
	 */
	public LocalDateTime getCreacion() {
		return creacion;
	}

	/**
	 * Set Value
	 * @param creacion {@link SmpamedArchivoApi#creacion}
	 */
	public void setCreacion(LocalDateTime creacion) {
		this.creacion = creacion;
	}

	/*
	 * ********************************************************************************************
	 * Codigo comun
	 * ********************************************************************************************
	 */
	 
	 
	/** Id en DB del registro */
	private Long id;

	/** Indica si el registro puede ser eliminado. No es parte de la entidad. Es calculado por el service */
	private Boolean canDelete;


	/**
	 * @return {@link SmpamedArchivoApi#id}
	 */
	public Long getId() {
		return id;
	}



	/**
	 * @param id {@link SmpamedArchivoApi#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * @return {@link SmpamedArchivoApi#canDelete}
	 */
	public Boolean getCanDelete() {
		return canDelete;
	}



	/**
	 * @param canDelete {@link SmpamedArchivoApi#canDelete}
	 */
	public void setCanDelete(Boolean canDelete) {
		this.canDelete = canDelete;
	}

	/*
	 * ********************************************************************************************
	 * 
	 * ********************************************************************************************
	 */	
	
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((id == null) ? 0 : id.hashCode());
		return result;
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		SmpamedArchivoApi other = (SmpamedArchivoApi) obj;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		return true;
	}	

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("ArchivoApi [id=").append(id)
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:toString: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		.append("]");
		return builder.toString();
	}

}
