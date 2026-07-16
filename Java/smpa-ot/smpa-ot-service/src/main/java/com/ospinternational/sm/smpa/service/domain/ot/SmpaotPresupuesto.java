package com.ospinternational.sm.smpa.service.domain.ot;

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
import javax.persistence.Enumerated;
import javax.persistence.EnumType;
import javax.persistence.Entity;
import javax.persistence.Convert;
import javax.persistence.Column;
import java.time.LocalDateTime;
import java.io.Serializable;
import com.ospinternational.sm.util.date.DateTimeUtils;
import com.ospinternational.sm.smpa.service.domain.enums.ot.SmpaotEstadoPresupuesto;
import com.ospinternational.sm.smpa.service.domain.enums.ot.SmpaotCategoriaPresupuesto;
import com.ospinternational.sm.service.converter.common.LocalDateTimePersistenceConverter;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/** 
* Presupuesto. Se crean presupuestos que son actualizados con las OT
*/
@Entity
@Table( name = "smpaot_presupuesto"
		, indexes = {
			@Index(columnList = "n_contrato_id",name="smpaot_presupuesto_contrato")
})
@SequenceGenerator(name = "seq_id", sequenceName = "smpaot_presupuesto_seq", allocationSize = 1)
@Where(clause="b_deleted='false'")
public class SmpaotPresupuesto implements Serializable {

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	private static final long serialVersionUID = 1L;
	
	/** Id unico del registro */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_id")
	@Column(name = "n_id", nullable = false)
	private Long id;

	/** Contrato */
	@Column (name="n_contrato_id", nullable = true)
	private Long contratoId;

	@ManyToOne (fetch=FetchType.EAGER)
	@JoinColumn (name="n_contrato_id", referencedColumnName="n_id", insertable=false, updatable=false)
	private SmpaotContrato contrato;

	/** Categoria del presupuesto */
	@Column (name="e_categoria", nullable = true)
	@Enumerated(EnumType.STRING)
	private SmpaotCategoriaPresupuesto categoria;

	/** Entidad u Organizacion */
	@Column (name="n_entidad_id", nullable = true)
	private Long entidadId;

	@ManyToOne (fetch=FetchType.EAGER)
	@JoinColumn (name="n_entidad_id", referencedColumnName="n_id", insertable=false, updatable=false)
	private SmpaotEntidad entidad;

	/** Taller */
	@Column (name="n_taller_id", nullable = true)
	private Long tallerId;

	@ManyToOne (fetch=FetchType.EAGER)
	@JoinColumn (name="n_taller_id", referencedColumnName="n_id", insertable=false, updatable=false)
	private SmpaotTaller taller;

	/** Valor presupuesto */
	@Column (name="n_valorpresupuesto", nullable = true)
	private Double valorPresupuesto;

	/** Estado del presupuesto */
	@Column (name="e_estado", nullable = true)
	@Enumerated(EnumType.STRING)
	private SmpaotEstadoPresupuesto estado;

	/** Notas u Observaciones */
	@Column (name="s_notas", nullable = true, columnDefinition = "TEXT")
	private String notas;

	/** Ultima Actualización */
	@Column (name="d_ultimaactualizacion", nullable = true)
	@Convert(converter = LocalDateTimePersistenceConverter.class)
	private LocalDateTime ultimaActualizacion;

	/** Valor Cerrado */
	@Column (name="n_valorcerrado", nullable = true)
	private Double valorCerrado;

	/** Valor Reservado */
	@Column (name="n_valorreservado", nullable = true)
	private Double valorReservado;

	/** Mensajes Sistema */
	@Column (name="s_mensajessistema", nullable = true, columnDefinition = "TEXT")
	private String mensajesSistema;

	/** Indica que se genero alarma d epresupuesto */
	@Column (name="b_alarmagenerada", nullable = true)
	private Boolean alarmaGenerada;

	/** Borrado logico. Si es verdadero el registro fue borrado */
	@Column(name = "b_deleted")
	private Boolean deleted;

	public SmpaotPresupuesto() {
		super();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:constructor: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		deleted = false;
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("Presupuesto [id=").append(id)
		.append(", categoria=").append(categoria)
		.append(", estado=").append(estado)
		.append(", valorCerrado=").append(valorCerrado)
		.append(", valorReservado=").append(valorReservado)
		.append(", mensajesSistema=").append(mensajesSistema)
		.append(", alarmaGenerada=").append(alarmaGenerada)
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
		SmpaotPresupuesto other = (SmpaotPresupuesto) obj;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		return true;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotPresupuesto#id}
	 */
	public Long getId() {
		return id;
	}

	/**
	 * Set Value
	 * @param id {@link SmpaotPresupuesto#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotPresupuesto#contratoId}
	 */
	public Long getContratoId() {
		return contratoId;
	}

	/**
	 * Set Value
	 * @param contratoId {@link SmpaotPresupuesto#contratoId}
	 */
	public void setContratoId(Long contratoId) {
		this.contratoId = contratoId;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotPresupuesto#contrato}
	 */
	public SmpaotContrato getContrato() {
		return contrato;
	}

	/**
	 * Set Value
	 * @param contrato {@link SmpaotPresupuesto#contrato}
	 */
	public void setContrato(SmpaotContrato contrato) {
		this.contrato = contrato;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotPresupuesto#categoria}
	 */
	public SmpaotCategoriaPresupuesto getCategoria() {
		return categoria;
	}

	/**
	 * Set Value
	 * @param categoria {@link SmpaotPresupuesto#categoria}
	 */
	public void setCategoria(SmpaotCategoriaPresupuesto categoria) {
		this.categoria = categoria;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotPresupuesto#entidadId}
	 */
	public Long getEntidadId() {
		return entidadId;
	}

	/**
	 * Set Value
	 * @param entidadId {@link SmpaotPresupuesto#entidadId}
	 */
	public void setEntidadId(Long entidadId) {
		this.entidadId = entidadId;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotPresupuesto#entidad}
	 */
	public SmpaotEntidad getEntidad() {
		return entidad;
	}

	/**
	 * Set Value
	 * @param entidad {@link SmpaotPresupuesto#entidad}
	 */
	public void setEntidad(SmpaotEntidad entidad) {
		this.entidad = entidad;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotPresupuesto#tallerId}
	 */
	public Long getTallerId() {
		return tallerId;
	}

	/**
	 * Set Value
	 * @param tallerId {@link SmpaotPresupuesto#tallerId}
	 */
	public void setTallerId(Long tallerId) {
		this.tallerId = tallerId;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotPresupuesto#taller}
	 */
	public SmpaotTaller getTaller() {
		return taller;
	}

	/**
	 * Set Value
	 * @param taller {@link SmpaotPresupuesto#taller}
	 */
	public void setTaller(SmpaotTaller taller) {
		this.taller = taller;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotPresupuesto#valorPresupuesto}
	 */
	public Double getValorPresupuesto() {
		return valorPresupuesto;
	}

	/**
	 * Set Value
	 * @param valorPresupuesto {@link SmpaotPresupuesto#valorPresupuesto}
	 */
	public void setValorPresupuesto(Double valorPresupuesto) {
		this.valorPresupuesto = valorPresupuesto;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotPresupuesto#estado}
	 */
	public SmpaotEstadoPresupuesto getEstado() {
		return estado;
	}

	/**
	 * Set Value
	 * @param estado {@link SmpaotPresupuesto#estado}
	 */
	public void setEstado(SmpaotEstadoPresupuesto estado) {
		this.estado = estado;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotPresupuesto#notas}
	 */
	public String getNotas() {
		return notas;
	}

	/**
	 * Set Value
	 * @param notas {@link SmpaotPresupuesto#notas}
	 */
	public void setNotas(String notas) {
		this.notas = notas;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotPresupuesto#ultimaActualizacion}
	 */
	public LocalDateTime getUltimaActualizacion() {
		return ultimaActualizacion;
	}

	/**
	 * Set Value
	 * @param ultimaActualizacion {@link SmpaotPresupuesto#ultimaActualizacion}
	 */
	public void setUltimaActualizacion(LocalDateTime ultimaActualizacion) {
		this.ultimaActualizacion = ultimaActualizacion;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotPresupuesto#valorCerrado}
	 */
	public Double getValorCerrado() {
		return valorCerrado;
	}

	/**
	 * Set Value
	 * @param valorCerrado {@link SmpaotPresupuesto#valorCerrado}
	 */
	public void setValorCerrado(Double valorCerrado) {
		this.valorCerrado = valorCerrado;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotPresupuesto#valorReservado}
	 */
	public Double getValorReservado() {
		return valorReservado;
	}

	/**
	 * Set Value
	 * @param valorReservado {@link SmpaotPresupuesto#valorReservado}
	 */
	public void setValorReservado(Double valorReservado) {
		this.valorReservado = valorReservado;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotPresupuesto#mensajesSistema}
	 */
	public String getMensajesSistema() {
		return mensajesSistema;
	}

	/**
	 * Set Value
	 * @param mensajesSistema {@link SmpaotPresupuesto#mensajesSistema}
	 */
	public void setMensajesSistema(String mensajesSistema) {
		this.mensajesSistema = mensajesSistema;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotPresupuesto#alarmaGenerada}
	 */
	public Boolean getAlarmaGenerada() {
		return alarmaGenerada;
	}

	/**
	 * Set Value
	 * @param alarmaGenerada {@link SmpaotPresupuesto#alarmaGenerada}
	 */
	public void setAlarmaGenerada(Boolean alarmaGenerada) {
		this.alarmaGenerada = alarmaGenerada;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotPresupuesto#deleted}
	 */
	public Boolean getDeleted() {
		return deleted;
	}

	/**
	 * Set Value
	 * @param deleted {@link SmpaotPresupuesto#deleted}
	 */
	public void setDeleted(Boolean deleted) {
		this.deleted = deleted;
	}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:end: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
