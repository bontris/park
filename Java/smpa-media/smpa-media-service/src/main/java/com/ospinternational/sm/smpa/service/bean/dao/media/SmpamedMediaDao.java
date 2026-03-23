package com.ospinternational.sm.smpa.service.bean.dao.media;

import java.util.List;

import org.springframework.data.domain.Pageable;

import com.ospinternational.sm.api.data.list.FilterItem;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.smpa.service.domain.media.SmpamedArchivo;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
public interface SmpamedMediaDao {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	/* **********************************************************************
	/* Metodos SmpamedArchivo
	/* ******************************************************************* */

	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el filtro
	 * @param pageable permite paginacion de registros.
	 * @return lista de la entidad segun el filtro ingresado
	 */
	public List<SmpamedArchivo> findEntriesArchivo(List<FilterItem> filterList, Pageable pageable) throws SmException;
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el conteo.
	 * @return Entero que indica el conteo de la entidad segun los parametros del filtro ingresado
	 */
	public int countArchivo(List<FilterItem> filterList) throws SmException;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:DaoEnd: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
