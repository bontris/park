package com.ospinternational.sm.smpa.api.data.repuestos;

import java.io.Serializable;
import com.ospinternational.sm.smpa.api.data.enums.repuestos.SmparepUnidadesApi;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * POJO con mapea de la entidad Repuesto
 * @author OSP International
 *
 */
public class SmparepRepuestoApi implements Serializable {

	private static final long serialVersionUID = 1L;
	
	/** Id en DB del registro */
	private Long id;

	/** Indica si el registro puede ser eliminado. No es parte de la entidad. Es calculado por el service */
	private Boolean canDelete;	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/** Codigo Unico */
	private String codigo;

	/** Nombre */
	private String nombre;

	/** Sistema */
	private SmparepSistemaApi sistema;

	/** Subsistema */
	private SmparepSubsistemaApi subsistema;

	/** Tipo Respuesta */
	private SmparepTipoRepuestoApi tipo;

	/** Relaciona repuesto a un taller determinado */
	private SmparepCategoriaTallerApi categoriaTaller;

	/** Tipo Unidad */
	private SmparepUnidadesApi unidad;

	/** Precio Unidad */
	private Double precioUnidad;

	/** Porcentaje IVA */
	private Double porcentajeIva;

	/** Dias garantia */
	private Integer periodoGarantia;

	/** Notas */
	private String notas;

	/** Aprobado */
	private Boolean aprobado;


	/**
	 * Get Value
	 * @return {@link SmparepRepuestoApi#codigo}
	 */
	public String getCodigo() {
		return codigo;
	}

	/**
	 * Set Value
	 * @param codigo {@link SmparepRepuestoApi#codigo}
	 */
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	/**
	 * Get Value
	 * @return {@link SmparepRepuestoApi#nombre}
	 */
	public String getNombre() {
		return nombre;
	}

	/**
	 * Set Value
	 * @param nombre {@link SmparepRepuestoApi#nombre}
	 */
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	/**
	 * Get Value
	 * @return {@link SmparepRepuestoApi#sistema}
	 */
	public SmparepSistemaApi getSistema() {
		return sistema;
	}

	/**
	 * Set Value
	 * @param sistema {@link SmparepRepuestoApi#sistema}
	 */
	public void setSistema(SmparepSistemaApi sistema) {
		this.sistema = sistema;
	}
	/**
	 * Get Value
	 * @return {@link SmparepRepuestoApi#subsistema}
	 */
	public SmparepSubsistemaApi getSubsistema() {
		return subsistema;
	}

	/**
	 * Set Value
	 * @param subsistema {@link SmparepRepuestoApi#subsistema}
	 */
	public void setSubsistema(SmparepSubsistemaApi subsistema) {
		this.subsistema = subsistema;
	}
	/**
	 * Get Value
	 * @return {@link SmparepRepuestoApi#tipo}
	 */
	public SmparepTipoRepuestoApi getTipo() {
		return tipo;
	}

	/**
	 * Set Value
	 * @param tipo {@link SmparepRepuestoApi#tipo}
	 */
	public void setTipo(SmparepTipoRepuestoApi tipo) {
		this.tipo = tipo;
	}
	/**
	 * Get Value
	 * @return {@link SmparepRepuestoApi#categoriaTaller}
	 */
	public SmparepCategoriaTallerApi getCategoriaTaller() {
		return categoriaTaller;
	}

	/**
	 * Set Value
	 * @param categoriaTaller {@link SmparepRepuestoApi#categoriaTaller}
	 */
	public void setCategoriaTaller(SmparepCategoriaTallerApi categoriaTaller) {
		this.categoriaTaller = categoriaTaller;
	}
	/**
	 * Get Value
	 * @return {@link SmparepRepuestoApi#unidad}
	 */
	public SmparepUnidadesApi getUnidad() {
		return unidad;
	}

	/**
	 * Set Value
	 * @param unidad {@link SmparepRepuestoApi#unidad}
	 */
	public void setUnidad(SmparepUnidadesApi unidad) {
		this.unidad = unidad;
	}
	/**
	 * Get Value
	 * @return {@link SmparepRepuestoApi#precioUnidad}
	 */
	public Double getPrecioUnidad() {
		return precioUnidad;
	}

	/**
	 * Set Value
	 * @param precioUnidad {@link SmparepRepuestoApi#precioUnidad}
	 */
	public void setPrecioUnidad(Double precioUnidad) {
		this.precioUnidad = precioUnidad;
	}
	/**
	 * Get Value
	 * @return {@link SmparepRepuestoApi#porcentajeIva}
	 */
	public Double getPorcentajeIva() {
		return porcentajeIva;
	}

	/**
	 * Set Value
	 * @param porcentajeIva {@link SmparepRepuestoApi#porcentajeIva}
	 */
	public void setPorcentajeIva(Double porcentajeIva) {
		this.porcentajeIva = porcentajeIva;
	}
	/**
	 * Get Value
	 * @return {@link SmparepRepuestoApi#periodoGarantia}
	 */
	public Integer getPeriodoGarantia() {
		return periodoGarantia;
	}

	/**
	 * Set Value
	 * @param periodoGarantia {@link SmparepRepuestoApi#periodoGarantia}
	 */
	public void setPeriodoGarantia(Integer periodoGarantia) {
		this.periodoGarantia = periodoGarantia;
	}
	/**
	 * Get Value
	 * @return {@link SmparepRepuestoApi#notas}
	 */
	public String getNotas() {
		return notas;
	}

	/**
	 * Set Value
	 * @param notas {@link SmparepRepuestoApi#notas}
	 */
	public void setNotas(String notas) {
		this.notas = notas;
	}
	/**
	 * Get Value
	 * @return {@link SmparepRepuestoApi#aprobado}
	 */
	public Boolean getAprobado() {
		return aprobado;
	}

	/**
	 * Set Value
	 * @param aprobado {@link SmparepRepuestoApi#aprobado}
	 */
	public void setAprobado(Boolean aprobado) {
		this.aprobado = aprobado;
	}

	/*
	 * ********************************************************************************************
	 * Codigo comun
	 * ********************************************************************************************
	 */


	/**
	 * @return {@link SmparepRepuestoApi#id}
	 */
	public Long getId() {
		return id;
	}



	/**
	 * @param id {@link SmparepRepuestoApi#id}
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * @return {@link SmparepRepuestoApi#canDelete}
	 */
	public Boolean getCanDelete() {
		return canDelete;
	}



	/**
	 * @param canDelete {@link SmparepRepuestoApi#canDelete}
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
		SmparepRepuestoApi other = (SmparepRepuestoApi) obj;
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
		builder.append("RepuestoApi [id=").append(id)
		.append(", aprobado=").append(aprobado)
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:toString: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
		.append("]");
		return builder.toString();
	}

}
