package com.ospinternational.sm.smpa.api.data.pojo.reportes;

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

import java.util.List;

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
public class SuscripcionesData{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***
	
	private List<SuscripcionData> listaSuscripciones;

	@Override
	public String toString() {
		return "SuscripcionesData [listaSuscripciones=" + listaSuscripciones + "]";
	}

	public List<SuscripcionData> getListaSuscripciones() {
		return listaSuscripciones;
	}

	public void setListaSuscripciones(List<SuscripcionData> listaSuscripciones) {
		this.listaSuscripciones = listaSuscripciones;
	}
	
	

//*** SM-APPBUILDER:USER-CONTENT:END ***
}


