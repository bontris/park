package com.ospinternational.sm.smpa.service.domain.repuestos;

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
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.FetchType;
import javax.persistence.Index;

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/** 
* Servicios por Tipo Vehiculo
*/
@Entity
@Table( name = "smparep_serviciosportipovehiculo"
		, indexes = {
			@Index(columnList = "n_tipovehiculo_id",name="smparep_serviciosportipovehiculo_tipovehiculo")
			,@Index(columnList = "n_servicio_id",name="smparep_serviciosportipovehiculo_servicio")
})
@SequenceGenerator(name = "seq_id", sequenceName = "smparep_serviciosportipovehiculo_seq", allocationSize = 1)
public class SmparepServiciosPorTipoVehiculo implements Serializable {

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	private static final long serialVersionUID = 1L;
	
	/** Id unico del registro */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_id")
	@Column(name = "n_id", nullable = false)
	private Long id;

	/** Tipo Vehiculo */
	@Column (name="n_tipovehiculo_id", nullable = true)
	private Long tipoVehiculoId;

	@ManyToOne (fetch=FetchType.EAGER)
	@JoinColumn (name="n_tipovehiculo_id", referencedColumnName="n_id", insertable=false, updatable=false)
	private SmparepTipoVehiculo tipoVehiculo;

	/** Servicio - Mano de Obra */
	@Column (name="n_servicio_id", nullable = true)
	private Long servicioId;

	@ManyToOne (fetch=FetchType.EAGER)
	@JoinColumn (name="n_servicio_id", referencedColumnName="n_id", insertable=false, updatable=false)
	private SmparepServicio servicio;

	public SmparepServiciosPorTipoVehiculo() {
		super();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:constructor: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("ServiciosPorTipoVehiculo [id=").append(id)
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
		SmparepServiciosPorTipoVehiculo other = (SmparepServiciosPorTipoVehiculo) obj;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		return true;
	}

	/**
	 * Get Value
	 * @return {@link SmparepServiciosPorTipoVehiculo#id}
	 */
	public Long getId() {
		return id;
	}

	/**
	 * Set Value
	 * @param id {@link SmparepServiciosPorTipoVehiculo#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * Get Value
	 * @return {@link SmparepServiciosPorTipoVehiculo#tipoVehiculoId}
	 */
	public Long getTipoVehiculoId() {
		return tipoVehiculoId;
	}

	/**
	 * Set Value
	 * @param tipoVehiculoId {@link SmparepServiciosPorTipoVehiculo#tipoVehiculoId}
	 */
	public void setTipoVehiculoId(Long tipoVehiculoId) {
		this.tipoVehiculoId = tipoVehiculoId;
	}
	/**
	 * Get Value
	 * @return {@link SmparepServiciosPorTipoVehiculo#tipoVehiculo}
	 */
	public SmparepTipoVehiculo getTipoVehiculo() {
		return tipoVehiculo;
	}

	/**
	 * Set Value
	 * @param tipoVehiculo {@link SmparepServiciosPorTipoVehiculo#tipoVehiculo}
	 */
	public void setTipoVehiculo(SmparepTipoVehiculo tipoVehiculo) {
		this.tipoVehiculo = tipoVehiculo;
	}

	/**
	 * Get Value
	 * @return {@link SmparepServiciosPorTipoVehiculo#servicioId}
	 */
	public Long getServicioId() {
		return servicioId;
	}

	/**
	 * Set Value
	 * @param servicioId {@link SmparepServiciosPorTipoVehiculo#servicioId}
	 */
	public void setServicioId(Long servicioId) {
		this.servicioId = servicioId;
	}
	/**
	 * Get Value
	 * @return {@link SmparepServiciosPorTipoVehiculo#servicio}
	 */
	public SmparepServicio getServicio() {
		return servicio;
	}

	/**
	 * Set Value
	 * @param servicio {@link SmparepServiciosPorTipoVehiculo#servicio}
	 */
	public void setServicio(SmparepServicio servicio) {
		this.servicio = servicio;
	}

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:end: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
