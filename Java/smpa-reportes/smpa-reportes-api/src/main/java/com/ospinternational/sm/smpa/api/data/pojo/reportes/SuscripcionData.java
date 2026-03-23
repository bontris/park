package com.ospinternational.sm.smpa.api.data.pojo.reportes;

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
public class SuscripcionData{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***
	
	private Long idTema;
	
	private String nombre;
	
	private Boolean activa;

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("SuscripcionData [idTema=").append(idTema).append(", nombre=").append(nombre).append(", activa=")
				.append(activa).append("]");
		return builder.toString();
	}
	
	

	public SuscripcionData() {
		super();
	}



	public SuscripcionData(Long idTema, String nombre, Boolean activa) {
		super();
		this.idTema = idTema;
		this.nombre = nombre;
		this.activa = activa;
	}



	public Long getIdTema() {
		return idTema;
	}

	public void setIdTema(Long idTema) {
		this.idTema = idTema;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Boolean getActiva() {
		return activa;
	}

	public void setActiva(Boolean activa) {
		this.activa = activa;
	}
	
	

//*** SM-APPBUILDER:USER-CONTENT:END ***
}


