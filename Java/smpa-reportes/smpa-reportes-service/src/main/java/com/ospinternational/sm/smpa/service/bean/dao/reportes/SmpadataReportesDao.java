package com.ospinternational.sm.smpa.service.bean.dao.reportes;

import java.util.List;

import org.springframework.data.domain.Pageable;

import com.ospinternational.sm.api.data.list.FilterItem;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataTema;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataSuscripcionTema;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataMensaje;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataNotificacion;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataReportes;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
public interface SmpadataReportesDao {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	/* **********************************************************************
	/* Metodos SmpadataTema
	/* ******************************************************************* */

	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el filtro
	 * @param pageable permite paginacion de registros.
	 * @return lista de la entidad segun el filtro ingresado
	 */
	public List<SmpadataTema> findEntriesTema(List<FilterItem> filterList, Pageable pageable) throws SmException;
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el conteo.
	 * @return Entero que indica el conteo de la entidad segun los parametros del filtro ingresado
	 */
	public int countTema(List<FilterItem> filterList) throws SmException;

	/* **********************************************************************
	/* Metodos SmpadataSuscripcionTema
	/* ******************************************************************* */

	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el filtro
	 * @param pageable permite paginacion de registros.
	 * @return lista de la entidad segun el filtro ingresado
	 */
	public List<SmpadataSuscripcionTema> findEntriesSuscripcionTema(List<FilterItem> filterList, Pageable pageable) throws SmException;
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el conteo.
	 * @return Entero que indica el conteo de la entidad segun los parametros del filtro ingresado
	 */
	public int countSuscripcionTema(List<FilterItem> filterList) throws SmException;

	/* **********************************************************************
	/* Metodos SmpadataMensaje
	/* ******************************************************************* */

	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el filtro
	 * @param pageable permite paginacion de registros.
	 * @return lista de la entidad segun el filtro ingresado
	 */
	public List<SmpadataMensaje> findEntriesMensaje(List<FilterItem> filterList, Pageable pageable) throws SmException;
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el conteo.
	 * @return Entero que indica el conteo de la entidad segun los parametros del filtro ingresado
	 */
	public int countMensaje(List<FilterItem> filterList) throws SmException;

	/* **********************************************************************
	/* Metodos SmpadataNotificacion
	/* ******************************************************************* */

	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el filtro
	 * @param pageable permite paginacion de registros.
	 * @return lista de la entidad segun el filtro ingresado
	 */
	public List<SmpadataNotificacion> findEntriesNotificacion(List<FilterItem> filterList, Pageable pageable) throws SmException;
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el conteo.
	 * @return Entero que indica el conteo de la entidad segun los parametros del filtro ingresado
	 */
	public int countNotificacion(List<FilterItem> filterList) throws SmException;

	/* **********************************************************************
	/* Metodos SmpadataReportes
	/* ******************************************************************* */

	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el filtro
	 * @param pageable permite paginacion de registros.
	 * @return lista de la entidad segun el filtro ingresado
	 */
	public List<SmpadataReportes> findEntriesReportes(List<FilterItem> filterList, Pageable pageable) throws SmException;
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el conteo.
	 * @return Entero que indica el conteo de la entidad segun los parametros del filtro ingresado
	 */
	public int countReportes(List<FilterItem> filterList) throws SmException;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:DaoEnd: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
