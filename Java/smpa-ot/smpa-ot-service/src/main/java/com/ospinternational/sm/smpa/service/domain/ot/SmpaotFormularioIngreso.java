package com.ospinternational.sm.smpa.service.domain.ot;

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import com.ospinternational.sm.util.date.DateTimeUtils;
import com.ospinternational.sm.util.date.DateUtils;
import java.time.LocalDateTime;
import com.ospinternational.sm.service.converter.common.LocalDateTimePersistenceConverter;
import javax.persistence.Convert;
import javax.persistence.Index;

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/** 
* Formulario Ingreso
*/
@Entity
@Table( name = "smpaot_formularioingreso"
		, indexes = {
			@Index(columnList = "d_fecha",name="smpaot_formularioingreso_fecha")
			,@Index(columnList = "s_placa",name="smpaot_formularioingreso_placa")
})
@SequenceGenerator(name = "seq_id", sequenceName = "smpaot_formularioingreso_seq", allocationSize = 1)
public class SmpaotFormularioIngreso implements Serializable {

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	private static final long serialVersionUID = 1L;
	
	/** Id unico del registro */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_id")
	@Column(name = "n_id", nullable = false)
	private Long id;

	/** Id Orden de trabajo */
	@Column (name="n_otid", nullable = true)
	private Long otId;

	/** Fecha */
	@Column (name="d_fecha", nullable = true)
	@Convert(converter = LocalDateTimePersistenceConverter.class)
	private LocalDateTime fecha;

	/** Usuario */
	@Column (name="s_usuario", nullable = true)
	private String usuario;

	/** Placa */
	@Column (name="s_placa", nullable = true)
	private String placa;

	/** Marca */
	@Column (name="s_marca", nullable = true)
	private String marca;

	/** Serie */
	@Column (name="s_serie", nullable = true)
	private String serie;

	/** Clase Vehiculo */
	@Column (name="s_clasevehiculo", nullable = true)
	private String claseVehiculo;

	/** Tipo Combustible */
	@Column (name="s_tipocombustible", nullable = true)
	private String tipoCombustible;

	/** Responsable del vehiculo. El que lo lleva al taller */
	@Column (name="s_responsable", nullable = true)
	private String responsable;

	/** Celular Responsable */
	@Column (name="s_celularresponsable", nullable = true)
	private String celularResponsable;

	/** Email Responsable */
	@Column (name="s_emailresponsable", nullable = true)
	private String emailResponsable;

	/** Kilometraje */
	@Column (name="n_kilometraje", nullable = true)
	private Integer kilometraje;

	/** Foto Placa */
	@Column (name="s_fotoplaca", nullable = true)
	private String fotoPlaca;

	/** Foto Kilometraje */
	@Column (name="s_fotokilometraje", nullable = true)
	private String fotoKilometraje;

	/** Descripción */
	@Column (name="s_notas", nullable = true, columnDefinition = "TEXT")
	private String notas;

	/** URL Firma */
	@Column (name="s_firma", nullable = true)
	private String firma;

	/** Tiene Herramientas */
	@Column (name="b_tieneherramientas", nullable = true)
	private Boolean tieneHerramientas;

	public SmpaotFormularioIngreso() {
		super();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:constructor: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("FormularioIngreso [id=").append(id)
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:toString: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		.append("]");
		return builder.toString();
	}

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
		SmpaotFormularioIngreso other = (SmpaotFormularioIngreso) obj;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		return true;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotFormularioIngreso#id}
	 */
	public Long getId() {
		return id;
	}

	/**
	 * Set Value
	 * @param id {@link SmpaotFormularioIngreso#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotFormularioIngreso#otId}
	 */
	public Long getOtId() {
		return otId;
	}

	/**
	 * Set Value
	 * @param otId {@link SmpaotFormularioIngreso#otId}
	 */
	public void setOtId(Long otId) {
		this.otId = otId;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotFormularioIngreso#fecha}
	 */
	public LocalDateTime getFecha() {
		return fecha;
	}

	/**
	 * Set Value
	 * @param fecha {@link SmpaotFormularioIngreso#fecha}
	 */
	public void setFecha(LocalDateTime fecha) {
		this.fecha = fecha;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotFormularioIngreso#usuario}
	 */
	public String getUsuario() {
		return usuario;
	}

	/**
	 * Set Value
	 * @param usuario {@link SmpaotFormularioIngreso#usuario}
	 */
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotFormularioIngreso#placa}
	 */
	public String getPlaca() {
		return placa;
	}

	/**
	 * Set Value
	 * @param placa {@link SmpaotFormularioIngreso#placa}
	 */
	public void setPlaca(String placa) {
		this.placa = placa;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotFormularioIngreso#marca}
	 */
	public String getMarca() {
		return marca;
	}

	/**
	 * Set Value
	 * @param marca {@link SmpaotFormularioIngreso#marca}
	 */
	public void setMarca(String marca) {
		this.marca = marca;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotFormularioIngreso#serie}
	 */
	public String getSerie() {
		return serie;
	}

	/**
	 * Set Value
	 * @param serie {@link SmpaotFormularioIngreso#serie}
	 */
	public void setSerie(String serie) {
		this.serie = serie;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotFormularioIngreso#claseVehiculo}
	 */
	public String getClaseVehiculo() {
		return claseVehiculo;
	}

	/**
	 * Set Value
	 * @param claseVehiculo {@link SmpaotFormularioIngreso#claseVehiculo}
	 */
	public void setClaseVehiculo(String claseVehiculo) {
		this.claseVehiculo = claseVehiculo;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotFormularioIngreso#tipoCombustible}
	 */
	public String getTipoCombustible() {
		return tipoCombustible;
	}

	/**
	 * Set Value
	 * @param tipoCombustible {@link SmpaotFormularioIngreso#tipoCombustible}
	 */
	public void setTipoCombustible(String tipoCombustible) {
		this.tipoCombustible = tipoCombustible;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotFormularioIngreso#responsable}
	 */
	public String getResponsable() {
		return responsable;
	}

	/**
	 * Set Value
	 * @param responsable {@link SmpaotFormularioIngreso#responsable}
	 */
	public void setResponsable(String responsable) {
		this.responsable = responsable;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotFormularioIngreso#celularResponsable}
	 */
	public String getCelularResponsable() {
		return celularResponsable;
	}

	/**
	 * Set Value
	 * @param celularResponsable {@link SmpaotFormularioIngreso#celularResponsable}
	 */
	public void setCelularResponsable(String celularResponsable) {
		this.celularResponsable = celularResponsable;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotFormularioIngreso#emailResponsable}
	 */
	public String getEmailResponsable() {
		return emailResponsable;
	}

	/**
	 * Set Value
	 * @param emailResponsable {@link SmpaotFormularioIngreso#emailResponsable}
	 */
	public void setEmailResponsable(String emailResponsable) {
		this.emailResponsable = emailResponsable;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotFormularioIngreso#kilometraje}
	 */
	public Integer getKilometraje() {
		return kilometraje;
	}

	/**
	 * Set Value
	 * @param kilometraje {@link SmpaotFormularioIngreso#kilometraje}
	 */
	public void setKilometraje(Integer kilometraje) {
		this.kilometraje = kilometraje;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotFormularioIngreso#fotoPlaca}
	 */
	public String getFotoPlaca() {
		return fotoPlaca;
	}

	/**
	 * Set Value
	 * @param fotoPlaca {@link SmpaotFormularioIngreso#fotoPlaca}
	 */
	public void setFotoPlaca(String fotoPlaca) {
		this.fotoPlaca = fotoPlaca;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotFormularioIngreso#fotoKilometraje}
	 */
	public String getFotoKilometraje() {
		return fotoKilometraje;
	}

	/**
	 * Set Value
	 * @param fotoKilometraje {@link SmpaotFormularioIngreso#fotoKilometraje}
	 */
	public void setFotoKilometraje(String fotoKilometraje) {
		this.fotoKilometraje = fotoKilometraje;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotFormularioIngreso#notas}
	 */
	public String getNotas() {
		return notas;
	}

	/**
	 * Set Value
	 * @param notas {@link SmpaotFormularioIngreso#notas}
	 */
	public void setNotas(String notas) {
		this.notas = notas;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotFormularioIngreso#firma}
	 */
	public String getFirma() {
		return firma;
	}

	/**
	 * Set Value
	 * @param firma {@link SmpaotFormularioIngreso#firma}
	 */
	public void setFirma(String firma) {
		this.firma = firma;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotFormularioIngreso#tieneHerramientas}
	 */
	public Boolean getTieneHerramientas() {
		return tieneHerramientas;
	}

	/**
	 * Set Value
	 * @param tieneHerramientas {@link SmpaotFormularioIngreso#tieneHerramientas}
	 */
	public void setTieneHerramientas(Boolean tieneHerramientas) {
		this.tieneHerramientas = tieneHerramientas;
	}

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:end: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
