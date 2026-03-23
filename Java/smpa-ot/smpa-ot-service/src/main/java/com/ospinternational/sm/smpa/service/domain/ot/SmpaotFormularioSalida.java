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
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.FetchType;

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/** 
* Formulario Salida
*/
@Entity
@Table( name = "smpaot_formulariosalida"
)
@SequenceGenerator(name = "seq_id", sequenceName = "smpaot_formulariosalida_seq", allocationSize = 1)
public class SmpaotFormularioSalida implements Serializable {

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

	/** Formulario Ingreso */
	@Column (name="n_formularioingreso_id", nullable = true)
	private Long formularioIngresoId;

	@ManyToOne (fetch=FetchType.EAGER)
	@JoinColumn (name="n_formularioingreso_id", referencedColumnName="n_id", insertable=false, updatable=false)
	private SmpaotFormularioIngreso formularioIngreso;

	/** Descripción */
	@Column (name="s_notas", nullable = true)
	private String notas;

	/** Firma */
	@Column (name="s_firma", nullable = true)
	private String firma;

	/** Recibe a Satisfacción */
	@Column (name="b_recibeasatisfaccion", nullable = true)
	private Boolean recibeASatisfaccion;

	public SmpaotFormularioSalida() {
		super();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:constructor: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("FormularioSalida [id=").append(id)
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
		SmpaotFormularioSalida other = (SmpaotFormularioSalida) obj;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		return true;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotFormularioSalida#id}
	 */
	public Long getId() {
		return id;
	}

	/**
	 * Set Value
	 * @param id {@link SmpaotFormularioSalida#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotFormularioSalida#otId}
	 */
	public Long getOtId() {
		return otId;
	}

	/**
	 * Set Value
	 * @param otId {@link SmpaotFormularioSalida#otId}
	 */
	public void setOtId(Long otId) {
		this.otId = otId;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotFormularioSalida#fecha}
	 */
	public LocalDateTime getFecha() {
		return fecha;
	}

	/**
	 * Set Value
	 * @param fecha {@link SmpaotFormularioSalida#fecha}
	 */
	public void setFecha(LocalDateTime fecha) {
		this.fecha = fecha;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotFormularioSalida#usuario}
	 */
	public String getUsuario() {
		return usuario;
	}

	/**
	 * Set Value
	 * @param usuario {@link SmpaotFormularioSalida#usuario}
	 */
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotFormularioSalida#formularioIngresoId}
	 */
	public Long getFormularioIngresoId() {
		return formularioIngresoId;
	}

	/**
	 * Set Value
	 * @param formularioIngresoId {@link SmpaotFormularioSalida#formularioIngresoId}
	 */
	public void setFormularioIngresoId(Long formularioIngresoId) {
		this.formularioIngresoId = formularioIngresoId;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotFormularioSalida#formularioIngreso}
	 */
	public SmpaotFormularioIngreso getFormularioIngreso() {
		return formularioIngreso;
	}

	/**
	 * Set Value
	 * @param formularioIngreso {@link SmpaotFormularioSalida#formularioIngreso}
	 */
	public void setFormularioIngreso(SmpaotFormularioIngreso formularioIngreso) {
		this.formularioIngreso = formularioIngreso;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotFormularioSalida#notas}
	 */
	public String getNotas() {
		return notas;
	}

	/**
	 * Set Value
	 * @param notas {@link SmpaotFormularioSalida#notas}
	 */
	public void setNotas(String notas) {
		this.notas = notas;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotFormularioSalida#firma}
	 */
	public String getFirma() {
		return firma;
	}

	/**
	 * Set Value
	 * @param firma {@link SmpaotFormularioSalida#firma}
	 */
	public void setFirma(String firma) {
		this.firma = firma;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotFormularioSalida#recibeASatisfaccion}
	 */
	public Boolean getRecibeASatisfaccion() {
		return recibeASatisfaccion;
	}

	/**
	 * Set Value
	 * @param recibeASatisfaccion {@link SmpaotFormularioSalida#recibeASatisfaccion}
	 */
	public void setRecibeASatisfaccion(Boolean recibeASatisfaccion) {
		this.recibeASatisfaccion = recibeASatisfaccion;
	}

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:end: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
