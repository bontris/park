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
import com.ospinternational.sm.smpa.service.domain.enums.ot.SmpaotPrioridadOt;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import com.ospinternational.sm.smpa.service.domain.enums.ot.SmpaotEstadoOt;
import javax.persistence.Index;

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/** 
* Orden de Trabajo
*/
@Entity
@Table( name = "smpaot_ordentrabajo"
		, indexes = {
			@Index(columnList = "s_placa",name="smpaot_ordentrabajo_placa")
			,@Index(columnList = "s_alias",name="smpaot_ordentrabajo_alias")
			,@Index(columnList = "s_clasevehiculo",name="smpaot_ordentrabajo_clasevehiculo")
			,@Index(columnList = "d_creacion",name="smpaot_ordentrabajo_creacion")
			,@Index(columnList = "n_entidad_id",name="smpaot_ordentrabajo_entidad")
			,@Index(columnList = "e_estado",name="smpaot_ordentrabajo_estado")
			,@Index(columnList = "n_taller_id",name="smpaot_ordentrabajo_taller")
			,@Index(columnList = "d_cierre",name="smpaot_ordentrabajo_cierre")
			,@Index(columnList = "s_facturarepuestos",name="smpaot_ordentrabajo_facturarepuestos")
			,@Index(columnList = "s_facturaservicios",name="smpaot_ordentrabajo_facturaservicios")
})
@SequenceGenerator(name = "seq_id", sequenceName = "smpaot_ordentrabajo_seq", allocationSize = 1)
public class SmpaotOrdenTrabajo implements Serializable {

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	private static final long serialVersionUID = 1L;
	
	/** Id unico del registro */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_id")
	@Column(name = "n_id", nullable = false)
	private Long id;

	/** Placa Vehiculo de la orden de trabajo */
	@Column (name="s_placa", nullable = false)
	private String placa;

	/** Alias del Vehiculo de la orden de trabajo */
	@Column (name="s_alias", nullable = true)
	private String alias;

	/** Marca */
	@Column (name="s_marca", nullable = true)
	private String marca;

	/** Serie */
	@Column (name="s_serie", nullable = true)
	private String serie;

	/** Clase Vehiculo */
	@Column (name="s_clasevehiculo", nullable = true)
	private String claseVehiculo;

	/** Datos Extra Vehiculo */
	@Column (name="s_datosextravehiculo", nullable = true)
	private String datosExtraVehiculo;

	/** Fecha Creación */
	@Column (name="d_creacion", nullable = false)
	@Convert(converter = LocalDateTimePersistenceConverter.class)
	private LocalDateTime creacion;

	/** Codigo del usuario que crea la OT */
	@Column (name="s_usuariocreacion", nullable = true)
	private String usuarioCreacion;

	/** Entidad u Organizacion */
	@Column (name="n_entidad_id", nullable = true)
	private Long entidadId;

	@ManyToOne (fetch=FetchType.EAGER)
	@JoinColumn (name="n_entidad_id", referencedColumnName="n_id", insertable=false, updatable=false)
	private SmpaotEntidad entidad;

	/** Prioridad d ela OT */
	@Column (name="e_prioridad", nullable = true)
	@Enumerated(EnumType.STRING)
	private SmpaotPrioridadOt prioridad;

	/** Estado de la OT */
	@Column (name="e_estado", nullable = true)
	@Enumerated(EnumType.STRING)
	private SmpaotEstadoOt estado;

	/** Descripción de la solicitud de la Orden de Trabajo */
	@Column (name="s_descripcion", nullable = true, columnDefinition = "TEXT")
	private String descripcion;

	/** Taller */
	@Column (name="n_taller_id", nullable = true)
	private Long tallerId;

	@ManyToOne (fetch=FetchType.EAGER)
	@JoinColumn (name="n_taller_id", referencedColumnName="n_id", insertable=false, updatable=false)
	private SmpaotTaller taller;

	/** Id Formulario Ingreso */
	@Column (name="n_formularioingresoid", nullable = true)
	private Long formularioIngresoId;

	/** Id Formulario Salida */
	@Column (name="n_formulariosalidaid", nullable = true)
	private Long formularioSalidaId;

	/** Fecha Cierre */
	@Column (name="d_cierre", nullable = true)
	@Convert(converter = LocalDateTimePersistenceConverter.class)
	private LocalDateTime cierre;

	/** Notas posteriores a la ceracion de la OT */
	@Column (name="s_notas", nullable = true, columnDefinition = "TEXT")
	private String notas;

	/** Indica que la OT necesita atención. Por ejemplo. Esta demorando mas tiempo de lo esperado */
	@Column (name="b_alarma", nullable = true)
	private Boolean alarma;

	/** Subtotal Repuestos */
	@Column (name="n_subtotalrepuestos", nullable = true)
	private Double subtotalRepuestos;

	/** Subtotal Servicios */
	@Column (name="n_subtotalservicios", nullable = true)
	private Double subtotalServicios;

	/** Total Cotizado */
	@Column (name="n_totalcotizado", nullable = true)
	private Double totalCotizado;

	/** Total Cerrado */
	@Column (name="n_totalcerrado", nullable = true)
	private Double totalCerrado;

	/** Factura Repuestos */
	@Column (name="s_facturarepuestos", nullable = true)
	private String facturaRepuestos;

	/** Factura Servicios */
	@Column (name="s_facturaservicios", nullable = true)
	private String facturaServicios;

	public SmpaotOrdenTrabajo() {
		super();
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:constructor: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("OrdenTrabajo [id=").append(id)
		.append(", placa=").append(placa)
		.append(", creacion=").append(creacion)
		.append(", estado=").append(estado)
		.append(", formularioIngresoId=").append(formularioIngresoId)
		.append(", formularioSalidaId=").append(formularioSalidaId)
		.append(", cierre=").append(cierre)
		.append(", alarma=").append(alarma)
		.append(", subtotalRepuestos=").append(subtotalRepuestos)
		.append(", subtotalServicios=").append(subtotalServicios)
		.append(", totalCotizado=").append(totalCotizado)
		.append(", totalCerrado=").append(totalCerrado)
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
		SmpaotOrdenTrabajo other = (SmpaotOrdenTrabajo) obj;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		return true;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajo#id}
	 */
	public Long getId() {
		return id;
	}

	/**
	 * Set Value
	 * @param id {@link SmpaotOrdenTrabajo#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajo#placa}
	 */
	public String getPlaca() {
		return placa;
	}

	/**
	 * Set Value
	 * @param placa {@link SmpaotOrdenTrabajo#placa}
	 */
	public void setPlaca(String placa) {
		this.placa = placa;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajo#alias}
	 */
	public String getAlias() {
		return alias;
	}

	/**
	 * Set Value
	 * @param alias {@link SmpaotOrdenTrabajo#alias}
	 */
	public void setAlias(String alias) {
		this.alias = alias;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajo#marca}
	 */
	public String getMarca() {
		return marca;
	}

	/**
	 * Set Value
	 * @param marca {@link SmpaotOrdenTrabajo#marca}
	 */
	public void setMarca(String marca) {
		this.marca = marca;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajo#serie}
	 */
	public String getSerie() {
		return serie;
	}

	/**
	 * Set Value
	 * @param serie {@link SmpaotOrdenTrabajo#serie}
	 */
	public void setSerie(String serie) {
		this.serie = serie;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajo#claseVehiculo}
	 */
	public String getClaseVehiculo() {
		return claseVehiculo;
	}

	/**
	 * Set Value
	 * @param claseVehiculo {@link SmpaotOrdenTrabajo#claseVehiculo}
	 */
	public void setClaseVehiculo(String claseVehiculo) {
		this.claseVehiculo = claseVehiculo;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajo#datosExtraVehiculo}
	 */
	public String getDatosExtraVehiculo() {
		return datosExtraVehiculo;
	}

	/**
	 * Set Value
	 * @param datosExtraVehiculo {@link SmpaotOrdenTrabajo#datosExtraVehiculo}
	 */
	public void setDatosExtraVehiculo(String datosExtraVehiculo) {
		this.datosExtraVehiculo = datosExtraVehiculo;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajo#creacion}
	 */
	public LocalDateTime getCreacion() {
		return creacion;
	}

	/**
	 * Set Value
	 * @param creacion {@link SmpaotOrdenTrabajo#creacion}
	 */
	public void setCreacion(LocalDateTime creacion) {
		this.creacion = creacion;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajo#usuarioCreacion}
	 */
	public String getUsuarioCreacion() {
		return usuarioCreacion;
	}

	/**
	 * Set Value
	 * @param usuarioCreacion {@link SmpaotOrdenTrabajo#usuarioCreacion}
	 */
	public void setUsuarioCreacion(String usuarioCreacion) {
		this.usuarioCreacion = usuarioCreacion;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajo#entidadId}
	 */
	public Long getEntidadId() {
		return entidadId;
	}

	/**
	 * Set Value
	 * @param entidadId {@link SmpaotOrdenTrabajo#entidadId}
	 */
	public void setEntidadId(Long entidadId) {
		this.entidadId = entidadId;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajo#entidad}
	 */
	public SmpaotEntidad getEntidad() {
		return entidad;
	}

	/**
	 * Set Value
	 * @param entidad {@link SmpaotOrdenTrabajo#entidad}
	 */
	public void setEntidad(SmpaotEntidad entidad) {
		this.entidad = entidad;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajo#prioridad}
	 */
	public SmpaotPrioridadOt getPrioridad() {
		return prioridad;
	}

	/**
	 * Set Value
	 * @param prioridad {@link SmpaotOrdenTrabajo#prioridad}
	 */
	public void setPrioridad(SmpaotPrioridadOt prioridad) {
		this.prioridad = prioridad;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajo#estado}
	 */
	public SmpaotEstadoOt getEstado() {
		return estado;
	}

	/**
	 * Set Value
	 * @param estado {@link SmpaotOrdenTrabajo#estado}
	 */
	public void setEstado(SmpaotEstadoOt estado) {
		this.estado = estado;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajo#descripcion}
	 */
	public String getDescripcion() {
		return descripcion;
	}

	/**
	 * Set Value
	 * @param descripcion {@link SmpaotOrdenTrabajo#descripcion}
	 */
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajo#tallerId}
	 */
	public Long getTallerId() {
		return tallerId;
	}

	/**
	 * Set Value
	 * @param tallerId {@link SmpaotOrdenTrabajo#tallerId}
	 */
	public void setTallerId(Long tallerId) {
		this.tallerId = tallerId;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajo#taller}
	 */
	public SmpaotTaller getTaller() {
		return taller;
	}

	/**
	 * Set Value
	 * @param taller {@link SmpaotOrdenTrabajo#taller}
	 */
	public void setTaller(SmpaotTaller taller) {
		this.taller = taller;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajo#formularioIngresoId}
	 */
	public Long getFormularioIngresoId() {
		return formularioIngresoId;
	}

	/**
	 * Set Value
	 * @param formularioIngresoId {@link SmpaotOrdenTrabajo#formularioIngresoId}
	 */
	public void setFormularioIngresoId(Long formularioIngresoId) {
		this.formularioIngresoId = formularioIngresoId;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajo#formularioSalidaId}
	 */
	public Long getFormularioSalidaId() {
		return formularioSalidaId;
	}

	/**
	 * Set Value
	 * @param formularioSalidaId {@link SmpaotOrdenTrabajo#formularioSalidaId}
	 */
	public void setFormularioSalidaId(Long formularioSalidaId) {
		this.formularioSalidaId = formularioSalidaId;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajo#cierre}
	 */
	public LocalDateTime getCierre() {
		return cierre;
	}

	/**
	 * Set Value
	 * @param cierre {@link SmpaotOrdenTrabajo#cierre}
	 */
	public void setCierre(LocalDateTime cierre) {
		this.cierre = cierre;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajo#notas}
	 */
	public String getNotas() {
		return notas;
	}

	/**
	 * Set Value
	 * @param notas {@link SmpaotOrdenTrabajo#notas}
	 */
	public void setNotas(String notas) {
		this.notas = notas;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajo#alarma}
	 */
	public Boolean getAlarma() {
		return alarma;
	}

	/**
	 * Set Value
	 * @param alarma {@link SmpaotOrdenTrabajo#alarma}
	 */
	public void setAlarma(Boolean alarma) {
		this.alarma = alarma;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajo#subtotalRepuestos}
	 */
	public Double getSubtotalRepuestos() {
		return subtotalRepuestos;
	}

	/**
	 * Set Value
	 * @param subtotalRepuestos {@link SmpaotOrdenTrabajo#subtotalRepuestos}
	 */
	public void setSubtotalRepuestos(Double subtotalRepuestos) {
		this.subtotalRepuestos = subtotalRepuestos;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajo#subtotalServicios}
	 */
	public Double getSubtotalServicios() {
		return subtotalServicios;
	}

	/**
	 * Set Value
	 * @param subtotalServicios {@link SmpaotOrdenTrabajo#subtotalServicios}
	 */
	public void setSubtotalServicios(Double subtotalServicios) {
		this.subtotalServicios = subtotalServicios;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajo#totalCotizado}
	 */
	public Double getTotalCotizado() {
		return totalCotizado;
	}

	/**
	 * Set Value
	 * @param totalCotizado {@link SmpaotOrdenTrabajo#totalCotizado}
	 */
	public void setTotalCotizado(Double totalCotizado) {
		this.totalCotizado = totalCotizado;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajo#totalCerrado}
	 */
	public Double getTotalCerrado() {
		return totalCerrado;
	}

	/**
	 * Set Value
	 * @param totalCerrado {@link SmpaotOrdenTrabajo#totalCerrado}
	 */
	public void setTotalCerrado(Double totalCerrado) {
		this.totalCerrado = totalCerrado;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajo#facturaRepuestos}
	 */
	public String getFacturaRepuestos() {
		return facturaRepuestos;
	}

	/**
	 * Set Value
	 * @param facturaRepuestos {@link SmpaotOrdenTrabajo#facturaRepuestos}
	 */
	public void setFacturaRepuestos(String facturaRepuestos) {
		this.facturaRepuestos = facturaRepuestos;
	}

	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajo#facturaServicios}
	 */
	public String getFacturaServicios() {
		return facturaServicios;
	}

	/**
	 * Set Value
	 * @param facturaServicios {@link SmpaotOrdenTrabajo#facturaServicios}
	 */
	public void setFacturaServicios(String facturaServicios) {
		this.facturaServicios = facturaServicios;
	}

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:end: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
