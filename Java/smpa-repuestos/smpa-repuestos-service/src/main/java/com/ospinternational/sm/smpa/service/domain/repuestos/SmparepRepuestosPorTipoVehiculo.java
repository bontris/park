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
* Repuestos por Tipo Vehiculo
*/
@Entity
@Table( name = "smparep_repuestosportipovehiculo"
		, indexes = {
			@Index(columnList = "n_tipovehiculo_id",name="smparep_repuestosportipovehiculo_tipovehiculo")
			,@Index(columnList = "n_repuesto_id",name="smparep_repuestosportipovehiculo_repuesto")
})
@SequenceGenerator(name = "seq_id", sequenceName = "smparep_repuestosportipovehiculo_seq", allocationSize = 1)
public class SmparepRepuestosPorTipoVehiculo implements Serializable {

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

	/** Repuesto */
	@Column (name="n_repuesto_id", nullable = true)
	private Long repuestoId;

	@ManyToOne (fetch=FetchType.EAGER)
	@JoinColumn (name="n_repuesto_id", referencedColumnName="n_id", insertable=false, updatable=false)
	private SmparepRepuesto repuesto;

	public SmparepRepuestosPorTipoVehiculo() {
		super();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:constructor: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("RepuestosPorTipoVehiculo [id=").append(id)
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
		SmparepRepuestosPorTipoVehiculo other = (SmparepRepuestosPorTipoVehiculo) obj;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		return true;
	}

	/**
	 * Get Value
	 * @return {@link SmparepRepuestosPorTipoVehiculo#id}
	 */
	public Long getId() {
		return id;
	}

	/**
	 * Set Value
	 * @param id {@link SmparepRepuestosPorTipoVehiculo#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * Get Value
	 * @return {@link SmparepRepuestosPorTipoVehiculo#tipoVehiculoId}
	 */
	public Long getTipoVehiculoId() {
		return tipoVehiculoId;
	}

	/**
	 * Set Value
	 * @param tipoVehiculoId {@link SmparepRepuestosPorTipoVehiculo#tipoVehiculoId}
	 */
	public void setTipoVehiculoId(Long tipoVehiculoId) {
		this.tipoVehiculoId = tipoVehiculoId;
	}
	/**
	 * Get Value
	 * @return {@link SmparepRepuestosPorTipoVehiculo#tipoVehiculo}
	 */
	public SmparepTipoVehiculo getTipoVehiculo() {
		return tipoVehiculo;
	}

	/**
	 * Set Value
	 * @param tipoVehiculo {@link SmparepRepuestosPorTipoVehiculo#tipoVehiculo}
	 */
	public void setTipoVehiculo(SmparepTipoVehiculo tipoVehiculo) {
		this.tipoVehiculo = tipoVehiculo;
	}

	/**
	 * Get Value
	 * @return {@link SmparepRepuestosPorTipoVehiculo#repuestoId}
	 */
	public Long getRepuestoId() {
		return repuestoId;
	}

	/**
	 * Set Value
	 * @param repuestoId {@link SmparepRepuestosPorTipoVehiculo#repuestoId}
	 */
	public void setRepuestoId(Long repuestoId) {
		this.repuestoId = repuestoId;
	}
	/**
	 * Get Value
	 * @return {@link SmparepRepuestosPorTipoVehiculo#repuesto}
	 */
	public SmparepRepuesto getRepuesto() {
		return repuesto;
	}

	/**
	 * Set Value
	 * @param repuesto {@link SmparepRepuestosPorTipoVehiculo#repuesto}
	 */
	public void setRepuesto(SmparepRepuesto repuesto) {
		this.repuesto = repuesto;
	}

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:end: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
