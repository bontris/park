package com.ospinternational.sm.smpa.service.domain.repuestos;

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
import javax.persistence.Column;
import java.io.Serializable;
import com.ospinternational.sm.smpa.service.domain.enums.repuestos.SmparepUnidades;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/** 
* Repuesto
*/
@Entity
@Table( name = "smparep_repuesto"
		, indexes = {
			@Index(columnList = "s_codigo",name="smparep_repuesto_codigo")
			,@Index(columnList = "n_sistema_id",name="smparep_repuesto_sistema")
			,@Index(columnList = "n_subsistema_id",name="smparep_repuesto_subsistema")
			,@Index(columnList = "n_tipo_id",name="smparep_repuesto_tipo")
			,@Index(columnList = "n_categoriataller_id",name="smparep_repuesto_categoriataller")
})
@SequenceGenerator(name = "seq_id", sequenceName = "smparep_repuesto_seq", allocationSize = 1)
@Where(clause="b_deleted='false'")
public class SmparepRepuesto implements Serializable {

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

	/** Nombre */
	@Column (name="s_nombre", nullable = true)
	private String nombre;

	/** Sistema */
	@Column (name="n_sistema_id", nullable = true)
	private Long sistemaId;

	@ManyToOne (fetch=FetchType.EAGER)
	@JoinColumn (name="n_sistema_id", referencedColumnName="n_id", insertable=false, updatable=false)
	private SmparepSistema sistema;

	/** Subsistema */
	@Column (name="n_subsistema_id", nullable = true)
	private Long subsistemaId;

	@ManyToOne (fetch=FetchType.EAGER)
	@JoinColumn (name="n_subsistema_id", referencedColumnName="n_id", insertable=false, updatable=false)
	private SmparepSubsistema subsistema;

	/** Tipo Respuesta */
	@Column (name="n_tipo_id", nullable = true)
	private Long tipoId;

	@ManyToOne (fetch=FetchType.EAGER)
	@JoinColumn (name="n_tipo_id", referencedColumnName="n_id", insertable=false, updatable=false)
	private SmparepTipoRepuesto tipo;

	/** Relaciona repuesto a un taller determinado */
	@Column (name="n_categoriataller_id", nullable = true)
	private Long categoriaTallerId;

	@ManyToOne (fetch=FetchType.EAGER)
	@JoinColumn (name="n_categoriataller_id", referencedColumnName="n_id", insertable=false, updatable=false)
	private SmparepCategoriaTaller categoriaTaller;

	/** Tipo Unidad */
	@Column (name="e_unidad", nullable = true)
	@Enumerated(EnumType.STRING)
	private SmparepUnidades unidad;

	/** Precio Unidad */
	@Column (name="n_preciounidad", nullable = true)
	private Double precioUnidad;

	/** Porcentaje IVA */
	@Column (name="n_porcentajeiva", nullable = true)
	private Double porcentajeIva;

	/** Dias garantia */
	@Column (name="n_periodogarantia", nullable = true)
	private Integer periodoGarantia;

	/** Notas */
	@Column (name="s_notas", nullable = true)
	private String notas;

	/** Aprobado */
	@Column (name="b_aprobado", nullable = true)
	private Boolean aprobado;

	/** Borrado logico. Si es verdadero el registro fue borrado */
	@Column(name = "b_deleted")
	private Boolean deleted;

	public SmparepRepuesto() {
		super();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:constructor: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		deleted = false;
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("Repuesto [id=").append(id)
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
		SmparepRepuesto other = (SmparepRepuesto) obj;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		return true;
	}

	/**
	 * Get Value
	 * @return {@link SmparepRepuesto#id}
	 */
	public Long getId() {
		return id;
	}

	/**
	 * Set Value
	 * @param id {@link SmparepRepuesto#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * Get Value
	 * @return {@link SmparepRepuesto#codigo}
	 */
	public String getCodigo() {
		return codigo;
	}

	/**
	 * Set Value
	 * @param codigo {@link SmparepRepuesto#codigo}
	 */
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	/**
	 * Get Value
	 * @return {@link SmparepRepuesto#nombre}
	 */
	public String getNombre() {
		return nombre;
	}

	/**
	 * Set Value
	 * @param nombre {@link SmparepRepuesto#nombre}
	 */
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	/**
	 * Get Value
	 * @return {@link SmparepRepuesto#sistemaId}
	 */
	public Long getSistemaId() {
		return sistemaId;
	}

	/**
	 * Set Value
	 * @param sistemaId {@link SmparepRepuesto#sistemaId}
	 */
	public void setSistemaId(Long sistemaId) {
		this.sistemaId = sistemaId;
	}
	/**
	 * Get Value
	 * @return {@link SmparepRepuesto#sistema}
	 */
	public SmparepSistema getSistema() {
		return sistema;
	}

	/**
	 * Set Value
	 * @param sistema {@link SmparepRepuesto#sistema}
	 */
	public void setSistema(SmparepSistema sistema) {
		this.sistema = sistema;
	}

	/**
	 * Get Value
	 * @return {@link SmparepRepuesto#subsistemaId}
	 */
	public Long getSubsistemaId() {
		return subsistemaId;
	}

	/**
	 * Set Value
	 * @param subsistemaId {@link SmparepRepuesto#subsistemaId}
	 */
	public void setSubsistemaId(Long subsistemaId) {
		this.subsistemaId = subsistemaId;
	}
	/**
	 * Get Value
	 * @return {@link SmparepRepuesto#subsistema}
	 */
	public SmparepSubsistema getSubsistema() {
		return subsistema;
	}

	/**
	 * Set Value
	 * @param subsistema {@link SmparepRepuesto#subsistema}
	 */
	public void setSubsistema(SmparepSubsistema subsistema) {
		this.subsistema = subsistema;
	}

	/**
	 * Get Value
	 * @return {@link SmparepRepuesto#tipoId}
	 */
	public Long getTipoId() {
		return tipoId;
	}

	/**
	 * Set Value
	 * @param tipoId {@link SmparepRepuesto#tipoId}
	 */
	public void setTipoId(Long tipoId) {
		this.tipoId = tipoId;
	}
	/**
	 * Get Value
	 * @return {@link SmparepRepuesto#tipo}
	 */
	public SmparepTipoRepuesto getTipo() {
		return tipo;
	}

	/**
	 * Set Value
	 * @param tipo {@link SmparepRepuesto#tipo}
	 */
	public void setTipo(SmparepTipoRepuesto tipo) {
		this.tipo = tipo;
	}

	/**
	 * Get Value
	 * @return {@link SmparepRepuesto#categoriaTallerId}
	 */
	public Long getCategoriaTallerId() {
		return categoriaTallerId;
	}

	/**
	 * Set Value
	 * @param categoriaTallerId {@link SmparepRepuesto#categoriaTallerId}
	 */
	public void setCategoriaTallerId(Long categoriaTallerId) {
		this.categoriaTallerId = categoriaTallerId;
	}
	/**
	 * Get Value
	 * @return {@link SmparepRepuesto#categoriaTaller}
	 */
	public SmparepCategoriaTaller getCategoriaTaller() {
		return categoriaTaller;
	}

	/**
	 * Set Value
	 * @param categoriaTaller {@link SmparepRepuesto#categoriaTaller}
	 */
	public void setCategoriaTaller(SmparepCategoriaTaller categoriaTaller) {
		this.categoriaTaller = categoriaTaller;
	}

	/**
	 * Get Value
	 * @return {@link SmparepRepuesto#unidad}
	 */
	public SmparepUnidades getUnidad() {
		return unidad;
	}

	/**
	 * Set Value
	 * @param unidad {@link SmparepRepuesto#unidad}
	 */
	public void setUnidad(SmparepUnidades unidad) {
		this.unidad = unidad;
	}

	/**
	 * Get Value
	 * @return {@link SmparepRepuesto#precioUnidad}
	 */
	public Double getPrecioUnidad() {
		return precioUnidad;
	}

	/**
	 * Set Value
	 * @param precioUnidad {@link SmparepRepuesto#precioUnidad}
	 */
	public void setPrecioUnidad(Double precioUnidad) {
		this.precioUnidad = precioUnidad;
	}

	/**
	 * Get Value
	 * @return {@link SmparepRepuesto#porcentajeIva}
	 */
	public Double getPorcentajeIva() {
		return porcentajeIva;
	}

	/**
	 * Set Value
	 * @param porcentajeIva {@link SmparepRepuesto#porcentajeIva}
	 */
	public void setPorcentajeIva(Double porcentajeIva) {
		this.porcentajeIva = porcentajeIva;
	}

	/**
	 * Get Value
	 * @return {@link SmparepRepuesto#periodoGarantia}
	 */
	public Integer getPeriodoGarantia() {
		return periodoGarantia;
	}

	/**
	 * Set Value
	 * @param periodoGarantia {@link SmparepRepuesto#periodoGarantia}
	 */
	public void setPeriodoGarantia(Integer periodoGarantia) {
		this.periodoGarantia = periodoGarantia;
	}

	/**
	 * Get Value
	 * @return {@link SmparepRepuesto#notas}
	 */
	public String getNotas() {
		return notas;
	}

	/**
	 * Set Value
	 * @param notas {@link SmparepRepuesto#notas}
	 */
	public void setNotas(String notas) {
		this.notas = notas;
	}

	/**
	 * Get Value
	 * @return {@link SmparepRepuesto#aprobado}
	 */
	public Boolean getAprobado() {
		return aprobado;
	}

	/**
	 * Set Value
	 * @param aprobado {@link SmparepRepuesto#aprobado}
	 */
	public void setAprobado(Boolean aprobado) {
		this.aprobado = aprobado;
	}

	/**
	 * Get Value
	 * @return {@link SmparepRepuesto#deleted}
	 */
	public Boolean getDeleted() {
		return deleted;
	}

	/**
	 * Set Value
	 * @param deleted {@link SmparepRepuesto#deleted}
	 */
	public void setDeleted(Boolean deleted) {
		this.deleted = deleted;
	}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:end: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
