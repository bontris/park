package com.ospinternational.sm.smpa.service.domain.seguridad;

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
import com.ospinternational.sm.smpa.service.domain.enums.seguridad.SmpasegCategoriaRol;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import java.time.LocalDateTime;
import com.ospinternational.sm.service.converter.common.LocalDateTimePersistenceConverter;
import javax.persistence.Convert;
import javax.persistence.Index;

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/** 
* Roles o Perfiles de usuario del sistema SMPA
*/
@Entity
@Table( name = "smpaseg_rol"
		, indexes = {
			@Index(columnList = "s_codigo",name="smpaseg_rol_codigo")
})
@SequenceGenerator(name = "seq_id", sequenceName = "smpaseg_rol_seq", allocationSize = 1)
@Where(clause="b_deleted='false'")
public class SmpasegRol implements Serializable {

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	private static final long serialVersionUID = 1L;
	
	/** Id unico del registro */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_id")
	@Column(name = "n_id", nullable = false)
	private Long id;

	/** Codigo del Rol */
	@Column (name="s_codigo", nullable = false, unique = true)
	private String codigo;

	/** Nombre del rol de usuario */
	@Column (name="s_nombre", nullable = false)
	private String nombre;

	/** Categoria */
	@Column (name="e_categoria", nullable = true)
	@Enumerated(EnumType.STRING)
	private SmpasegCategoriaRol categoria;

	/** Nivel de jerarquia */
	@Column (name="n_nivel", nullable = true)
	private Integer nivel;

	/** Descripción del Rol */
	@Column (name="s_descripcion", nullable = true)
	private String descripcion;

	/** fecha ultimo cambio en el registro */
	@Column (name="d_ultimocambio", nullable = true)
	@Convert(converter = LocalDateTimePersistenceConverter.class)
	private LocalDateTime ultimoCambio;

	/** Fecha de Creación */
	@Column (name="d_creacion", nullable = true)
	@Convert(converter = LocalDateTimePersistenceConverter.class)
	private LocalDateTime creacion;

	/** Borrado logico. Si es verdadero el registro fue borrado */
	@Column(name = "b_deleted")
	private Boolean deleted;

	public SmpasegRol() {
		super();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:constructor: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		deleted = false;
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("Rol [id=").append(id)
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
		SmpasegRol other = (SmpasegRol) obj;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		return true;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegRol#id}
	 */
	public Long getId() {
		return id;
	}

	/**
	 * Set Value
	 * @param id {@link SmpasegRol#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegRol#codigo}
	 */
	public String getCodigo() {
		return codigo;
	}

	/**
	 * Set Value
	 * @param codigo {@link SmpasegRol#codigo}
	 */
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegRol#nombre}
	 */
	public String getNombre() {
		return nombre;
	}

	/**
	 * Set Value
	 * @param nombre {@link SmpasegRol#nombre}
	 */
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegRol#categoria}
	 */
	public SmpasegCategoriaRol getCategoria() {
		return categoria;
	}

	/**
	 * Set Value
	 * @param categoria {@link SmpasegRol#categoria}
	 */
	public void setCategoria(SmpasegCategoriaRol categoria) {
		this.categoria = categoria;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegRol#nivel}
	 */
	public Integer getNivel() {
		return nivel;
	}

	/**
	 * Set Value
	 * @param nivel {@link SmpasegRol#nivel}
	 */
	public void setNivel(Integer nivel) {
		this.nivel = nivel;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegRol#descripcion}
	 */
	public String getDescripcion() {
		return descripcion;
	}

	/**
	 * Set Value
	 * @param descripcion {@link SmpasegRol#descripcion}
	 */
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegRol#ultimoCambio}
	 */
	public LocalDateTime getUltimoCambio() {
		return ultimoCambio;
	}

	/**
	 * Set Value
	 * @param ultimoCambio {@link SmpasegRol#ultimoCambio}
	 */
	public void setUltimoCambio(LocalDateTime ultimoCambio) {
		this.ultimoCambio = ultimoCambio;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegRol#creacion}
	 */
	public LocalDateTime getCreacion() {
		return creacion;
	}

	/**
	 * Set Value
	 * @param creacion {@link SmpasegRol#creacion}
	 */
	public void setCreacion(LocalDateTime creacion) {
		this.creacion = creacion;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegRol#deleted}
	 */
	public Boolean getDeleted() {
		return deleted;
	}

	/**
	 * Set Value
	 * @param deleted {@link SmpasegRol#deleted}
	 */
	public void setDeleted(Boolean deleted) {
		this.deleted = deleted;
	}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:end: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
