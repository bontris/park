package com.ospinternational.sm.smpa.service.domain.entidades;

import org.hibernate.annotations.Where;
import javax.persistence.Table;
import javax.persistence.SequenceGenerator;
import javax.persistence.ManyToOne;
import javax.persistence.JoinColumn;
import javax.persistence.Index;
import javax.persistence.Id;
import javax.persistence.GenerationType;
import javax.persistence.GeneratedValue;
import javax.persistence.FetchType;
import javax.persistence.Entity;
import javax.persistence.Convert;
import javax.persistence.Column;
import java.time.LocalDateTime;
import java.time.LocalDate;
import java.io.Serializable;
import com.ospinternational.sm.util.date.DateUtils;
import com.ospinternational.sm.util.date.DateTimeUtils;
import com.ospinternational.sm.service.converter.common.LocalDateTimePersistenceConverter;
import com.ospinternational.sm.service.converter.common.LocalDatePersistenceConverter;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/** 
* Vehiculos
*/
@Entity
@Table( name = "smpaent_vehiculo"
		, indexes = {
			@Index(columnList = "s_placa",name="smpaent_vehiculo_placa")
			,@Index(columnList = "n_entidad_id",name="smpaent_vehiculo_entidad")
			,@Index(columnList = "s_alias",name="smpaent_vehiculo_alias")
			,@Index(columnList = "s_marca",name="smpaent_vehiculo_marca")
			,@Index(columnList = "s_serie",name="smpaent_vehiculo_serie")
			,@Index(columnList = "s_clasevehiculo",name="smpaent_vehiculo_clasevehiculo")
})
@SequenceGenerator(name = "seq_id", sequenceName = "smpaent_vehiculo_seq", allocationSize = 1)
@Where(clause="b_deleted='false'")
public class SmpaentVehiculo implements Serializable {

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	private static final long serialVersionUID = 1L;
	
	/** Id unico del registro */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_id")
	@Column(name = "n_id", nullable = false)
	private Long id;

	/** Placa */
	@Column (name="s_placa", nullable = true)
	private String placa;

	/** Entidad */
	@Column (name="n_entidad_id", nullable = true)
	private Long entidadId;

	@ManyToOne (fetch=FetchType.EAGER)
	@JoinColumn (name="n_entidad_id", referencedColumnName="n_id", insertable=false, updatable=false)
	private SmpaentEntidad entidad;

	/** Alias o Identificador Alterno */
	@Column (name="s_alias", nullable = true)
	private String alias;

	/** Marca */
	@Column (name="s_marca", nullable = true)
	private String marca;

	/** Serie */
	@Column (name="s_serie", nullable = true)
	private String serie;

	/** Modelo */
	@Column (name="n_modelo", nullable = true)
	private Integer modelo;

	/** Clase Vehiculo */
	@Column (name="s_clasevehiculo", nullable = true)
	private String claseVehiculo;

	/** Tipo Combustible */
	@Column (name="s_tipocombustible", nullable = true)
	private String tipoCombustible;

	/** Activo */
	@Column (name="b_activo", nullable = true)
	private Boolean activo;

	/** Creacion */
	@Column (name="d_creacion", nullable = true)
	@Convert(converter = LocalDateTimePersistenceConverter.class)
	private LocalDateTime creacion;

	/** Fecha Inicio Servicio */
	@Column (name="d_inicioservicio", nullable = true)
	@Convert(converter = LocalDatePersistenceConverter.class)
	private LocalDate inicioServicio;

	/** Fecha Fin Servicio */
	@Column (name="d_finservicio", nullable = true)
	@Convert(converter = LocalDatePersistenceConverter.class)
	private LocalDate finServicio;

	/** Observaciones */
	@Column (name="s_observaciones", nullable = true)
	private String observaciones;

	/** Borrado logico. Si es verdadero el registro fue borrado */
	@Column(name = "b_deleted")
	private Boolean deleted;

	public SmpaentVehiculo() {
		super();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:constructor: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		deleted = false;
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("Vehiculo [id=").append(id)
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
		SmpaentVehiculo other = (SmpaentVehiculo) obj;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		return true;
	}

	/**
	 * Get Value
	 * @return {@link SmpaentVehiculo#id}
	 */
	public Long getId() {
		return id;
	}

	/**
	 * Set Value
	 * @param id {@link SmpaentVehiculo#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * Get Value
	 * @return {@link SmpaentVehiculo#placa}
	 */
	public String getPlaca() {
		return placa;
	}

	/**
	 * Set Value
	 * @param placa {@link SmpaentVehiculo#placa}
	 */
	public void setPlaca(String placa) {
		this.placa = placa;
	}

	/**
	 * Get Value
	 * @return {@link SmpaentVehiculo#entidadId}
	 */
	public Long getEntidadId() {
		return entidadId;
	}

	/**
	 * Set Value
	 * @param entidadId {@link SmpaentVehiculo#entidadId}
	 */
	public void setEntidadId(Long entidadId) {
		this.entidadId = entidadId;
	}
	/**
	 * Get Value
	 * @return {@link SmpaentVehiculo#entidad}
	 */
	public SmpaentEntidad getEntidad() {
		return entidad;
	}

	/**
	 * Set Value
	 * @param entidad {@link SmpaentVehiculo#entidad}
	 */
	public void setEntidad(SmpaentEntidad entidad) {
		this.entidad = entidad;
	}

	/**
	 * Get Value
	 * @return {@link SmpaentVehiculo#alias}
	 */
	public String getAlias() {
		return alias;
	}

	/**
	 * Set Value
	 * @param alias {@link SmpaentVehiculo#alias}
	 */
	public void setAlias(String alias) {
		this.alias = alias;
	}

	/**
	 * Get Value
	 * @return {@link SmpaentVehiculo#marca}
	 */
	public String getMarca() {
		return marca;
	}

	/**
	 * Set Value
	 * @param marca {@link SmpaentVehiculo#marca}
	 */
	public void setMarca(String marca) {
		this.marca = marca;
	}

	/**
	 * Get Value
	 * @return {@link SmpaentVehiculo#serie}
	 */
	public String getSerie() {
		return serie;
	}

	/**
	 * Set Value
	 * @param serie {@link SmpaentVehiculo#serie}
	 */
	public void setSerie(String serie) {
		this.serie = serie;
	}

	/**
	 * Get Value
	 * @return {@link SmpaentVehiculo#modelo}
	 */
	public Integer getModelo() {
		return modelo;
	}

	/**
	 * Set Value
	 * @param modelo {@link SmpaentVehiculo#modelo}
	 */
	public void setModelo(Integer modelo) {
		this.modelo = modelo;
	}

	/**
	 * Get Value
	 * @return {@link SmpaentVehiculo#claseVehiculo}
	 */
	public String getClaseVehiculo() {
		return claseVehiculo;
	}

	/**
	 * Set Value
	 * @param claseVehiculo {@link SmpaentVehiculo#claseVehiculo}
	 */
	public void setClaseVehiculo(String claseVehiculo) {
		this.claseVehiculo = claseVehiculo;
	}

	/**
	 * Get Value
	 * @return {@link SmpaentVehiculo#tipoCombustible}
	 */
	public String getTipoCombustible() {
		return tipoCombustible;
	}

	/**
	 * Set Value
	 * @param tipoCombustible {@link SmpaentVehiculo#tipoCombustible}
	 */
	public void setTipoCombustible(String tipoCombustible) {
		this.tipoCombustible = tipoCombustible;
	}

	/**
	 * Get Value
	 * @return {@link SmpaentVehiculo#activo}
	 */
	public Boolean getActivo() {
		return activo;
	}

	/**
	 * Set Value
	 * @param activo {@link SmpaentVehiculo#activo}
	 */
	public void setActivo(Boolean activo) {
		this.activo = activo;
	}

	/**
	 * Get Value
	 * @return {@link SmpaentVehiculo#creacion}
	 */
	public LocalDateTime getCreacion() {
		return creacion;
	}

	/**
	 * Set Value
	 * @param creacion {@link SmpaentVehiculo#creacion}
	 */
	public void setCreacion(LocalDateTime creacion) {
		this.creacion = creacion;
	}

	/**
	 * Get Value
	 * @return {@link SmpaentVehiculo#inicioServicio}
	 */
	public LocalDate getInicioServicio() {
		return inicioServicio;
	}

	/**
	 * Set Value
	 * @param inicioServicio {@link SmpaentVehiculo#inicioServicio}
	 */
	public void setInicioServicio(LocalDate inicioServicio) {
		this.inicioServicio = inicioServicio;
	}

	/**
	 * Get Value
	 * @return {@link SmpaentVehiculo#finServicio}
	 */
	public LocalDate getFinServicio() {
		return finServicio;
	}

	/**
	 * Set Value
	 * @param finServicio {@link SmpaentVehiculo#finServicio}
	 */
	public void setFinServicio(LocalDate finServicio) {
		this.finServicio = finServicio;
	}

	/**
	 * Get Value
	 * @return {@link SmpaentVehiculo#observaciones}
	 */
	public String getObservaciones() {
		return observaciones;
	}

	/**
	 * Set Value
	 * @param observaciones {@link SmpaentVehiculo#observaciones}
	 */
	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}

	/**
	 * Get Value
	 * @return {@link SmpaentVehiculo#deleted}
	 */
	public Boolean getDeleted() {
		return deleted;
	}

	/**
	 * Set Value
	 * @param deleted {@link SmpaentVehiculo#deleted}
	 */
	public void setDeleted(Boolean deleted) {
		this.deleted = deleted;
	}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:end: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
