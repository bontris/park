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
import javax.persistence.Entity;
import javax.persistence.Column;
import java.io.Serializable;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/** 
* Servicio o Mano de Obra
*/
@Entity
@Table( name = "smparep_servicio"
		, indexes = {
			@Index(columnList = "s_codigo",name="smparep_servicio_codigo")
			,@Index(columnList = "n_sistema_id",name="smparep_servicio_sistema")
			,@Index(columnList = "n_subsistema_id",name="smparep_servicio_subsistema")
			,@Index(columnList = "n_categoriataller_id",name="smparep_servicio_categoriataller")
})
@SequenceGenerator(name = "seq_id", sequenceName = "smparep_servicio_seq", allocationSize = 1)
@Where(clause="b_deleted='false'")
public class SmparepServicio implements Serializable {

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

	/** Relaciona servicio a un taller determinado */
	@Column (name="n_categoriataller_id", nullable = true)
	private Long categoriaTallerId;

	@ManyToOne (fetch=FetchType.EAGER)
	@JoinColumn (name="n_categoriataller_id", referencedColumnName="n_id", insertable=false, updatable=false)
	private SmparepCategoriaTaller categoriaTaller;

	/** Precio Unidad */
	@Column (name="n_precio", nullable = true)
	private Double precio;

	/** Porcentaje IVA */
	@Column (name="n_porcentajeiva", nullable = true)
	private Double porcentajeIva;

	/** Campo para notas del servicio */
	@Column (name="s_notas", nullable = true)
	private String notas;

	/** Muestra si el servicio se encuentra en estado aprobado. */
	@Column (name="b_aprobado", nullable = true)
	private Boolean aprobado;

	/** Borrado logico. Si es verdadero el registro fue borrado */
	@Column(name = "b_deleted")
	private Boolean deleted;

	public SmparepServicio() {
		super();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:constructor: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		deleted = false;
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("Servicio [id=").append(id)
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
		SmparepServicio other = (SmparepServicio) obj;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		return true;
	}

	/**
	 * Get Value
	 * @return {@link SmparepServicio#id}
	 */
	public Long getId() {
		return id;
	}

	/**
	 * Set Value
	 * @param id {@link SmparepServicio#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * Get Value
	 * @return {@link SmparepServicio#codigo}
	 */
	public String getCodigo() {
		return codigo;
	}

	/**
	 * Set Value
	 * @param codigo {@link SmparepServicio#codigo}
	 */
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	/**
	 * Get Value
	 * @return {@link SmparepServicio#nombre}
	 */
	public String getNombre() {
		return nombre;
	}

	/**
	 * Set Value
	 * @param nombre {@link SmparepServicio#nombre}
	 */
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	/**
	 * Get Value
	 * @return {@link SmparepServicio#sistemaId}
	 */
	public Long getSistemaId() {
		return sistemaId;
	}

	/**
	 * Set Value
	 * @param sistemaId {@link SmparepServicio#sistemaId}
	 */
	public void setSistemaId(Long sistemaId) {
		this.sistemaId = sistemaId;
	}
	/**
	 * Get Value
	 * @return {@link SmparepServicio#sistema}
	 */
	public SmparepSistema getSistema() {
		return sistema;
	}

	/**
	 * Set Value
	 * @param sistema {@link SmparepServicio#sistema}
	 */
	public void setSistema(SmparepSistema sistema) {
		this.sistema = sistema;
	}

	/**
	 * Get Value
	 * @return {@link SmparepServicio#subsistemaId}
	 */
	public Long getSubsistemaId() {
		return subsistemaId;
	}

	/**
	 * Set Value
	 * @param subsistemaId {@link SmparepServicio#subsistemaId}
	 */
	public void setSubsistemaId(Long subsistemaId) {
		this.subsistemaId = subsistemaId;
	}
	/**
	 * Get Value
	 * @return {@link SmparepServicio#subsistema}
	 */
	public SmparepSubsistema getSubsistema() {
		return subsistema;
	}

	/**
	 * Set Value
	 * @param subsistema {@link SmparepServicio#subsistema}
	 */
	public void setSubsistema(SmparepSubsistema subsistema) {
		this.subsistema = subsistema;
	}

	/**
	 * Get Value
	 * @return {@link SmparepServicio#categoriaTallerId}
	 */
	public Long getCategoriaTallerId() {
		return categoriaTallerId;
	}

	/**
	 * Set Value
	 * @param categoriaTallerId {@link SmparepServicio#categoriaTallerId}
	 */
	public void setCategoriaTallerId(Long categoriaTallerId) {
		this.categoriaTallerId = categoriaTallerId;
	}
	/**
	 * Get Value
	 * @return {@link SmparepServicio#categoriaTaller}
	 */
	public SmparepCategoriaTaller getCategoriaTaller() {
		return categoriaTaller;
	}

	/**
	 * Set Value
	 * @param categoriaTaller {@link SmparepServicio#categoriaTaller}
	 */
	public void setCategoriaTaller(SmparepCategoriaTaller categoriaTaller) {
		this.categoriaTaller = categoriaTaller;
	}

	/**
	 * Get Value
	 * @return {@link SmparepServicio#precio}
	 */
	public Double getPrecio() {
		return precio;
	}

	/**
	 * Set Value
	 * @param precio {@link SmparepServicio#precio}
	 */
	public void setPrecio(Double precio) {
		this.precio = precio;
	}

	/**
	 * Get Value
	 * @return {@link SmparepServicio#porcentajeIva}
	 */
	public Double getPorcentajeIva() {
		return porcentajeIva;
	}

	/**
	 * Set Value
	 * @param porcentajeIva {@link SmparepServicio#porcentajeIva}
	 */
	public void setPorcentajeIva(Double porcentajeIva) {
		this.porcentajeIva = porcentajeIva;
	}

	/**
	 * Get Value
	 * @return {@link SmparepServicio#notas}
	 */
	public String getNotas() {
		return notas;
	}

	/**
	 * Set Value
	 * @param notas {@link SmparepServicio#notas}
	 */
	public void setNotas(String notas) {
		this.notas = notas;
	}

	/**
	 * Get Value
	 * @return {@link SmparepServicio#aprobado}
	 */
	public Boolean getAprobado() {
		return aprobado;
	}

	/**
	 * Set Value
	 * @param aprobado {@link SmparepServicio#aprobado}
	 */
	public void setAprobado(Boolean aprobado) {
		this.aprobado = aprobado;
	}

	/**
	 * Get Value
	 * @return {@link SmparepServicio#deleted}
	 */
	public Boolean getDeleted() {
		return deleted;
	}

	/**
	 * Set Value
	 * @param deleted {@link SmparepServicio#deleted}
	 */
	public void setDeleted(Boolean deleted) {
		this.deleted = deleted;
	}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:end: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
