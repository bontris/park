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
import org.hibernate.annotations.Where;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.FetchType;
import com.ospinternational.sm.smpa.service.domain.enums.repuestos.SmparepClaseVehiculo;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import com.ospinternational.sm.smpa.service.domain.enums.repuestos.SmparepTipoCombustible;
import javax.persistence.Index;

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/** 
* Tipo Vehiculo
*/
@Entity
@Table( name = "smparep_tipovehiculo"
		, indexes = {
			@Index(columnList = "s_codigo",name="smparep_tipovehiculo_codigo")
			,@Index(columnList = "n_marca_id",name="smparep_tipovehiculo_marca")
			,@Index(columnList = "n_serie_id",name="smparep_tipovehiculo_serie")
})
@SequenceGenerator(name = "seq_id", sequenceName = "smparep_tipovehiculo_seq", allocationSize = 1)
@Where(clause="b_deleted='false'")
public class SmparepTipoVehiculo implements Serializable {

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	private static final long serialVersionUID = 1L;
	
	/** Id unico del registro */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_id")
	@Column(name = "n_id", nullable = false)
	private Long id;

	/** Codigo Unico */
	@Column (name="s_codigo", nullable = true)
	private String codigo;

	/** Marca */
	@Column (name="n_marca_id", nullable = true)
	private Long marcaId;

	@ManyToOne (fetch=FetchType.EAGER)
	@JoinColumn (name="n_marca_id", referencedColumnName="n_id", insertable=false, updatable=false)
	private SmparepMarca marca;

	/** Serie */
	@Column (name="n_serie_id", nullable = true)
	private Long serieId;

	@ManyToOne (fetch=FetchType.EAGER)
	@JoinColumn (name="n_serie_id", referencedColumnName="n_id", insertable=false, updatable=false)
	private SmparepSerie serie;

	/** Modelo */
	@Column (name="n_modelo", nullable = true)
	private Integer modelo;

	/** Clase Vehiculo */
	@Column (name="e_clase", nullable = true)
	@Enumerated(EnumType.STRING)
	private SmparepClaseVehiculo clase;

	/** Combustible */
	@Column (name="e_tipocombustible", nullable = true)
	@Enumerated(EnumType.STRING)
	private SmparepTipoCombustible tipoCombustible;

	/** Cilindraje */
	@Column (name="n_cilindraje", nullable = true)
	private Integer cilindraje;

	/** Borrado logico. Si es verdadero el registro fue borrado */
	@Column(name = "b_deleted")
	private Boolean deleted;

	public SmparepTipoVehiculo() {
		super();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:constructor: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		deleted = false;
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("TipoVehiculo [id=").append(id)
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
		SmparepTipoVehiculo other = (SmparepTipoVehiculo) obj;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		return true;
	}

	/**
	 * Get Value
	 * @return {@link SmparepTipoVehiculo#id}
	 */
	public Long getId() {
		return id;
	}

	/**
	 * Set Value
	 * @param id {@link SmparepTipoVehiculo#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * Get Value
	 * @return {@link SmparepTipoVehiculo#codigo}
	 */
	public String getCodigo() {
		return codigo;
	}

	/**
	 * Set Value
	 * @param codigo {@link SmparepTipoVehiculo#codigo}
	 */
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	/**
	 * Get Value
	 * @return {@link SmparepTipoVehiculo#marcaId}
	 */
	public Long getMarcaId() {
		return marcaId;
	}

	/**
	 * Set Value
	 * @param marcaId {@link SmparepTipoVehiculo#marcaId}
	 */
	public void setMarcaId(Long marcaId) {
		this.marcaId = marcaId;
	}
	/**
	 * Get Value
	 * @return {@link SmparepTipoVehiculo#marca}
	 */
	public SmparepMarca getMarca() {
		return marca;
	}

	/**
	 * Set Value
	 * @param marca {@link SmparepTipoVehiculo#marca}
	 */
	public void setMarca(SmparepMarca marca) {
		this.marca = marca;
	}

	/**
	 * Get Value
	 * @return {@link SmparepTipoVehiculo#serieId}
	 */
	public Long getSerieId() {
		return serieId;
	}

	/**
	 * Set Value
	 * @param serieId {@link SmparepTipoVehiculo#serieId}
	 */
	public void setSerieId(Long serieId) {
		this.serieId = serieId;
	}
	/**
	 * Get Value
	 * @return {@link SmparepTipoVehiculo#serie}
	 */
	public SmparepSerie getSerie() {
		return serie;
	}

	/**
	 * Set Value
	 * @param serie {@link SmparepTipoVehiculo#serie}
	 */
	public void setSerie(SmparepSerie serie) {
		this.serie = serie;
	}

	/**
	 * Get Value
	 * @return {@link SmparepTipoVehiculo#modelo}
	 */
	public Integer getModelo() {
		return modelo;
	}

	/**
	 * Set Value
	 * @param modelo {@link SmparepTipoVehiculo#modelo}
	 */
	public void setModelo(Integer modelo) {
		this.modelo = modelo;
	}

	/**
	 * Get Value
	 * @return {@link SmparepTipoVehiculo#clase}
	 */
	public SmparepClaseVehiculo getClase() {
		return clase;
	}

	/**
	 * Set Value
	 * @param clase {@link SmparepTipoVehiculo#clase}
	 */
	public void setClase(SmparepClaseVehiculo clase) {
		this.clase = clase;
	}

	/**
	 * Get Value
	 * @return {@link SmparepTipoVehiculo#tipoCombustible}
	 */
	public SmparepTipoCombustible getTipoCombustible() {
		return tipoCombustible;
	}

	/**
	 * Set Value
	 * @param tipoCombustible {@link SmparepTipoVehiculo#tipoCombustible}
	 */
	public void setTipoCombustible(SmparepTipoCombustible tipoCombustible) {
		this.tipoCombustible = tipoCombustible;
	}

	/**
	 * Get Value
	 * @return {@link SmparepTipoVehiculo#cilindraje}
	 */
	public Integer getCilindraje() {
		return cilindraje;
	}

	/**
	 * Set Value
	 * @param cilindraje {@link SmparepTipoVehiculo#cilindraje}
	 */
	public void setCilindraje(Integer cilindraje) {
		this.cilindraje = cilindraje;
	}

	/**
	 * Get Value
	 * @return {@link SmparepTipoVehiculo#deleted}
	 */
	public Boolean getDeleted() {
		return deleted;
	}

	/**
	 * Set Value
	 * @param deleted {@link SmparepTipoVehiculo#deleted}
	 */
	public void setDeleted(Boolean deleted) {
		this.deleted = deleted;
	}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:end: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
