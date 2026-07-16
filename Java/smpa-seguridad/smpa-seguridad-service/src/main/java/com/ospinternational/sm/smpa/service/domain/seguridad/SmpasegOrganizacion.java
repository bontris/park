package com.ospinternational.sm.smpa.service.domain.seguridad;

import org.hibernate.annotations.Where;
import javax.persistence.Table;
import javax.persistence.SequenceGenerator;
import javax.persistence.ManyToOne;
import javax.persistence.JoinColumn;
import javax.persistence.Id;
import javax.persistence.GenerationType;
import javax.persistence.GeneratedValue;
import javax.persistence.FetchType;
import javax.persistence.Enumerated;
import javax.persistence.EnumType;
import javax.persistence.Entity;
import javax.persistence.Column;
import java.io.Serializable;
import com.ospinternational.sm.smpa.service.domain.enums.seguridad.SmpasegCategoriaRol;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/** 
* Organización o Empresa
*/
@Entity
@Table( name = "smpaseg_organizacion"
)
@SequenceGenerator(name = "seq_id", sequenceName = "smpaseg_organizacion_seq", allocationSize = 1)
@Where(clause="b_deleted='false'")
public class SmpasegOrganizacion implements Serializable {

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

	/** Categoria Organizacion - Debe coincidrr con los roles */
	@Column (name="e_categoria", nullable = true)
	@Enumerated(EnumType.STRING)
	private SmpasegCategoriaRol categoria;

	/** Categoria del taller. Permite crear listas de repuestos */
	@Column (name="n_categoriataller_id", nullable = true)
	private Long categoriaTallerId;

	@ManyToOne (fetch=FetchType.EAGER)
	@JoinColumn (name="n_categoriataller_id", referencedColumnName="n_id", insertable=false, updatable=false)
	private SmpasegCategoriaTaller categoriaTaller;

	/** Ruta para descargar logo */
	@Column (name="s_logo", nullable = true)
	private String logo;

	/** Email contacto */
	@Column (name="s_email", nullable = true)
	private String email;

	/** Direccion */
	@Column (name="s_direccion", nullable = true)
	private String direccion;

	/** NIT */
	@Column (name="s_nit", nullable = true)
	private String nit;

	/** Observaciones */
	@Column (name="s_observaciones", nullable = true)
	private String observaciones;

	/** Correos Notificación */
	@Column (name="s_correosnotificacion", nullable = true)
	private String correosNotificacion;

	/** Borrado logico. Si es verdadero el registro fue borrado */
	@Column(name = "b_deleted")
	private Boolean deleted;

	public SmpasegOrganizacion() {
		super();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:constructor: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		deleted = false;
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("Organizacion [id=").append(id)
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
		SmpasegOrganizacion other = (SmpasegOrganizacion) obj;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		return true;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegOrganizacion#id}
	 */
	public Long getId() {
		return id;
	}

	/**
	 * Set Value
	 * @param id {@link SmpasegOrganizacion#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegOrganizacion#codigo}
	 */
	public String getCodigo() {
		return codigo;
	}

	/**
	 * Set Value
	 * @param codigo {@link SmpasegOrganizacion#codigo}
	 */
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegOrganizacion#nombre}
	 */
	public String getNombre() {
		return nombre;
	}

	/**
	 * Set Value
	 * @param nombre {@link SmpasegOrganizacion#nombre}
	 */
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegOrganizacion#categoria}
	 */
	public SmpasegCategoriaRol getCategoria() {
		return categoria;
	}

	/**
	 * Set Value
	 * @param categoria {@link SmpasegOrganizacion#categoria}
	 */
	public void setCategoria(SmpasegCategoriaRol categoria) {
		this.categoria = categoria;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegOrganizacion#categoriaTallerId}
	 */
	public Long getCategoriaTallerId() {
		return categoriaTallerId;
	}

	/**
	 * Set Value
	 * @param categoriaTallerId {@link SmpasegOrganizacion#categoriaTallerId}
	 */
	public void setCategoriaTallerId(Long categoriaTallerId) {
		this.categoriaTallerId = categoriaTallerId;
	}
	/**
	 * Get Value
	 * @return {@link SmpasegOrganizacion#categoriaTaller}
	 */
	public SmpasegCategoriaTaller getCategoriaTaller() {
		return categoriaTaller;
	}

	/**
	 * Set Value
	 * @param categoriaTaller {@link SmpasegOrganizacion#categoriaTaller}
	 */
	public void setCategoriaTaller(SmpasegCategoriaTaller categoriaTaller) {
		this.categoriaTaller = categoriaTaller;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegOrganizacion#logo}
	 */
	public String getLogo() {
		return logo;
	}

	/**
	 * Set Value
	 * @param logo {@link SmpasegOrganizacion#logo}
	 */
	public void setLogo(String logo) {
		this.logo = logo;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegOrganizacion#email}
	 */
	public String getEmail() {
		return email;
	}

	/**
	 * Set Value
	 * @param email {@link SmpasegOrganizacion#email}
	 */
	public void setEmail(String email) {
		this.email = email;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegOrganizacion#direccion}
	 */
	public String getDireccion() {
		return direccion;
	}

	/**
	 * Set Value
	 * @param direccion {@link SmpasegOrganizacion#direccion}
	 */
	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegOrganizacion#nit}
	 */
	public String getNit() {
		return nit;
	}

	/**
	 * Set Value
	 * @param nit {@link SmpasegOrganizacion#nit}
	 */
	public void setNit(String nit) {
		this.nit = nit;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegOrganizacion#observaciones}
	 */
	public String getObservaciones() {
		return observaciones;
	}

	/**
	 * Set Value
	 * @param observaciones {@link SmpasegOrganizacion#observaciones}
	 */
	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegOrganizacion#correosNotificacion}
	 */
	public String getCorreosNotificacion() {
		return correosNotificacion;
	}

	/**
	 * Set Value
	 * @param correosNotificacion {@link SmpasegOrganizacion#correosNotificacion}
	 */
	public void setCorreosNotificacion(String correosNotificacion) {
		this.correosNotificacion = correosNotificacion;
	}

	/**
	 * Get Value
	 * @return {@link SmpasegOrganizacion#deleted}
	 */
	public Boolean getDeleted() {
		return deleted;
	}

	/**
	 * Set Value
	 * @param deleted {@link SmpasegOrganizacion#deleted}
	 */
	public void setDeleted(Boolean deleted) {
		this.deleted = deleted;
	}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:end: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
