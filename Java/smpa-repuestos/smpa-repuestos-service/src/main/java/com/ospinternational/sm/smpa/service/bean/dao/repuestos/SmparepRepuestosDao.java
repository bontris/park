package com.ospinternational.sm.smpa.service.bean.dao.repuestos;

import java.util.List;

import org.springframework.data.domain.Pageable;

import com.ospinternational.sm.api.data.list.FilterItem;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepSistema;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepSubsistema;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepTipoRepuesto;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepCategoriaTaller;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepMarca;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepSerie;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepTipoVehiculo;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepRepuesto;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepRepuestosPorTipoVehiculo;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepServicio;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepServiciosPorTipoVehiculo;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
public interface SmparepRepuestosDao {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	/* **********************************************************************
	/* Metodos SmparepSistema
	/* ******************************************************************* */

	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el filtro
	 * @param pageable permite paginacion de registros.
	 * @return lista de la entidad segun el filtro ingresado
	 */
	public List<SmparepSistema> findEntriesSistema(List<FilterItem> filterList, Pageable pageable) throws SmException;
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el conteo.
	 * @return Entero que indica el conteo de la entidad segun los parametros del filtro ingresado
	 */
	public int countSistema(List<FilterItem> filterList) throws SmException;

	/* **********************************************************************
	/* Metodos SmparepSubsistema
	/* ******************************************************************* */

	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el filtro
	 * @param pageable permite paginacion de registros.
	 * @return lista de la entidad segun el filtro ingresado
	 */
	public List<SmparepSubsistema> findEntriesSubsistema(List<FilterItem> filterList, Pageable pageable) throws SmException;
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el conteo.
	 * @return Entero que indica el conteo de la entidad segun los parametros del filtro ingresado
	 */
	public int countSubsistema(List<FilterItem> filterList) throws SmException;

	/* **********************************************************************
	/* Metodos SmparepTipoRepuesto
	/* ******************************************************************* */

	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el filtro
	 * @param pageable permite paginacion de registros.
	 * @return lista de la entidad segun el filtro ingresado
	 */
	public List<SmparepTipoRepuesto> findEntriesTipoRepuesto(List<FilterItem> filterList, Pageable pageable) throws SmException;
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el conteo.
	 * @return Entero que indica el conteo de la entidad segun los parametros del filtro ingresado
	 */
	public int countTipoRepuesto(List<FilterItem> filterList) throws SmException;

	/* **********************************************************************
	/* Metodos SmparepCategoriaTaller
	/* ******************************************************************* */

	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el filtro
	 * @param pageable permite paginacion de registros.
	 * @return lista de la entidad segun el filtro ingresado
	 */
	public List<SmparepCategoriaTaller> findEntriesCategoriaTaller(List<FilterItem> filterList, Pageable pageable) throws SmException;
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el conteo.
	 * @return Entero que indica el conteo de la entidad segun los parametros del filtro ingresado
	 */
	public int countCategoriaTaller(List<FilterItem> filterList) throws SmException;

	/* **********************************************************************
	/* Metodos SmparepMarca
	/* ******************************************************************* */

	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el filtro
	 * @param pageable permite paginacion de registros.
	 * @return lista de la entidad segun el filtro ingresado
	 */
	public List<SmparepMarca> findEntriesMarca(List<FilterItem> filterList, Pageable pageable) throws SmException;
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el conteo.
	 * @return Entero que indica el conteo de la entidad segun los parametros del filtro ingresado
	 */
	public int countMarca(List<FilterItem> filterList) throws SmException;

	/* **********************************************************************
	/* Metodos SmparepSerie
	/* ******************************************************************* */

	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el filtro
	 * @param pageable permite paginacion de registros.
	 * @return lista de la entidad segun el filtro ingresado
	 */
	public List<SmparepSerie> findEntriesSerie(List<FilterItem> filterList, Pageable pageable) throws SmException;
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el conteo.
	 * @return Entero que indica el conteo de la entidad segun los parametros del filtro ingresado
	 */
	public int countSerie(List<FilterItem> filterList) throws SmException;

	/* **********************************************************************
	/* Metodos SmparepTipoVehiculo
	/* ******************************************************************* */

	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el filtro
	 * @param pageable permite paginacion de registros.
	 * @return lista de la entidad segun el filtro ingresado
	 */
	public List<SmparepTipoVehiculo> findEntriesTipoVehiculo(List<FilterItem> filterList, Pageable pageable) throws SmException;
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el conteo.
	 * @return Entero que indica el conteo de la entidad segun los parametros del filtro ingresado
	 */
	public int countTipoVehiculo(List<FilterItem> filterList) throws SmException;

	/* **********************************************************************
	/* Metodos SmparepRepuesto
	/* ******************************************************************* */

	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el filtro
	 * @param pageable permite paginacion de registros.
	 * @return lista de la entidad segun el filtro ingresado
	 */
	public List<SmparepRepuesto> findEntriesRepuesto(List<FilterItem> filterList, Pageable pageable) throws SmException;
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el conteo.
	 * @return Entero que indica el conteo de la entidad segun los parametros del filtro ingresado
	 */
	public int countRepuesto(List<FilterItem> filterList) throws SmException;

	/* **********************************************************************
	/* Metodos SmparepRepuestosPorTipoVehiculo
	/* ******************************************************************* */

	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el filtro
	 * @param pageable permite paginacion de registros.
	 * @return lista de la entidad segun el filtro ingresado
	 */
	public List<SmparepRepuestosPorTipoVehiculo> findEntriesRepuestosPorTipoVehiculo(List<FilterItem> filterList, Pageable pageable) throws SmException;
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el conteo.
	 * @return Entero que indica el conteo de la entidad segun los parametros del filtro ingresado
	 */
	public int countRepuestosPorTipoVehiculo(List<FilterItem> filterList) throws SmException;

	/* **********************************************************************
	/* Metodos SmparepServicio
	/* ******************************************************************* */

	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el filtro
	 * @param pageable permite paginacion de registros.
	 * @return lista de la entidad segun el filtro ingresado
	 */
	public List<SmparepServicio> findEntriesServicio(List<FilterItem> filterList, Pageable pageable) throws SmException;
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el conteo.
	 * @return Entero que indica el conteo de la entidad segun los parametros del filtro ingresado
	 */
	public int countServicio(List<FilterItem> filterList) throws SmException;

	/* **********************************************************************
	/* Metodos SmparepServiciosPorTipoVehiculo
	/* ******************************************************************* */

	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el filtro
	 * @param pageable permite paginacion de registros.
	 * @return lista de la entidad segun el filtro ingresado
	 */
	public List<SmparepServiciosPorTipoVehiculo> findEntriesServiciosPorTipoVehiculo(List<FilterItem> filterList, Pageable pageable) throws SmException;
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el conteo.
	 * @return Entero que indica el conteo de la entidad segun los parametros del filtro ingresado
	 */
	public int countServiciosPorTipoVehiculo(List<FilterItem> filterList) throws SmException;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:DaoEnd: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
