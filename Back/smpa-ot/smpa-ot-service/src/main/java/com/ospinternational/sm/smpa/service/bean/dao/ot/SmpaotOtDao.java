package com.ospinternational.sm.smpa.service.bean.dao.ot;

import java.util.List;

import org.springframework.data.domain.Pageable;

import com.ospinternational.sm.api.data.list.FilterItem;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotOrdenTrabajo;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotEntidad;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotTaller;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotTipoMantenimiento;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotTrazabilidadOt;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotFormularioIngreso;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotFormularioSalida;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotRepuestosOt;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotServiciosOt;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotContrato;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotPresupuesto;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
public interface SmpaotOtDao {
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	/* **********************************************************************
	/* Metodos SmpaotOrdenTrabajo
	/* ******************************************************************* */

	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el filtro
	 * @param pageable permite paginacion de registros.
	 * @return lista de la entidad segun el filtro ingresado
	 */
	public List<SmpaotOrdenTrabajo> findEntriesOrdenTrabajo(List<FilterItem> filterList, Pageable pageable) throws SmException;
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el conteo.
	 * @return Entero que indica el conteo de la entidad segun los parametros del filtro ingresado
	 */
	public int countOrdenTrabajo(List<FilterItem> filterList) throws SmException;

	/* **********************************************************************
	/* Metodos SmpaotEntidad
	/* ******************************************************************* */

	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el filtro
	 * @param pageable permite paginacion de registros.
	 * @return lista de la entidad segun el filtro ingresado
	 */
	public List<SmpaotEntidad> findEntriesEntidad(List<FilterItem> filterList, Pageable pageable) throws SmException;
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el conteo.
	 * @return Entero que indica el conteo de la entidad segun los parametros del filtro ingresado
	 */
	public int countEntidad(List<FilterItem> filterList) throws SmException;

	/* **********************************************************************
	/* Metodos SmpaotTaller
	/* ******************************************************************* */

	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el filtro
	 * @param pageable permite paginacion de registros.
	 * @return lista de la entidad segun el filtro ingresado
	 */
	public List<SmpaotTaller> findEntriesTaller(List<FilterItem> filterList, Pageable pageable) throws SmException;
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el conteo.
	 * @return Entero que indica el conteo de la entidad segun los parametros del filtro ingresado
	 */
	public int countTaller(List<FilterItem> filterList) throws SmException;

	/* **********************************************************************
	/* Metodos SmpaotTipoMantenimiento
	/* ******************************************************************* */

	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el filtro
	 * @param pageable permite paginacion de registros.
	 * @return lista de la entidad segun el filtro ingresado
	 */
	public List<SmpaotTipoMantenimiento> findEntriesTipoMantenimiento(List<FilterItem> filterList, Pageable pageable) throws SmException;
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el conteo.
	 * @return Entero que indica el conteo de la entidad segun los parametros del filtro ingresado
	 */
	public int countTipoMantenimiento(List<FilterItem> filterList) throws SmException;

	/* **********************************************************************
	/* Metodos SmpaotTrazabilidadOt
	/* ******************************************************************* */

	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el filtro
	 * @param pageable permite paginacion de registros.
	 * @return lista de la entidad segun el filtro ingresado
	 */
	public List<SmpaotTrazabilidadOt> findEntriesTrazabilidadOt(List<FilterItem> filterList, Pageable pageable) throws SmException;
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el conteo.
	 * @return Entero que indica el conteo de la entidad segun los parametros del filtro ingresado
	 */
	public int countTrazabilidadOt(List<FilterItem> filterList) throws SmException;

	/* **********************************************************************
	/* Metodos SmpaotFormularioIngreso
	/* ******************************************************************* */

	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el filtro
	 * @param pageable permite paginacion de registros.
	 * @return lista de la entidad segun el filtro ingresado
	 */
	public List<SmpaotFormularioIngreso> findEntriesFormularioIngreso(List<FilterItem> filterList, Pageable pageable) throws SmException;
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el conteo.
	 * @return Entero que indica el conteo de la entidad segun los parametros del filtro ingresado
	 */
	public int countFormularioIngreso(List<FilterItem> filterList) throws SmException;

	/* **********************************************************************
	/* Metodos SmpaotFormularioSalida
	/* ******************************************************************* */

	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el filtro
	 * @param pageable permite paginacion de registros.
	 * @return lista de la entidad segun el filtro ingresado
	 */
	public List<SmpaotFormularioSalida> findEntriesFormularioSalida(List<FilterItem> filterList, Pageable pageable) throws SmException;
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el conteo.
	 * @return Entero que indica el conteo de la entidad segun los parametros del filtro ingresado
	 */
	public int countFormularioSalida(List<FilterItem> filterList) throws SmException;

	/* **********************************************************************
	/* Metodos SmpaotRepuestosOt
	/* ******************************************************************* */

	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el filtro
	 * @param pageable permite paginacion de registros.
	 * @return lista de la entidad segun el filtro ingresado
	 */
	public List<SmpaotRepuestosOt> findEntriesRepuestosOt(List<FilterItem> filterList, Pageable pageable) throws SmException;
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el conteo.
	 * @return Entero que indica el conteo de la entidad segun los parametros del filtro ingresado
	 */
	public int countRepuestosOt(List<FilterItem> filterList) throws SmException;

	/* **********************************************************************
	/* Metodos SmpaotServiciosOt
	/* ******************************************************************* */

	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el filtro
	 * @param pageable permite paginacion de registros.
	 * @return lista de la entidad segun el filtro ingresado
	 */
	public List<SmpaotServiciosOt> findEntriesServiciosOt(List<FilterItem> filterList, Pageable pageable) throws SmException;
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el conteo.
	 * @return Entero que indica el conteo de la entidad segun los parametros del filtro ingresado
	 */
	public int countServiciosOt(List<FilterItem> filterList) throws SmException;

	/* **********************************************************************
	/* Metodos SmpaotContrato
	/* ******************************************************************* */

	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el filtro
	 * @param pageable permite paginacion de registros.
	 * @return lista de la entidad segun el filtro ingresado
	 */
	public List<SmpaotContrato> findEntriesContrato(List<FilterItem> filterList, Pageable pageable) throws SmException;
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el conteo.
	 * @return Entero que indica el conteo de la entidad segun los parametros del filtro ingresado
	 */
	public int countContrato(List<FilterItem> filterList) throws SmException;

	/* **********************************************************************
	/* Metodos SmpaotPresupuesto
	/* ******************************************************************* */

	/**
	 * Realiza busquedas en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el filtro
	 * @param pageable permite paginacion de registros.
	 * @return lista de la entidad segun el filtro ingresado
	 */
	public List<SmpaotPresupuesto> findEntriesPresupuesto(List<FilterItem> filterList, Pageable pageable) throws SmException;
	/**
	 * Realiza el conteo de datos en base de datos para visualizacion. Usa como entrada un filtro compuesto
	 * @param filterList lista de los parametros por los que se va a hacer el conteo.
	 * @return Entero que indica el conteo de la entidad segun los parametros del filtro ingresado
	 */
	public int countPresupuesto(List<FilterItem> filterList) throws SmException;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:DaoEnd: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
}
