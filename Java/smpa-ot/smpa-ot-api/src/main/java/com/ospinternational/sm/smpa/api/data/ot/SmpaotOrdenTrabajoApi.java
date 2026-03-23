package com.ospinternational.sm.smpa.api.data.ot;

import java.io.Serializable;
import java.time.LocalDateTime;
import com.ospinternational.sm.smpa.api.data.enums.ot.SmpaotPrioridadOtApi;

import com.ospinternational.sm.smpa.api.data.enums.ot.SmpaotEstadoOtApi;

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * POJO con mapea de la entidad OrdenTrabajo
 * @author OSP International
 *
 */
public class SmpaotOrdenTrabajoApi implements Serializable {

	private static final long serialVersionUID = 1L;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/** Placa Vehiculo de la orden de trabajo */
	private String placa;

	/** Alias del Vehiculo de la orden de trabajo */
	private String alias;

	/** Marca */
	private String marca;

	/** Serie */
	private String serie;

	/** Clase Vehiculo */
	private String claseVehiculo;

	/** Datos Extra Vehiculo */
	private String datosExtraVehiculo;

	/** Fecha Creación */
	private LocalDateTime creacion;

	/** Codigo del usuario que crea la OT */
	private String usuarioCreacion;

	/** Entidad u Organizacion */
	private SmpaotEntidadApi entidad;

	/** Prioridad d ela OT */
	private SmpaotPrioridadOtApi prioridad;

	/** Estado de la OT */
	private SmpaotEstadoOtApi estado;

	/** Descripción de la solicitud de la Orden de Trabajo */
	private String descripcion;

	/** Taller */
	private SmpaotTallerApi taller;

	/** Id Formulario Ingreso */
	private Long formularioIngresoId;

	/** Id Formulario Salida */
	private Long formularioSalidaId;

	/** Fecha Cierre */
	private LocalDateTime cierre;

	/** Notas posteriores a la ceracion de la OT */
	private String notas;

	/** Indica que la OT necesita atención. Por ejemplo. Esta demorando mas tiempo de lo esperado */
	private Boolean alarma;

	/** Subtotal Repuestos */
	private Double subtotalRepuestos;

	/** Subtotal Servicios */
	private Double subtotalServicios;

	/** Total Cotizado */
	private Double totalCotizado;

	/** Total Cerrado */
	private Double totalCerrado;

	/** Factura Repuestos */
	private String facturaRepuestos;

	/** Factura Servicios */
	private String facturaServicios;


	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajoApi#placa}
	 */
	public String getPlaca() {
		return placa;
	}

	/**
	 * Set Value
	 * @param placa {@link SmpaotOrdenTrabajoApi#placa}
	 */
	public void setPlaca(String placa) {
		this.placa = placa;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajoApi#alias}
	 */
	public String getAlias() {
		return alias;
	}

	/**
	 * Set Value
	 * @param alias {@link SmpaotOrdenTrabajoApi#alias}
	 */
	public void setAlias(String alias) {
		this.alias = alias;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajoApi#marca}
	 */
	public String getMarca() {
		return marca;
	}

	/**
	 * Set Value
	 * @param marca {@link SmpaotOrdenTrabajoApi#marca}
	 */
	public void setMarca(String marca) {
		this.marca = marca;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajoApi#serie}
	 */
	public String getSerie() {
		return serie;
	}

	/**
	 * Set Value
	 * @param serie {@link SmpaotOrdenTrabajoApi#serie}
	 */
	public void setSerie(String serie) {
		this.serie = serie;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajoApi#claseVehiculo}
	 */
	public String getClaseVehiculo() {
		return claseVehiculo;
	}

	/**
	 * Set Value
	 * @param claseVehiculo {@link SmpaotOrdenTrabajoApi#claseVehiculo}
	 */
	public void setClaseVehiculo(String claseVehiculo) {
		this.claseVehiculo = claseVehiculo;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajoApi#datosExtraVehiculo}
	 */
	public String getDatosExtraVehiculo() {
		return datosExtraVehiculo;
	}

	/**
	 * Set Value
	 * @param datosExtraVehiculo {@link SmpaotOrdenTrabajoApi#datosExtraVehiculo}
	 */
	public void setDatosExtraVehiculo(String datosExtraVehiculo) {
		this.datosExtraVehiculo = datosExtraVehiculo;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajoApi#creacion}
	 */
	public LocalDateTime getCreacion() {
		return creacion;
	}

	/**
	 * Set Value
	 * @param creacion {@link SmpaotOrdenTrabajoApi#creacion}
	 */
	public void setCreacion(LocalDateTime creacion) {
		this.creacion = creacion;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajoApi#usuarioCreacion}
	 */
	public String getUsuarioCreacion() {
		return usuarioCreacion;
	}

	/**
	 * Set Value
	 * @param usuarioCreacion {@link SmpaotOrdenTrabajoApi#usuarioCreacion}
	 */
	public void setUsuarioCreacion(String usuarioCreacion) {
		this.usuarioCreacion = usuarioCreacion;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajoApi#entidad}
	 */
	public SmpaotEntidadApi getEntidad() {
		return entidad;
	}

	/**
	 * Set Value
	 * @param entidad {@link SmpaotOrdenTrabajoApi#entidad}
	 */
	public void setEntidad(SmpaotEntidadApi entidad) {
		this.entidad = entidad;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajoApi#prioridad}
	 */
	public SmpaotPrioridadOtApi getPrioridad() {
		return prioridad;
	}

	/**
	 * Set Value
	 * @param prioridad {@link SmpaotOrdenTrabajoApi#prioridad}
	 */
	public void setPrioridad(SmpaotPrioridadOtApi prioridad) {
		this.prioridad = prioridad;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajoApi#estado}
	 */
	public SmpaotEstadoOtApi getEstado() {
		return estado;
	}

	/**
	 * Set Value
	 * @param estado {@link SmpaotOrdenTrabajoApi#estado}
	 */
	public void setEstado(SmpaotEstadoOtApi estado) {
		this.estado = estado;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajoApi#descripcion}
	 */
	public String getDescripcion() {
		return descripcion;
	}

	/**
	 * Set Value
	 * @param descripcion {@link SmpaotOrdenTrabajoApi#descripcion}
	 */
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajoApi#taller}
	 */
	public SmpaotTallerApi getTaller() {
		return taller;
	}

	/**
	 * Set Value
	 * @param taller {@link SmpaotOrdenTrabajoApi#taller}
	 */
	public void setTaller(SmpaotTallerApi taller) {
		this.taller = taller;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajoApi#formularioIngresoId}
	 */
	public Long getFormularioIngresoId() {
		return formularioIngresoId;
	}

	/**
	 * Set Value
	 * @param formularioIngresoId {@link SmpaotOrdenTrabajoApi#formularioIngresoId}
	 */
	public void setFormularioIngresoId(Long formularioIngresoId) {
		this.formularioIngresoId = formularioIngresoId;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajoApi#formularioSalidaId}
	 */
	public Long getFormularioSalidaId() {
		return formularioSalidaId;
	}

	/**
	 * Set Value
	 * @param formularioSalidaId {@link SmpaotOrdenTrabajoApi#formularioSalidaId}
	 */
	public void setFormularioSalidaId(Long formularioSalidaId) {
		this.formularioSalidaId = formularioSalidaId;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajoApi#cierre}
	 */
	public LocalDateTime getCierre() {
		return cierre;
	}

	/**
	 * Set Value
	 * @param cierre {@link SmpaotOrdenTrabajoApi#cierre}
	 */
	public void setCierre(LocalDateTime cierre) {
		this.cierre = cierre;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajoApi#notas}
	 */
	public String getNotas() {
		return notas;
	}

	/**
	 * Set Value
	 * @param notas {@link SmpaotOrdenTrabajoApi#notas}
	 */
	public void setNotas(String notas) {
		this.notas = notas;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajoApi#alarma}
	 */
	public Boolean getAlarma() {
		return alarma;
	}

	/**
	 * Set Value
	 * @param alarma {@link SmpaotOrdenTrabajoApi#alarma}
	 */
	public void setAlarma(Boolean alarma) {
		this.alarma = alarma;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajoApi#subtotalRepuestos}
	 */
	public Double getSubtotalRepuestos() {
		return subtotalRepuestos;
	}

	/**
	 * Set Value
	 * @param subtotalRepuestos {@link SmpaotOrdenTrabajoApi#subtotalRepuestos}
	 */
	public void setSubtotalRepuestos(Double subtotalRepuestos) {
		this.subtotalRepuestos = subtotalRepuestos;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajoApi#subtotalServicios}
	 */
	public Double getSubtotalServicios() {
		return subtotalServicios;
	}

	/**
	 * Set Value
	 * @param subtotalServicios {@link SmpaotOrdenTrabajoApi#subtotalServicios}
	 */
	public void setSubtotalServicios(Double subtotalServicios) {
		this.subtotalServicios = subtotalServicios;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajoApi#totalCotizado}
	 */
	public Double getTotalCotizado() {
		return totalCotizado;
	}

	/**
	 * Set Value
	 * @param totalCotizado {@link SmpaotOrdenTrabajoApi#totalCotizado}
	 */
	public void setTotalCotizado(Double totalCotizado) {
		this.totalCotizado = totalCotizado;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajoApi#totalCerrado}
	 */
	public Double getTotalCerrado() {
		return totalCerrado;
	}

	/**
	 * Set Value
	 * @param totalCerrado {@link SmpaotOrdenTrabajoApi#totalCerrado}
	 */
	public void setTotalCerrado(Double totalCerrado) {
		this.totalCerrado = totalCerrado;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajoApi#facturaRepuestos}
	 */
	public String getFacturaRepuestos() {
		return facturaRepuestos;
	}

	/**
	 * Set Value
	 * @param facturaRepuestos {@link SmpaotOrdenTrabajoApi#facturaRepuestos}
	 */
	public void setFacturaRepuestos(String facturaRepuestos) {
		this.facturaRepuestos = facturaRepuestos;
	}
	/**
	 * Get Value
	 * @return {@link SmpaotOrdenTrabajoApi#facturaServicios}
	 */
	public String getFacturaServicios() {
		return facturaServicios;
	}

	/**
	 * Set Value
	 * @param facturaServicios {@link SmpaotOrdenTrabajoApi#facturaServicios}
	 */
	public void setFacturaServicios(String facturaServicios) {
		this.facturaServicios = facturaServicios;
	}

	/*
	 * ********************************************************************************************
	 * Codigo comun
	 * ********************************************************************************************
	 */
	 
	 
	/** Id en DB del registro */
	private Long id;

	/** Indica si el registro puede ser eliminado. No es parte de la entidad. Es calculado por el service */
	private Boolean canDelete;


	/**
	 * @return {@link SmpaotOrdenTrabajoApi#id}
	 */
	public Long getId() {
		return id;
	}



	/**
	 * @param id {@link SmpaotOrdenTrabajoApi#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * @return {@link SmpaotOrdenTrabajoApi#canDelete}
	 */
	public Boolean getCanDelete() {
		return canDelete;
	}



	/**
	 * @param canDelete {@link SmpaotOrdenTrabajoApi#canDelete}
	 */
	public void setCanDelete(Boolean canDelete) {
		this.canDelete = canDelete;
	}

	/*
	 * ********************************************************************************************
	 * 
	 * ********************************************************************************************
	 */	
	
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
		SmpaotOrdenTrabajoApi other = (SmpaotOrdenTrabajoApi) obj;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		return true;
	}	

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("OrdenTrabajoApi [id=").append(id)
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

}
