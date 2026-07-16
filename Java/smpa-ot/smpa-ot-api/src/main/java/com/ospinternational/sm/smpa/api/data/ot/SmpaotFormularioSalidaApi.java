package com.ospinternational.sm.smpa.api.data.ot;

import java.time.LocalDateTime;
import java.io.Serializable;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * POJO con mapea de la entidad FormularioSalida
 * @author OSP International
 *
 */
public class SmpaotFormularioSalidaApi implements Serializable {

	private static final long serialVersionUID = 1L;
	
	/** Id en DB del registro */
	private Long id;

	/** Indica si el registro puede ser eliminado. No es parte de la entidad. Es calculado por el service */
	private Boolean canDelete;	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/** Id Orden de trabajo */
	private Long otId;

	/** Fecha */
	private LocalDateTime fecha;

	/** Usuario */
	private String usuario;

	/** Formulario Ingreso */
	private SmpaotFormularioIngresoApi formularioIngreso;

	/** Descripción */
	private String notas;

	/** Firma */
	private String firma;

	/** Recibe a Satisfacción */
	private Boolean recibeASatisfaccion;


	/**
	 * Get Value
	 * @return {@link SmpaotFormularioSalidaApi#otId}
	 */
	public Long getOtId() {
		return otId;
	}

	/**
	 * Set Value
	 * @param otId {@link SmpaotFormularioSalidaApi#otId}
	 */
	public void setOtId(Long otId) {
		this.otId = otId;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotFormularioSalidaApi#fecha}
	 */
	public LocalDateTime getFecha() {
		return fecha;
	}

	/**
	 * Set Value
	 * @param fecha {@link SmpaotFormularioSalidaApi#fecha}
	 */
	public void setFecha(LocalDateTime fecha) {
		this.fecha = fecha;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotFormularioSalidaApi#usuario}
	 */
	public String getUsuario() {
		return usuario;
	}

	/**
	 * Set Value
	 * @param usuario {@link SmpaotFormularioSalidaApi#usuario}
	 */
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotFormularioSalidaApi#formularioIngreso}
	 */
	public SmpaotFormularioIngresoApi getFormularioIngreso() {
		return formularioIngreso;
	}

	/**
	 * Set Value
	 * @param formularioIngreso {@link SmpaotFormularioSalidaApi#formularioIngreso}
	 */
	public void setFormularioIngreso(SmpaotFormularioIngresoApi formularioIngreso) {
		this.formularioIngreso = formularioIngreso;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotFormularioSalidaApi#notas}
	 */
	public String getNotas() {
		return notas;
	}

	/**
	 * Set Value
	 * @param notas {@link SmpaotFormularioSalidaApi#notas}
	 */
	public void setNotas(String notas) {
		this.notas = notas;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotFormularioSalidaApi#firma}
	 */
	public String getFirma() {
		return firma;
	}

	/**
	 * Set Value
	 * @param firma {@link SmpaotFormularioSalidaApi#firma}
	 */
	public void setFirma(String firma) {
		this.firma = firma;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotFormularioSalidaApi#recibeASatisfaccion}
	 */
	public Boolean getRecibeASatisfaccion() {
		return recibeASatisfaccion;
	}

	/**
	 * Set Value
	 * @param recibeASatisfaccion {@link SmpaotFormularioSalidaApi#recibeASatisfaccion}
	 */
	public void setRecibeASatisfaccion(Boolean recibeASatisfaccion) {
		this.recibeASatisfaccion = recibeASatisfaccion;
	}

	/*
	 * ********************************************************************************************
	 * Codigo comun
	 * ********************************************************************************************
	 */


	/**
	 * @return {@link SmpaotFormularioSalidaApi#id}
	 */
	public Long getId() {
		return id;
	}



	/**
	 * @param id {@link SmpaotFormularioSalidaApi#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * @return {@link SmpaotFormularioSalidaApi#canDelete}
	 */
	public Boolean getCanDelete() {
		return canDelete;
	}



	/**
	 * @param canDelete {@link SmpaotFormularioSalidaApi#canDelete}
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
		SmpaotFormularioSalidaApi other = (SmpaotFormularioSalidaApi) obj;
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
		builder.append("FormularioSalidaApi [id=").append(id)
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:toString: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		.append("]");
		return builder.toString();
	}

}
