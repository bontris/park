package com.ospinternational.sm.smpa.api.data.ot;

import java.time.LocalDateTime;
import java.io.Serializable;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * POJO con mapea de la entidad FormularioIngreso
 * @author OSP International
 *
 */
public class SmpaotFormularioIngresoApi implements Serializable {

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

	/** Placa */
	private String placa;

	/** Marca */
	private String marca;

	/** Serie */
	private String serie;

	/** Clase Vehiculo */
	private String claseVehiculo;

	/** Tipo Combustible */
	private String tipoCombustible;

	/** Responsable del vehiculo. El que lo lleva al taller */
	private String responsable;

	/** Celular Responsable */
	private String celularResponsable;

	/** Email Responsable */
	private String emailResponsable;

	/** Kilometraje */
	private Integer kilometraje;

	/** Foto Placa */
	private String fotoPlaca;

	/** Foto Kilometraje */
	private String fotoKilometraje;

	/** Descripción */
	private String notas;

	/** URL Firma */
	private String firma;

	/** Tiene Herramientas */
	private Boolean tieneHerramientas;


	/**
	 * Get Value
	 * @return {@link SmpaotFormularioIngresoApi#otId}
	 */
	public Long getOtId() {
		return otId;
	}

	/**
	 * Set Value
	 * @param otId {@link SmpaotFormularioIngresoApi#otId}
	 */
	public void setOtId(Long otId) {
		this.otId = otId;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotFormularioIngresoApi#fecha}
	 */
	public LocalDateTime getFecha() {
		return fecha;
	}

	/**
	 * Set Value
	 * @param fecha {@link SmpaotFormularioIngresoApi#fecha}
	 */
	public void setFecha(LocalDateTime fecha) {
		this.fecha = fecha;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotFormularioIngresoApi#usuario}
	 */
	public String getUsuario() {
		return usuario;
	}

	/**
	 * Set Value
	 * @param usuario {@link SmpaotFormularioIngresoApi#usuario}
	 */
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotFormularioIngresoApi#placa}
	 */
	public String getPlaca() {
		return placa;
	}

	/**
	 * Set Value
	 * @param placa {@link SmpaotFormularioIngresoApi#placa}
	 */
	public void setPlaca(String placa) {
		this.placa = placa;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotFormularioIngresoApi#marca}
	 */
	public String getMarca() {
		return marca;
	}

	/**
	 * Set Value
	 * @param marca {@link SmpaotFormularioIngresoApi#marca}
	 */
	public void setMarca(String marca) {
		this.marca = marca;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotFormularioIngresoApi#serie}
	 */
	public String getSerie() {
		return serie;
	}

	/**
	 * Set Value
	 * @param serie {@link SmpaotFormularioIngresoApi#serie}
	 */
	public void setSerie(String serie) {
		this.serie = serie;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotFormularioIngresoApi#claseVehiculo}
	 */
	public String getClaseVehiculo() {
		return claseVehiculo;
	}

	/**
	 * Set Value
	 * @param claseVehiculo {@link SmpaotFormularioIngresoApi#claseVehiculo}
	 */
	public void setClaseVehiculo(String claseVehiculo) {
		this.claseVehiculo = claseVehiculo;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotFormularioIngresoApi#tipoCombustible}
	 */
	public String getTipoCombustible() {
		return tipoCombustible;
	}

	/**
	 * Set Value
	 * @param tipoCombustible {@link SmpaotFormularioIngresoApi#tipoCombustible}
	 */
	public void setTipoCombustible(String tipoCombustible) {
		this.tipoCombustible = tipoCombustible;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotFormularioIngresoApi#responsable}
	 */
	public String getResponsable() {
		return responsable;
	}

	/**
	 * Set Value
	 * @param responsable {@link SmpaotFormularioIngresoApi#responsable}
	 */
	public void setResponsable(String responsable) {
		this.responsable = responsable;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotFormularioIngresoApi#celularResponsable}
	 */
	public String getCelularResponsable() {
		return celularResponsable;
	}

	/**
	 * Set Value
	 * @param celularResponsable {@link SmpaotFormularioIngresoApi#celularResponsable}
	 */
	public void setCelularResponsable(String celularResponsable) {
		this.celularResponsable = celularResponsable;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotFormularioIngresoApi#emailResponsable}
	 */
	public String getEmailResponsable() {
		return emailResponsable;
	}

	/**
	 * Set Value
	 * @param emailResponsable {@link SmpaotFormularioIngresoApi#emailResponsable}
	 */
	public void setEmailResponsable(String emailResponsable) {
		this.emailResponsable = emailResponsable;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotFormularioIngresoApi#kilometraje}
	 */
	public Integer getKilometraje() {
		return kilometraje;
	}

	/**
	 * Set Value
	 * @param kilometraje {@link SmpaotFormularioIngresoApi#kilometraje}
	 */
	public void setKilometraje(Integer kilometraje) {
		this.kilometraje = kilometraje;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotFormularioIngresoApi#fotoPlaca}
	 */
	public String getFotoPlaca() {
		return fotoPlaca;
	}

	/**
	 * Set Value
	 * @param fotoPlaca {@link SmpaotFormularioIngresoApi#fotoPlaca}
	 */
	public void setFotoPlaca(String fotoPlaca) {
		this.fotoPlaca = fotoPlaca;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotFormularioIngresoApi#fotoKilometraje}
	 */
	public String getFotoKilometraje() {
		return fotoKilometraje;
	}

	/**
	 * Set Value
	 * @param fotoKilometraje {@link SmpaotFormularioIngresoApi#fotoKilometraje}
	 */
	public void setFotoKilometraje(String fotoKilometraje) {
		this.fotoKilometraje = fotoKilometraje;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotFormularioIngresoApi#notas}
	 */
	public String getNotas() {
		return notas;
	}

	/**
	 * Set Value
	 * @param notas {@link SmpaotFormularioIngresoApi#notas}
	 */
	public void setNotas(String notas) {
		this.notas = notas;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotFormularioIngresoApi#firma}
	 */
	public String getFirma() {
		return firma;
	}

	/**
	 * Set Value
	 * @param firma {@link SmpaotFormularioIngresoApi#firma}
	 */
	public void setFirma(String firma) {
		this.firma = firma;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotFormularioIngresoApi#tieneHerramientas}
	 */
	public Boolean getTieneHerramientas() {
		return tieneHerramientas;
	}

	/**
	 * Set Value
	 * @param tieneHerramientas {@link SmpaotFormularioIngresoApi#tieneHerramientas}
	 */
	public void setTieneHerramientas(Boolean tieneHerramientas) {
		this.tieneHerramientas = tieneHerramientas;
	}

	/*
	 * ********************************************************************************************
	 * Codigo comun
	 * ********************************************************************************************
	 */


	/**
	 * @return {@link SmpaotFormularioIngresoApi#id}
	 */
	public Long getId() {
		return id;
	}



	/**
	 * @param id {@link SmpaotFormularioIngresoApi#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * @return {@link SmpaotFormularioIngresoApi#canDelete}
	 */
	public Boolean getCanDelete() {
		return canDelete;
	}



	/**
	 * @param canDelete {@link SmpaotFormularioIngresoApi#canDelete}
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
		SmpaotFormularioIngresoApi other = (SmpaotFormularioIngresoApi) obj;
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
		builder.append("FormularioIngresoApi [id=").append(id)
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:toString: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		.append("]");
		return builder.toString();
	}

}
