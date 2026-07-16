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
import java.io.Serializable;
import com.ospinternational.sm.util.date.DateTimeUtils;
import com.ospinternational.sm.service.converter.common.LocalDateTimePersistenceConverter;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/** 
* Servicios OT
*/
@Entity
@Table( name = "smpaot_serviciosot"
		, indexes = {
			@Index(columnList = "n_otid",name="smpaot_serviciosot_otid")
})
@SequenceGenerator(name = "seq_id", sequenceName = "smpaot_serviciosot_seq", allocationSize = 1)
@Where(clause="b_deleted='false'")
public class SmpaotServiciosOt implements Serializable {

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
	@Column (name="s_codigoservicio", nullable = true)
	private String codigoServicio;

	/** Nombre servicio */
	@Column (name="s_nombreservicio", nullable = true)
	private String nombreServicio;

	/** Valor sin IVA */
	@Column (name="n_valorsiniva", nullable = true)
	private Double valorSinIva;

	/** Valor IVA */
	@Column (name="n_valoriva", nullable = true)
	private Double valorIva;

	/** Descripción */
	@Column (name="s_notas", nullable = true, columnDefinition = "TEXT")
	private String notas;

	/** Es adicional */
	@Column (name="b_adicional", nullable = true)
	private Boolean adicional;

	/** Aprobado */
	@Column (name="b_aprobado", nullable = true)
	private Boolean aprobado;

	/** Unidades del servicio */
	@Column (name="n_unidades", nullable = true)
	private Integer unidades;

	/** Evidencia */
	@Column (name="s_evidencia", nullable = true)
	private String evidencia;

	/** Borrado logico. Si es verdadero el registro fue borrado */
	@Column(name = "b_deleted")
	private Boolean deleted;

	public SmpaotServiciosOt() {
		super();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:constructor: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		deleted = false;
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("ServiciosOt [id=").append(id)
		.append(", otId=").append(otId)
		.append(", codigoServicio=").append(codigoServicio)
		.append(", valorSinIva=").append(valorSinIva)
		.append(", valorIva=").append(valorIva)
		.append(", adicional=").append(adicional)
		.append(", aprobado=").append(aprobado)
		.append(", unidades=").append(unidades)
		.append(", evidencia=").append(evidencia)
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
		SmpaotServiciosOt other = (SmpaotServiciosOt) obj;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		return true;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotServiciosOt#id}
	 */
	public Long getId() {
		return id;
	}

	/**
	 * Set Value
	 * @param id {@link SmpaotServiciosOt#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotServiciosOt#otId}
	 */
	public Long getOtId() {
		return otId;
	}

	/**
	 * Set Value
	 * @param otId {@link SmpaotServiciosOt#otId}
	 */
	public void setOtId(Long otId) {
		this.otId = otId;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotServiciosOt#fecha}
	 */
	public LocalDateTime getFecha() {
		return fecha;
	}

	/**
	 * Set Value
	 * @param fecha {@link SmpaotServiciosOt#fecha}
	 */
	public void setFecha(LocalDateTime fecha) {
		this.fecha = fecha;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotServiciosOt#usuario}
	 */
	public String getUsuario() {
		return usuario;
	}

	/**
	 * Set Value
	 * @param usuario {@link SmpaotServiciosOt#usuario}
	 */
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotServiciosOt#codigoServicio}
	 */
	public String getCodigoServicio() {
		return codigoServicio;
	}

	/**
	 * Set Value
	 * @param codigoServicio {@link SmpaotServiciosOt#codigoServicio}
	 */
	public void setCodigoServicio(String codigoServicio) {
		this.codigoServicio = codigoServicio;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotServiciosOt#nombreServicio}
	 */
	public String getNombreServicio() {
		return nombreServicio;
	}

	/**
	 * Set Value
	 * @param nombreServicio {@link SmpaotServiciosOt#nombreServicio}
	 */
	public void setNombreServicio(String nombreServicio) {
		this.nombreServicio = nombreServicio;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotServiciosOt#valorSinIva}
	 */
	public Double getValorSinIva() {
		return valorSinIva;
	}

	/**
	 * Set Value
	 * @param valorSinIva {@link SmpaotServiciosOt#valorSinIva}
	 */
	public void setValorSinIva(Double valorSinIva) {
		this.valorSinIva = valorSinIva;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotServiciosOt#valorIva}
	 */
	public Double getValorIva() {
		return valorIva;
	}

	/**
	 * Set Value
	 * @param valorIva {@link SmpaotServiciosOt#valorIva}
	 */
	public void setValorIva(Double valorIva) {
		this.valorIva = valorIva;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotServiciosOt#notas}
	 */
	public String getNotas() {
		return notas;
	}

	/**
	 * Set Value
	 * @param notas {@link SmpaotServiciosOt#notas}
	 */
	public void setNotas(String notas) {
		this.notas = notas;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotServiciosOt#adicional}
	 */
	public Boolean getAdicional() {
		return adicional;
	}

	/**
	 * Set Value
	 * @param adicional {@link SmpaotServiciosOt#adicional}
	 */
	public void setAdicional(Boolean adicional) {
		this.adicional = adicional;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotServiciosOt#aprobado}
	 */
	public Boolean getAprobado() {
		return aprobado;
	}

	/**
	 * Set Value
	 * @param aprobado {@link SmpaotServiciosOt#aprobado}
	 */
	public void setAprobado(Boolean aprobado) {
		this.aprobado = aprobado;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotServiciosOt#unidades}
	 */
	public Integer getUnidades() {
		return unidades;
	}

	/**
	 * Set Value
	 * @param unidades {@link SmpaotServiciosOt#unidades}
	 */
	public void setUnidades(Integer unidades) {
		this.unidades = unidades;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotServiciosOt#evidencia}
	 */
	public String getEvidencia() {
		return evidencia;
	}

	/**
	 * Set Value
	 * @param evidencia {@link SmpaotServiciosOt#evidencia}
	 */
	public void setEvidencia(String evidencia) {
		this.evidencia = evidencia;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotServiciosOt#deleted}
	 */
	public Boolean getDeleted() {
		return deleted;
	}

	/**
	 * Set Value
	 * @param deleted {@link SmpaotServiciosOt#deleted}
	 */
	public void setDeleted(Boolean deleted) {
		this.deleted = deleted;
	}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:end: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
