package com.ospinternational.sm.smpa.service.domain.ot;

import org.hibernate.annotations.Where;
import javax.persistence.Table;
import javax.persistence.SequenceGenerator;
import javax.persistence.Index;
import javax.persistence.Id;
import javax.persistence.GenerationType;
import javax.persistence.GeneratedValue;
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
* Repuestos OT
*/
@Entity
@Table( name = "smpaot_repuestosot"
		, indexes = {
			@Index(columnList = "n_otid",name="smpaot_repuestosot_otid")
})
@SequenceGenerator(name = "seq_id", sequenceName = "smpaot_repuestosot_seq", allocationSize = 1)
@Where(clause="b_deleted='false'")
public class SmpaotRepuestosOt implements Serializable {

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	private static final long serialVersionUID = 1L;
	
	/** Id unico del registro */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_id")
	@Column(name = "n_id", nullable = false)
	private Long id;

	/** Id Orden de Trabajo */
	@Column (name="n_otid", nullable = true)
	private Long otId;

	/** Fecha */
	@Column (name="d_fecha", nullable = true)
	@Convert(converter = LocalDateTimePersistenceConverter.class)
	private LocalDateTime fecha;

	/** Usuario */
	@Column (name="s_usuario", nullable = true)
	private String usuario;

	/** Codigo */
	@Column (name="s_codigorepuesto", nullable = true)
	private String codigoRepuesto;

	/** Nombre servicio */
	@Column (name="s_nombrerepuesto", nullable = true)
	private String nombreRepuesto;

	/** Unidades */
	@Column (name="n_unidades", nullable = true)
	private Integer unidades;

	/** Valor sin IVA */
	@Column (name="n_valorsiniva", nullable = true)
	private Double valorSinIva;

	/** Valor IVA */
	@Column (name="n_valoriva", nullable = true)
	private Double valorIva;

	/** Fecha fin garantia */
	@Column (name="d_fechafingarantia", nullable = true)
	@Convert(converter = LocalDatePersistenceConverter.class)
	private LocalDate fechaFinGarantia;

	/** Descripción */
	@Column (name="s_notas", nullable = true, columnDefinition = "TEXT")
	private String notas;

	/** Es adicional */
	@Column (name="b_adicional", nullable = true)
	private Boolean adicional;

	/** Aprobado */
	@Column (name="b_aprobado", nullable = true)
	private Boolean aprobado;

	/** Evidencia */
	@Column (name="s_evidencia", nullable = true)
	private String evidencia;

	/** Borrado logico. Si es verdadero el registro fue borrado */
	@Column(name = "b_deleted")
	private Boolean deleted;

	public SmpaotRepuestosOt() {
		super();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:constructor: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		deleted = false;
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("RepuestosOt [id=").append(id)
		.append(", otId=").append(otId)
		.append(", codigoRepuesto=").append(codigoRepuesto)
		.append(", unidades=").append(unidades)
		.append(", valorSinIva=").append(valorSinIva)
		.append(", valorIva=").append(valorIva)
		.append(", adicional=").append(adicional)
		.append(", aprobado=").append(aprobado)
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
		SmpaotRepuestosOt other = (SmpaotRepuestosOt) obj;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		return true;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotRepuestosOt#id}
	 */
	public Long getId() {
		return id;
	}

	/**
	 * Set Value
	 * @param id {@link SmpaotRepuestosOt#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotRepuestosOt#otId}
	 */
	public Long getOtId() {
		return otId;
	}

	/**
	 * Set Value
	 * @param otId {@link SmpaotRepuestosOt#otId}
	 */
	public void setOtId(Long otId) {
		this.otId = otId;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotRepuestosOt#fecha}
	 */
	public LocalDateTime getFecha() {
		return fecha;
	}

	/**
	 * Set Value
	 * @param fecha {@link SmpaotRepuestosOt#fecha}
	 */
	public void setFecha(LocalDateTime fecha) {
		this.fecha = fecha;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotRepuestosOt#usuario}
	 */
	public String getUsuario() {
		return usuario;
	}

	/**
	 * Set Value
	 * @param usuario {@link SmpaotRepuestosOt#usuario}
	 */
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotRepuestosOt#codigoRepuesto}
	 */
	public String getCodigoRepuesto() {
		return codigoRepuesto;
	}

	/**
	 * Set Value
	 * @param codigoRepuesto {@link SmpaotRepuestosOt#codigoRepuesto}
	 */
	public void setCodigoRepuesto(String codigoRepuesto) {
		this.codigoRepuesto = codigoRepuesto;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotRepuestosOt#nombreRepuesto}
	 */
	public String getNombreRepuesto() {
		return nombreRepuesto;
	}

	/**
	 * Set Value
	 * @param nombreRepuesto {@link SmpaotRepuestosOt#nombreRepuesto}
	 */
	public void setNombreRepuesto(String nombreRepuesto) {
		this.nombreRepuesto = nombreRepuesto;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotRepuestosOt#unidades}
	 */
	public Integer getUnidades() {
		return unidades;
	}

	/**
	 * Set Value
	 * @param unidades {@link SmpaotRepuestosOt#unidades}
	 */
	public void setUnidades(Integer unidades) {
		this.unidades = unidades;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotRepuestosOt#valorSinIva}
	 */
	public Double getValorSinIva() {
		return valorSinIva;
	}

	/**
	 * Set Value
	 * @param valorSinIva {@link SmpaotRepuestosOt#valorSinIva}
	 */
	public void setValorSinIva(Double valorSinIva) {
		this.valorSinIva = valorSinIva;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotRepuestosOt#valorIva}
	 */
	public Double getValorIva() {
		return valorIva;
	}

	/**
	 * Set Value
	 * @param valorIva {@link SmpaotRepuestosOt#valorIva}
	 */
	public void setValorIva(Double valorIva) {
		this.valorIva = valorIva;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotRepuestosOt#fechaFinGarantia}
	 */
	public LocalDate getFechaFinGarantia() {
		return fechaFinGarantia;
	}

	/**
	 * Set Value
	 * @param fechaFinGarantia {@link SmpaotRepuestosOt#fechaFinGarantia}
	 */
	public void setFechaFinGarantia(LocalDate fechaFinGarantia) {
		this.fechaFinGarantia = fechaFinGarantia;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotRepuestosOt#notas}
	 */
	public String getNotas() {
		return notas;
	}

	/**
	 * Set Value
	 * @param notas {@link SmpaotRepuestosOt#notas}
	 */
	public void setNotas(String notas) {
		this.notas = notas;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotRepuestosOt#adicional}
	 */
	public Boolean getAdicional() {
		return adicional;
	}

	/**
	 * Set Value
	 * @param adicional {@link SmpaotRepuestosOt#adicional}
	 */
	public void setAdicional(Boolean adicional) {
		this.adicional = adicional;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotRepuestosOt#aprobado}
	 */
	public Boolean getAprobado() {
		return aprobado;
	}

	/**
	 * Set Value
	 * @param aprobado {@link SmpaotRepuestosOt#aprobado}
	 */
	public void setAprobado(Boolean aprobado) {
		this.aprobado = aprobado;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotRepuestosOt#evidencia}
	 */
	public String getEvidencia() {
		return evidencia;
	}

	/**
	 * Set Value
	 * @param evidencia {@link SmpaotRepuestosOt#evidencia}
	 */
	public void setEvidencia(String evidencia) {
		this.evidencia = evidencia;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotRepuestosOt#deleted}
	 */
	public Boolean getDeleted() {
		return deleted;
	}

	/**
	 * Set Value
	 * @param deleted {@link SmpaotRepuestosOt#deleted}
	 */
	public void setDeleted(Boolean deleted) {
		this.deleted = deleted;
	}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:end: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
