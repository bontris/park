package com.ospinternational.sm.smpa.service.bean.dao.entidades;

import java.util.List;

import org.springframework.data.domain.Pageable;

import com.ospinternational.sm.api.data.list.FilterItem;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.smpa.service.domain.entidades.SmpaentEntidad;
import com.ospinternational.sm.smpa.service.domain.entidades.SmpaentVehiculo;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
public interface SmpaentEntidadesDao {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	/* **********************************************************************
	/* Metodos SmpaentEntidad
	/* ******************************************************************* */

	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el filtro
	 * @param pageable permite paginacion de registros.
	 * @return lista de la entidad segun el filtro ingresado
	 */
	public List<SmpaentEntidad> findEntriesEntidad(List<FilterItem> filterList, Pageable pageable) throws SmException;
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el conteo.
	 * @return Entero que indica el conteo de la entidad segun los parametros del filtro ingresado
	 */
	public int countEntidad(List<FilterItem> filterList) throws SmException;

	/* **********************************************************************
	/* Metodos SmpaentVehiculo
	/* ******************************************************************* */

	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el filtro
	 * @param pageable permite paginacion de registros.
	 * @return lista de la entidad segun el filtro ingresado
	 */
	public List<SmpaentVehiculo> findEntriesVehiculo(List<FilterItem> filterList, Pageable pageable) throws SmException;
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el conteo.
	 * @return Entero que indica el conteo de la entidad segun los parametros del filtro ingresado
	 */
	public int countVehiculo(List<FilterItem> filterList) throws SmException;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:DaoEnd: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
