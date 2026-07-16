package com.ospinternational.sm.smpa.api.parameter.repuestos;

import com.ospinternational.sm.api.parameter.SmBaseParameter;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

import com.ospinternational.sm.api.data.list.SmPagination;

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Parametro de entrada para funcion BuscarRepuestoParameter 
 * @author OSP International
 *
 */
public class BuscarRepuestoParameter extends SmBaseParameter {


//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***
	
	/** Configuracion d euna pagina de una vista de tabla WEB {@link SmPagination} */
	private SmPagination pagination;
	
	private String filtro;
	
	private Long sistemaId;
	
	private Long subsistemaId;
	
	private Long marcaId;
	
	private Long serieId;

	/** Clase Vehiculo */
	private String clase;

	/** Combustible */
	private String tipoCombustible;	
	
	/** Categoria taller. para listas de repuestos */
	private Long categoriaTallerId;	
	

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("BuscarRepuestoParameter [pagination=").append(pagination).append(", filtro=").append(filtro)
				.append(", sistemaId=").append(sistemaId).append(", subsistemaId=").append(subsistemaId)
				.append(", marcaId=").append(marcaId).append(", serieId=").append(serieId)
				.append(", categoriaTallerId=").append(categoriaTallerId).append(", clase=").append(clase)
				.append(", tipoCombustible=").append(tipoCombustible).append("]");
		return builder.toString();
	}

	public Long getCategoriaTallerId() {
		return categoriaTallerId;
	}

	public void setCategoriaTallerId(Long categoriaTallerId) {
		this.categoriaTallerId = categoriaTallerId;
	}

	public SmPagination getPagination() {
		return pagination;
	}

	public void setPagination(SmPagination pagination) {
		this.pagination = pagination;
	}

	public String getFiltro() {
		return filtro;
	}

	public void setFiltro(String filtro) {
		this.filtro = filtro;
	}

	public Long getSistemaId() {
		return sistemaId;
	}

	public void setSistemaId(Long sistemaId) {
		this.sistemaId = sistemaId;
	}

	public Long getSubsistemaId() {
		return subsistemaId;
	}

	public void setSubsistemaId(Long subsistemaId) {
		this.subsistemaId = subsistemaId;
	}

	public Long getMarcaId() {
		return marcaId;
	}

	public void setMarcaId(Long marcaId) {
		this.marcaId = marcaId;
	}

	public Long getSerieId() {
		return serieId;
	}

	public void setSerieId(Long serieId) {
		this.serieId = serieId;
	}
	
	public String getTipoCombustible() {
		return tipoCombustible;
	}

	public void setTipoCombustible(String tipoCombustible) {
		this.tipoCombustible = tipoCombustible;
	}
	
	public String getClase() {
		return clase;
	}

	public void setClase(String clase) {
		this.clase = clase;
	}



//*** SM-APPBUILDER:USER-CONTENT:END ***

}
