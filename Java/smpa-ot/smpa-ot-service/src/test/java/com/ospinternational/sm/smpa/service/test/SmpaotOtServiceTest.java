package com.ospinternational.sm.smpa.service.test;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.annotation.Rollback;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.beans.factory.annotation.Autowired;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import org.junit.runner.RunWith;
import org.junit.Test;
import org.junit.Before;
import org.junit.Assert;
import java.util.List;
import java.util.Arrays;
import java.util.ArrayList;
import java.time.LocalDateTime;
import java.time.LocalDate;
import com.ospinternational.sm.util.date.DateTimeUtils;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotTrazabilidadOt;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotTipoMantenimiento;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotTaller;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotServiciosOt;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotRepuestosOt;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotPresupuesto;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotOrdenTrabajo;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotFormularioSalida;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotFormularioIngreso;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotEntidad;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotContrato;
import com.ospinternational.sm.smpa.service.domain.enums.ot.SmpaotPrioridadOt;
import com.ospinternational.sm.smpa.service.domain.enums.ot.SmpaotEstadoPresupuesto;
import com.ospinternational.sm.smpa.service.domain.enums.ot.SmpaotEstadoOt;
import com.ospinternational.sm.smpa.service.domain.enums.ot.SmpaotCategoriaPresupuesto;
import com.ospinternational.sm.smpa.service.bean.ot.OtService;
import com.ospinternational.sm.smpa.api.parameter.ot.SmpaotTallerCreateParameter;
import com.ospinternational.sm.smpa.api.parameter.ot.SmpaotEntidadCreateParameter;
import com.ospinternational.sm.smpa.api.defaults.enums.ot.FilterOtApi;
import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionWithoutValues;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionStringEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionNumberEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionEnumTypeEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionEntityEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil.FilterConditionBooleanEnum;
import com.ospinternational.sm.api.util.FindEntriesUtil;
import com.ospinternational.sm.api.data.list.FilterItem;


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

import java.time.LocalDateTime;
import java.time.LocalDate;
import com.ospinternational.sm.smpa.service.domain.enums.ot.SmpaotCategoriaPresupuesto;
import com.ospinternational.sm.smpa.service.domain.enums.ot.SmpaotEstadoOt;
import com.ospinternational.sm.smpa.service.domain.enums.ot.SmpaotEstadoPresupuesto;
import com.ospinternational.sm.smpa.service.domain.enums.ot.SmpaotPrioridadOt;

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Pruebas Unitarias
 * @author OSP International
 *
 */
@RunWith(SpringJUnit4ClassRunner.class)
@EnableAsync
@ContextConfiguration(classes={SmpaotOtTestConfig.class})
@Rollback(true) //Si true no guarda datos en db
public class SmpaotOtServiceTest 
{

	private final transient Logger logger = LoggerFactory.getLogger(getClass());
	
	@Autowired
	private OtService otService;
	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:attributes: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	/**
	 * Configuracion antes de cualquier TEST
	 */
	@Before
	public void before(){
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:beforeMethod: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	}

	@Test
	@Transactional
	@Rollback(true)
	public void crudOrdenTrabajoTest() {
		if(logger.isDebugEnabled())logger.debug("crudOrdenTrabajoTest:");
		
		SmpaotOrdenTrabajo ordenTrabajo1 = new SmpaotOrdenTrabajo();
		SmpaotOrdenTrabajo ordenTrabajo2 = new SmpaotOrdenTrabajo();
		
		//*********************************
		//Pruebas CRUD basico
		//*********************************		
		try {
			String placa=null;
			String codigoUnico=null;
			String alias=null;
			String marca=null;
			String serie=null;
			String claseVehiculo=null;
			String datosExtraVehiculo=null;
			SmpaotTipoMantenimiento tipoMantenimiento=null;
			Long tipoMantenimientoId=null;
			LocalDateTime creacion=null;
			String usuarioCreacion=null;
			SmpaotEntidad entidad=null;
			Long entidadId=null;
			SmpaotPrioridadOt prioridad=null;
			SmpaotEstadoOt estado=null;
			String descripcion=null;
			SmpaotTaller taller=null;
			Long tallerId=null;
			SmpaotContrato contrato=null;
			Long contratoId=null;
			Long formularioIngresoId=null;
			Long formularioSalidaId=null;
			LocalDateTime cierre=null;
			String notas=null;
			Boolean alarma=null;
			Double subtotalRepuestos=null;
			Double subtotalServicios=null;
			Double totalCotizado=null;
			Double totalCerrado=null;
			Double totalSumadoAPresupuesto=null;
			Double totalSumadoAPresupuestoCerrado=null;
			String facturaRepuestos=null;
			String facturaServicios=null;
			Integer reincidente=null;
			LocalDateTime fechaAnsEstado=null;
			LocalDateTime fechaAnsCancelacion=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_OrdenTrabajo: ***

			placa="ABC123";

//*** SM-APPBUILDER:USER-CONTENT:END ***
			ordenTrabajo1.setPlaca(placa);
			ordenTrabajo1.setCodigoUnico(codigoUnico);
			ordenTrabajo1.setAlias(alias);
			ordenTrabajo1.setMarca(marca);
			ordenTrabajo1.setSerie(serie);
			ordenTrabajo1.setClaseVehiculo(claseVehiculo);
			ordenTrabajo1.setDatosExtraVehiculo(datosExtraVehiculo);
			ordenTrabajo1.setTipoMantenimiento(tipoMantenimiento);
			ordenTrabajo1.setTipoMantenimientoId(tipoMantenimientoId);
			ordenTrabajo1.setCreacion(creacion);
			ordenTrabajo1.setUsuarioCreacion(usuarioCreacion);
			ordenTrabajo1.setEntidad(entidad);
			ordenTrabajo1.setEntidadId(entidadId);
			ordenTrabajo1.setPrioridad(prioridad);
			ordenTrabajo1.setEstado(estado);
			ordenTrabajo1.setDescripcion(descripcion);
			ordenTrabajo1.setTaller(taller);
			ordenTrabajo1.setTallerId(tallerId);
			ordenTrabajo1.setContrato(contrato);
			ordenTrabajo1.setContratoId(contratoId);
			ordenTrabajo1.setFormularioIngresoId(formularioIngresoId);
			ordenTrabajo1.setFormularioSalidaId(formularioSalidaId);
			ordenTrabajo1.setCierre(cierre);
			ordenTrabajo1.setNotas(notas);
			ordenTrabajo1.setAlarma(alarma);
			ordenTrabajo1.setSubtotalRepuestos(subtotalRepuestos);
			ordenTrabajo1.setSubtotalServicios(subtotalServicios);
			ordenTrabajo1.setTotalCotizado(totalCotizado);
			ordenTrabajo1.setTotalCerrado(totalCerrado);
			ordenTrabajo1.setTotalSumadoAPresupuesto(totalSumadoAPresupuesto);
			ordenTrabajo1.setTotalSumadoAPresupuestoCerrado(totalSumadoAPresupuestoCerrado);
			ordenTrabajo1.setFacturaRepuestos(facturaRepuestos);
			ordenTrabajo1.setFacturaServicios(facturaServicios);
			ordenTrabajo1.setReincidente(reincidente);
			ordenTrabajo1.setFechaAnsEstado(fechaAnsEstado);
			ordenTrabajo1.setFechaAnsCancelacion(fechaAnsCancelacion);

			ordenTrabajo2.setPlaca(placa);
			ordenTrabajo2.setCodigoUnico(codigoUnico);
			ordenTrabajo2.setAlias(alias);
			ordenTrabajo2.setMarca(marca);
			ordenTrabajo2.setSerie(serie);
			ordenTrabajo2.setClaseVehiculo(claseVehiculo);
			ordenTrabajo2.setDatosExtraVehiculo(datosExtraVehiculo);
			ordenTrabajo2.setTipoMantenimiento(tipoMantenimiento);
			ordenTrabajo2.setTipoMantenimientoId(tipoMantenimientoId);
			ordenTrabajo2.setCreacion(creacion);
			ordenTrabajo2.setUsuarioCreacion(usuarioCreacion);
			ordenTrabajo2.setEntidad(entidad);
			ordenTrabajo2.setEntidadId(entidadId);
			ordenTrabajo2.setPrioridad(prioridad);
			ordenTrabajo2.setEstado(estado);
			ordenTrabajo2.setDescripcion(descripcion);
			ordenTrabajo2.setTaller(taller);
			ordenTrabajo2.setTallerId(tallerId);
			ordenTrabajo2.setContrato(contrato);
			ordenTrabajo2.setContratoId(contratoId);
			ordenTrabajo2.setFormularioIngresoId(formularioIngresoId);
			ordenTrabajo2.setFormularioSalidaId(formularioSalidaId);
			ordenTrabajo2.setCierre(cierre);
			ordenTrabajo2.setNotas(notas);
			ordenTrabajo2.setAlarma(alarma);
			ordenTrabajo2.setSubtotalRepuestos(subtotalRepuestos);
			ordenTrabajo2.setSubtotalServicios(subtotalServicios);
			ordenTrabajo2.setTotalCotizado(totalCotizado);
			ordenTrabajo2.setTotalCerrado(totalCerrado);
			ordenTrabajo2.setTotalSumadoAPresupuesto(totalSumadoAPresupuesto);
			ordenTrabajo2.setTotalSumadoAPresupuestoCerrado(totalSumadoAPresupuestoCerrado);
			ordenTrabajo2.setFacturaRepuestos(facturaRepuestos);
			ordenTrabajo2.setFacturaServicios(facturaServicios);
			ordenTrabajo2.setReincidente(reincidente);
			ordenTrabajo2.setFechaAnsEstado(fechaAnsEstado);
			ordenTrabajo2.setFechaAnsCancelacion(fechaAnsCancelacion);

			otService.saveOrdenTrabajo(ordenTrabajo1);
			Assert.assertNotNull("save ordenTrabajo1:", ordenTrabajo1.getId());
			
			//Prueba update
			otService.saveOrdenTrabajo(ordenTrabajo1);
								
			ordenTrabajo1 = otService.getOrdenTrabajoById(ordenTrabajo1.getId());
			Assert.assertNotNull("Consulta por Id1:", ordenTrabajo1);
			
		} catch (SmException e) {
			logger.error("SmExcepcion en crud ", e);
			Assert.assertTrue("Excepcion en crud:", false);
		}
		//*********************************
		//Pruebas borrado
		//*********************************
		try{
			otService.deleteOrdenTrabajo(ordenTrabajo1.getId());	
			Assert.assertTrue("Borrado OK", true);	
		} catch (SmException e) {
			Assert.assertTrue("Excepcion en borrado crud:", false);
		}
		
		//*********************************
		//Pruebas errores
		//*********************************
		try {
			otService.deleteOrdenTrabajo(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de null en crud:", true);
		}
		
		try {
			otService.canDeleteOrdenTrabajo(null);
			Assert.assertTrue("Error: No genera excepcion por canDelete", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por canDelete null:", true);
		}
		
		try {
			otService.getOrdenTrabajoById(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de nullen crud:", true);
		}
			
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void findEntriesOrdenTrabajoTest() {
		if(logger.isDebugEnabled())logger.debug("findEntriesOrdenTrabajoTest:");
		
		try {
			List<FilterItem> filterList=new ArrayList<>();
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Filtro"));
			int count = otService.countOrdenTrabajo(filterList);
			Assert.assertTrue("Count", (count >= 0));
			
			List<SmpaotOrdenTrabajo> list = otService.findEntriesOrdenTrabajo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesOrdenTrabajo", list);
			
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_ID, null, null));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumberList(FilterOtApi.FIELD_ID, Arrays.asList(new Long[]  {1L, 2L, 3L})));
			list = otService.findEntriesOrdenTrabajo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesOrdenTrabajo", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_PLACA, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_PLACA, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_PLACA, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_PLACA, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_PLACA, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesOrdenTrabajo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesOrdenTrabajo", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_ALIAS, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_ALIAS, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_ALIAS, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_ALIAS, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_ALIAS, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesOrdenTrabajo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesOrdenTrabajo", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_MARCA, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_MARCA, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_MARCA, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_MARCA, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_MARCA, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesOrdenTrabajo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesOrdenTrabajo", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_SERIE, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_SERIE, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_SERIE, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_SERIE, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_SERIE, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesOrdenTrabajo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesOrdenTrabajo", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_CLASEVEHICULO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_CLASEVEHICULO, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_CLASEVEHICULO, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_CLASEVEHICULO, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_CLASEVEHICULO, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesOrdenTrabajo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesOrdenTrabajo", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_DATOSEXTRAVEHICULO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_DATOSEXTRAVEHICULO, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_DATOSEXTRAVEHICULO, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_DATOSEXTRAVEHICULO, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_DATOSEXTRAVEHICULO, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesOrdenTrabajo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesOrdenTrabajo", list);

			//Filtro ENTIDAD
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_TIPOMANTENIMIENTO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_TIPOMANTENIMIENTO, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterOtApi.FIELD_TIPOMANTENIMIENTO, 1L, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterOtApi.FIELD_TIPOMANTENIMIENTO, 2L, FilterConditionEntityEnum.FIRST_NOT_EQUALS));					
			list = otService.findEntriesOrdenTrabajo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesOrdenTrabajo", list);
			

			//Filtro fecha DATETIME
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_CREACION, null, null));
			filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterOtApi.FIELD_CREACION, DateTimeUtils.now().minusHours(1), DateTimeUtils.now()));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_CREACION, FilterConditionWithoutValues.TODAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_CREACION, FilterConditionWithoutValues.FIRST_YESTERDAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_CREACION, FilterConditionWithoutValues.THIS_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_CREACION, FilterConditionWithoutValues.FIRST_LAST_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_CREACION, FilterConditionWithoutValues.LAST_TWO_WEEKS));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_CREACION, FilterConditionWithoutValues.THIS_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_CREACION, FilterConditionWithoutValues.LAST_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_CREACION, FilterConditionWithoutValues.THIS_YEAR));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_CREACION, FilterConditionWithoutValues.NONE));
			list = otService.findEntriesOrdenTrabajo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesOrdenTrabajo", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_USUARIOCREACION, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_USUARIOCREACION, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_USUARIOCREACION, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_USUARIOCREACION, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_USUARIOCREACION, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesOrdenTrabajo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesOrdenTrabajo", list);

			//Filtro ENTIDAD
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_ENTIDAD, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_ENTIDAD, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterOtApi.FIELD_ENTIDAD, 1L, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterOtApi.FIELD_ENTIDAD, 2L, FilterConditionEntityEnum.FIRST_NOT_EQUALS));					
			list = otService.findEntriesOrdenTrabajo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesOrdenTrabajo", list);
			

			//Filtro ENUM
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_PRIORIDAD, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_PRIORIDAD, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemEnumCode(FilterOtApi.FIELD_PRIORIDAD, "NORMAL", FilterConditionEnumTypeEnum.FIRST_ONE_OR_MORE));
			filterList.add(FindEntriesUtil.getFilterItemEnumCode(FilterOtApi.FIELD_PRIORIDAD, "NORMAL", FilterConditionEnumTypeEnum.FIRST_NOT_EQUALS));					
			list = otService.findEntriesOrdenTrabajo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesOrdenTrabajo", list);
			

			//Filtro ENUM
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_ESTADO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_ESTADO, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemEnumCode(FilterOtApi.FIELD_ESTADO, "CREACION", FilterConditionEnumTypeEnum.FIRST_ONE_OR_MORE));
			filterList.add(FindEntriesUtil.getFilterItemEnumCode(FilterOtApi.FIELD_ESTADO, "CREACION", FilterConditionEnumTypeEnum.FIRST_NOT_EQUALS));					
			list = otService.findEntriesOrdenTrabajo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesOrdenTrabajo", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_DESCRIPCION, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_DESCRIPCION, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_DESCRIPCION, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_DESCRIPCION, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_DESCRIPCION, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesOrdenTrabajo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesOrdenTrabajo", list);

			//Filtro ENTIDAD
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_TALLER, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_TALLER, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterOtApi.FIELD_TALLER, 1L, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterOtApi.FIELD_TALLER, 2L, FilterConditionEntityEnum.FIRST_NOT_EQUALS));					
			list = otService.findEntriesOrdenTrabajo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesOrdenTrabajo", list);
			

			//Filtro ENTIDAD
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_CONTRATO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_CONTRATO, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterOtApi.FIELD_CONTRATO, 1L, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterOtApi.FIELD_CONTRATO, 2L, FilterConditionEntityEnum.FIRST_NOT_EQUALS));					
			list = otService.findEntriesOrdenTrabajo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesOrdenTrabajo", list);
			

			//Filtro NUMERO
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_FORMULARIOINGRESOID, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FORMULARIOINGRESOID, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_FORMULARIOINGRESOID, 1L, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_FORMULARIOINGRESOID, 1L, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_FORMULARIOINGRESOID, 1L, FilterConditionNumberEnum.MORE_THAN_OR_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_FORMULARIOINGRESOID, 1L, FilterConditionNumberEnum.LESS_THAN_OR_EQUAL));
			list = otService.findEntriesOrdenTrabajo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesOrdenTrabajo", list);

			//Filtro NUMERO
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_FORMULARIOSALIDAID, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FORMULARIOSALIDAID, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_FORMULARIOSALIDAID, 1L, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_FORMULARIOSALIDAID, 1L, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_FORMULARIOSALIDAID, 1L, FilterConditionNumberEnum.MORE_THAN_OR_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_FORMULARIOSALIDAID, 1L, FilterConditionNumberEnum.LESS_THAN_OR_EQUAL));
			list = otService.findEntriesOrdenTrabajo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesOrdenTrabajo", list);

			//Filtro fecha DATETIME
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_CIERRE, null, null));
			filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterOtApi.FIELD_CIERRE, DateTimeUtils.now().minusHours(1), DateTimeUtils.now()));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_CIERRE, FilterConditionWithoutValues.TODAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_CIERRE, FilterConditionWithoutValues.FIRST_YESTERDAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_CIERRE, FilterConditionWithoutValues.THIS_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_CIERRE, FilterConditionWithoutValues.FIRST_LAST_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_CIERRE, FilterConditionWithoutValues.LAST_TWO_WEEKS));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_CIERRE, FilterConditionWithoutValues.THIS_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_CIERRE, FilterConditionWithoutValues.LAST_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_CIERRE, FilterConditionWithoutValues.THIS_YEAR));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_CIERRE, FilterConditionWithoutValues.NONE));
			list = otService.findEntriesOrdenTrabajo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesOrdenTrabajo", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_NOTAS, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_NOTAS, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_NOTAS, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_NOTAS, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_NOTAS, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesOrdenTrabajo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesOrdenTrabajo", list);

			//Filtro BOOLEAN
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_ALARMA, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_ALARMA, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterOtApi.FIELD_ALARMA, true, FilterConditionBooleanEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterOtApi.FIELD_ALARMA, false, FilterConditionBooleanEnum.FIRST_NOT_EQUALS));
			list = otService.findEntriesOrdenTrabajo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesOrdenTrabajo", list);
			

			//Filtro NUMERO
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_SUBTOTALREPUESTOS, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_SUBTOTALREPUESTOS, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_SUBTOTALREPUESTOS, 1.0, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_SUBTOTALREPUESTOS, 1.0, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_SUBTOTALREPUESTOS, 1.0, FilterConditionNumberEnum.MORE_THAN_OR_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_SUBTOTALREPUESTOS, 1.0, FilterConditionNumberEnum.LESS_THAN_OR_EQUAL));
			list = otService.findEntriesOrdenTrabajo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesOrdenTrabajo", list);

			//Filtro NUMERO
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_SUBTOTALSERVICIOS, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_SUBTOTALSERVICIOS, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_SUBTOTALSERVICIOS, 1.0, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_SUBTOTALSERVICIOS, 1.0, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_SUBTOTALSERVICIOS, 1.0, FilterConditionNumberEnum.MORE_THAN_OR_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_SUBTOTALSERVICIOS, 1.0, FilterConditionNumberEnum.LESS_THAN_OR_EQUAL));
			list = otService.findEntriesOrdenTrabajo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesOrdenTrabajo", list);

			//Filtro NUMERO
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_TOTALCOTIZADO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_TOTALCOTIZADO, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_TOTALCOTIZADO, 1.0, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_TOTALCOTIZADO, 1.0, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_TOTALCOTIZADO, 1.0, FilterConditionNumberEnum.MORE_THAN_OR_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_TOTALCOTIZADO, 1.0, FilterConditionNumberEnum.LESS_THAN_OR_EQUAL));
			list = otService.findEntriesOrdenTrabajo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesOrdenTrabajo", list);

			//Filtro NUMERO
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_TOTALCERRADO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_TOTALCERRADO, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_TOTALCERRADO, 1.0, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_TOTALCERRADO, 1.0, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_TOTALCERRADO, 1.0, FilterConditionNumberEnum.MORE_THAN_OR_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_TOTALCERRADO, 1.0, FilterConditionNumberEnum.LESS_THAN_OR_EQUAL));
			list = otService.findEntriesOrdenTrabajo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesOrdenTrabajo", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_FACTURAREPUESTOS, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_FACTURAREPUESTOS, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_FACTURAREPUESTOS, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_FACTURAREPUESTOS, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_FACTURAREPUESTOS, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesOrdenTrabajo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesOrdenTrabajo", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_FACTURASERVICIOS, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_FACTURASERVICIOS, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_FACTURASERVICIOS, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_FACTURASERVICIOS, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_FACTURASERVICIOS, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesOrdenTrabajo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesOrdenTrabajo", list);

			//Filtro NUMERO
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_REINCIDENTE, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_REINCIDENTE, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_REINCIDENTE, 1, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_REINCIDENTE, 1, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_REINCIDENTE, 1, FilterConditionNumberEnum.MORE_THAN_OR_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_REINCIDENTE, 1, FilterConditionNumberEnum.LESS_THAN_OR_EQUAL));
			list = otService.findEntriesOrdenTrabajo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesOrdenTrabajo", list);

			//Filtro fecha DATETIME
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_FECHAANSESTADO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterOtApi.FIELD_FECHAANSESTADO, DateTimeUtils.now().minusHours(1), DateTimeUtils.now()));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAANSESTADO, FilterConditionWithoutValues.TODAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAANSESTADO, FilterConditionWithoutValues.FIRST_YESTERDAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAANSESTADO, FilterConditionWithoutValues.THIS_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAANSESTADO, FilterConditionWithoutValues.FIRST_LAST_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAANSESTADO, FilterConditionWithoutValues.LAST_TWO_WEEKS));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAANSESTADO, FilterConditionWithoutValues.THIS_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAANSESTADO, FilterConditionWithoutValues.LAST_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAANSESTADO, FilterConditionWithoutValues.THIS_YEAR));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAANSESTADO, FilterConditionWithoutValues.NONE));
			list = otService.findEntriesOrdenTrabajo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesOrdenTrabajo", list);
			

			//Filtro fecha DATETIME
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_FECHAANSCANCELACION, null, null));
			filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterOtApi.FIELD_FECHAANSCANCELACION, DateTimeUtils.now().minusHours(1), DateTimeUtils.now()));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAANSCANCELACION, FilterConditionWithoutValues.TODAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAANSCANCELACION, FilterConditionWithoutValues.FIRST_YESTERDAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAANSCANCELACION, FilterConditionWithoutValues.THIS_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAANSCANCELACION, FilterConditionWithoutValues.FIRST_LAST_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAANSCANCELACION, FilterConditionWithoutValues.LAST_TWO_WEEKS));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAANSCANCELACION, FilterConditionWithoutValues.THIS_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAANSCANCELACION, FilterConditionWithoutValues.LAST_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAANSCANCELACION, FilterConditionWithoutValues.THIS_YEAR));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAANSCANCELACION, FilterConditionWithoutValues.NONE));
			list = otService.findEntriesOrdenTrabajo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesOrdenTrabajo", list);
			
			Assert.assertTrue("Consultas OK", true);	
		} catch (SmException e) {
			logger.error("SmException findEntriesOrdenTrabajo "+e);
			Assert.assertTrue("Falla findEntriesOrdenTrabajo:", false);
		}
	}	

	@Test
	@Transactional
	@Rollback(true)
	public void crudEntidadTest() {
		if(logger.isDebugEnabled())logger.debug("crudEntidadTest:");
		
		SmpaotEntidad entidad1 = new SmpaotEntidad();
		SmpaotEntidad entidad2 = new SmpaotEntidad();
		
		//*********************************
		//Pruebas CRUD basico
		//*********************************		
		try {
			String codigo=null;
			String nombre=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_Entidad: ***

			//TODO Completar asigancion campos para pruebas unitarias
			codigo = "COD1";
//*** SM-APPBUILDER:USER-CONTENT:END ***
			entidad1.setCodigo(codigo);
			entidad1.setNombre(nombre);

			entidad2.setCodigo(codigo);
			entidad2.setNombre(nombre);

			otService.saveEntidad(entidad1);
			Assert.assertNotNull("save entidad1:", entidad1.getId());
			
			//Prueba update
			otService.saveEntidad(entidad1);
								
			entidad1 = otService.getEntidadById(entidad1.getId());
			Assert.assertNotNull("Consulta por Id1:", entidad1);
			
		} catch (SmException e) {
			logger.error("SmExcepcion en crud ", e);
			Assert.assertTrue("Excepcion en crud:", false);
		}
		//*********************************
		//Pruebas guardar entidad con mismo codigo
		//*********************************
		try{
			otService.saveEntidad(entidad2);
			Assert.assertNotNull("save entidad2:", entidad2.getId());
		} catch (SmException e) {
			Assert.assertTrue("Excepcion por codigo unico:", true);
		}
		
		//*********************************
		//Pruebas borrado
		//*********************************
		try{
			otService.deleteEntidad(entidad1.getId());	
			Assert.assertTrue("Borrado OK", true);	
		} catch (SmException e) {
			Assert.assertTrue("Excepcion en borrado crud:", false);
		}
		
		//*********************************
		//Pruebas errores
		//*********************************
		try {
			otService.deleteEntidad(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de null en crud:", true);
		}
		
		try {
			otService.canDeleteEntidad(null);
			Assert.assertTrue("Error: No genera excepcion por canDelete", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por canDelete null:", true);
		}
		
		try {
			otService.getEntidadById(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de nullen crud:", true);
		}
			
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void findEntriesEntidadTest() {
		if(logger.isDebugEnabled())logger.debug("findEntriesEntidadTest:");
		
		try {
			List<FilterItem> filterList=new ArrayList<>();
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Filtro"));
			int count = otService.countEntidad(filterList);
			Assert.assertTrue("Count", (count >= 0));
			
			List<SmpaotEntidad> list = otService.findEntriesEntidad(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesEntidad", list);
			
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_ID, null, null));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumberList(FilterOtApi.FIELD_ID, Arrays.asList(new Long[]  {1L, 2L, 3L})));
			list = otService.findEntriesEntidad(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesEntidad", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_CODIGO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_CODIGO, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesEntidad(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesEntidad", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_NOMBRE, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_NOMBRE, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesEntidad(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesEntidad", list);
			Assert.assertTrue("Consultas OK", true);	
		} catch (SmException e) {
			logger.error("SmException findEntriesEntidad "+e);
			Assert.assertTrue("Falla findEntriesEntidad:", false);
		}
	}	

	@Test
	@Transactional
	@Rollback(true)
	public void createEntidadTest() {
		if(logger.isDebugEnabled())logger.debug("createEntidadTest:");
		
		try{
			Long id = null;
			String codigo=null;
			String nombre=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_create_Entidad: ***

			//TODO Completar asigancion campos para pruebas unitarias
			codigo = "COD1";
			String p1 = codigo;
			String p2 = nombre;

//*** SM-APPBUILDER:USER-CONTENT:END ***
			id = otService.createEntidad(
			p1 //codigo
			,p2 //nombre
		);

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_valida_create_Entidad: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			Assert.assertNotNull("Respuesta encontrada", id);
		} catch(Exception e){
			logger.error("Excepcion en createEntidadTest:", e);
			Assert.fail("Excepcion en createEntidadTest: "+e);
		}
	}
	

	@Test
	@Transactional
	@Rollback(true)
	public void crudTallerTest() {
		if(logger.isDebugEnabled())logger.debug("crudTallerTest:");
		
		SmpaotTaller taller1 = new SmpaotTaller();
		SmpaotTaller taller2 = new SmpaotTaller();
		
		//*********************************
		//Pruebas CRUD basico
		//*********************************		
		try {
			String codigo=null;
			String nombre=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_Taller: ***

			//TODO Completar asigancion campos para pruebas unitarias
			codigo = "COD1";
//*** SM-APPBUILDER:USER-CONTENT:END ***
			taller1.setCodigo(codigo);
			taller1.setNombre(nombre);

			taller2.setCodigo(codigo);
			taller2.setNombre(nombre);

			otService.saveTaller(taller1);
			Assert.assertNotNull("save taller1:", taller1.getId());
			
			//Prueba update
			otService.saveTaller(taller1);
								
			taller1 = otService.getTallerById(taller1.getId());
			Assert.assertNotNull("Consulta por Id1:", taller1);
			
		} catch (SmException e) {
			logger.error("SmExcepcion en crud ", e);
			Assert.assertTrue("Excepcion en crud:", false);
		}
		//*********************************
		//Pruebas guardar entidad con mismo codigo
		//*********************************
		try{
			otService.saveTaller(taller2);
			Assert.assertNotNull("save taller2:", taller2.getId());
		} catch (SmException e) {
			Assert.assertTrue("Excepcion por codigo unico:", true);
		}
		
		//*********************************
		//Pruebas borrado
		//*********************************
		try{
			otService.deleteTaller(taller1.getId());	
			Assert.assertTrue("Borrado OK", true);	
		} catch (SmException e) {
			Assert.assertTrue("Excepcion en borrado crud:", false);
		}
		
		//*********************************
		//Pruebas errores
		//*********************************
		try {
			otService.deleteTaller(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de null en crud:", true);
		}
		
		try {
			otService.canDeleteTaller(null);
			Assert.assertTrue("Error: No genera excepcion por canDelete", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por canDelete null:", true);
		}
		
		try {
			otService.getTallerById(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de nullen crud:", true);
		}
			
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void findEntriesTallerTest() {
		if(logger.isDebugEnabled())logger.debug("findEntriesTallerTest:");
		
		try {
			List<FilterItem> filterList=new ArrayList<>();
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Filtro"));
			int count = otService.countTaller(filterList);
			Assert.assertTrue("Count", (count >= 0));
			
			List<SmpaotTaller> list = otService.findEntriesTaller(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesTaller", list);
			
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_ID, null, null));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumberList(FilterOtApi.FIELD_ID, Arrays.asList(new Long[]  {1L, 2L, 3L})));
			list = otService.findEntriesTaller(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesTaller", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_CODIGO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_CODIGO, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesTaller(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesTaller", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_NOMBRE, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_NOMBRE, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesTaller(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesTaller", list);
			Assert.assertTrue("Consultas OK", true);	
		} catch (SmException e) {
			logger.error("SmException findEntriesTaller "+e);
			Assert.assertTrue("Falla findEntriesTaller:", false);
		}
	}	

	@Test
	@Transactional
	@Rollback(true)
	public void createTallerTest() {
		if(logger.isDebugEnabled())logger.debug("createTallerTest:");
		
		try{
			Long id = null;
			String codigo=null;
			String nombre=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_create_Taller: ***

			//TODO Completar asigancion campos para pruebas unitarias
			codigo = "COD1";
			String p1 = codigo;
			String p2 = nombre;

//*** SM-APPBUILDER:USER-CONTENT:END ***
			id = otService.createTaller(
			p1 //codigo
			,p2 //nombre
		);

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_valida_create_Taller: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			Assert.assertNotNull("Respuesta encontrada", id);
		} catch(Exception e){
			logger.error("Excepcion en createTallerTest:", e);
			Assert.fail("Excepcion en createTallerTest: "+e);
		}
	}
	

	@Test
	@Transactional
	@Rollback(true)
	public void crudTipoMantenimientoTest() {
		if(logger.isDebugEnabled())logger.debug("crudTipoMantenimientoTest:");
		
		SmpaotTipoMantenimiento tipoMantenimiento1 = new SmpaotTipoMantenimiento();
		SmpaotTipoMantenimiento tipoMantenimiento2 = new SmpaotTipoMantenimiento();
		
		//*********************************
		//Pruebas CRUD basico
		//*********************************		
		try {
			String codigo=null;
			String nombre=null;
			Integer ansEnProceso=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_TipoMantenimiento: ***

			codigo="CORRECTIVO";
			nombre="Correctivo";

//*** SM-APPBUILDER:USER-CONTENT:END ***
			tipoMantenimiento1.setCodigo(codigo);
			tipoMantenimiento1.setNombre(nombre);
			tipoMantenimiento1.setAnsEnProceso(ansEnProceso);

			tipoMantenimiento2.setCodigo(codigo);
			tipoMantenimiento2.setNombre(nombre);
			tipoMantenimiento2.setAnsEnProceso(ansEnProceso);

			otService.saveTipoMantenimiento(tipoMantenimiento1);
			Assert.assertNotNull("save tipoMantenimiento1:", tipoMantenimiento1.getId());
			
			//Prueba update
			otService.saveTipoMantenimiento(tipoMantenimiento1);
								
			tipoMantenimiento1 = otService.getTipoMantenimientoById(tipoMantenimiento1.getId());
			Assert.assertNotNull("Consulta por Id1:", tipoMantenimiento1);
			
		} catch (SmException e) {
			logger.error("SmExcepcion en crud ", e);
			Assert.assertTrue("Excepcion en crud:", false);
		}
		//*********************************
		//Pruebas guardar entidad con mismo codigo
		//*********************************
		try{
			otService.saveTipoMantenimiento(tipoMantenimiento2);
			Assert.assertNotNull("save tipoMantenimiento2:", tipoMantenimiento2.getId());
		} catch (SmException e) {
			Assert.assertTrue("Excepcion por codigo unico:", true);
		}
		
		//*********************************
		//Pruebas borrado
		//*********************************
		try{
			otService.deleteTipoMantenimiento(tipoMantenimiento1.getId());	
			Assert.assertTrue("Borrado OK", true);	
		} catch (SmException e) {
			Assert.assertTrue("Excepcion en borrado crud:", false);
		}
		
		//*********************************
		//Pruebas errores
		//*********************************
		try {
			otService.deleteTipoMantenimiento(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de null en crud:", true);
		}
		
		try {
			otService.canDeleteTipoMantenimiento(null);
			Assert.assertTrue("Error: No genera excepcion por canDelete", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por canDelete null:", true);
		}
		
		try {
			otService.getTipoMantenimientoById(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de nullen crud:", true);
		}
			
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void findEntriesTipoMantenimientoTest() {
		if(logger.isDebugEnabled())logger.debug("findEntriesTipoMantenimientoTest:");
		
		try {
			List<FilterItem> filterList=new ArrayList<>();
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Filtro"));
			int count = otService.countTipoMantenimiento(filterList);
			Assert.assertTrue("Count", (count >= 0));
			
			List<SmpaotTipoMantenimiento> list = otService.findEntriesTipoMantenimiento(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesTipoMantenimiento", list);
			
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_ID, null, null));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumberList(FilterOtApi.FIELD_ID, Arrays.asList(new Long[]  {1L, 2L, 3L})));
			list = otService.findEntriesTipoMantenimiento(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesTipoMantenimiento", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_CODIGO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_CODIGO, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesTipoMantenimiento(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesTipoMantenimiento", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_NOMBRE, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_NOMBRE, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesTipoMantenimiento(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesTipoMantenimiento", list);

			//Filtro NUMERO
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_ANSENPROCESO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_ANSENPROCESO, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_ANSENPROCESO, 1, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_ANSENPROCESO, 1, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_ANSENPROCESO, 1, FilterConditionNumberEnum.MORE_THAN_OR_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_ANSENPROCESO, 1, FilterConditionNumberEnum.LESS_THAN_OR_EQUAL));
			list = otService.findEntriesTipoMantenimiento(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesTipoMantenimiento", list);
			Assert.assertTrue("Consultas OK", true);	
		} catch (SmException e) {
			logger.error("SmException findEntriesTipoMantenimiento "+e);
			Assert.assertTrue("Falla findEntriesTipoMantenimiento:", false);
		}
	}	

	@Test
	@Transactional
	@Rollback(true)
	public void createTipoMantenimientoTest() {
		if(logger.isDebugEnabled())logger.debug("createTipoMantenimientoTest:");
		
		try{
			Long id = null;
			String codigo=null;
			String nombre=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_create_TipoMantenimiento: ***

			//TODO Completar asigancion campos para pruebas unitarias
			codigo = "COD1";
			String p1 = codigo;
			String p2 = nombre;

//*** SM-APPBUILDER:USER-CONTENT:END ***
			id = otService.createTipoMantenimiento(
			p1 //codigo
			,p2 //nombre
		);

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_valida_create_TipoMantenimiento: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			Assert.assertNotNull("Respuesta encontrada", id);
		} catch(Exception e){
			logger.error("Excepcion en createTipoMantenimientoTest:", e);
			Assert.fail("Excepcion en createTipoMantenimientoTest: "+e);
		}
	}
	

	@Test
	@Transactional
	@Rollback(true)
	public void crudTrazabilidadOtTest() {
		if(logger.isDebugEnabled())logger.debug("crudTrazabilidadOtTest:");
		
		SmpaotTrazabilidadOt trazabilidadOt1 = new SmpaotTrazabilidadOt();
		SmpaotTrazabilidadOt trazabilidadOt2 = new SmpaotTrazabilidadOt();
		
		//*********************************
		//Pruebas CRUD basico
		//*********************************		
		try {
			Long otId=null;
			LocalDateTime fecha=null;
			LocalDateTime fechaFin=null;
			String usuario=null;
			String descripcion=null;
			String notas=null;
			LocalDateTime fechaLimite=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_TrazabilidadOt: ***

			//TODO Completar asigancion campos para pruebas unitarias

//*** SM-APPBUILDER:USER-CONTENT:END ***
			trazabilidadOt1.setOtId(otId);
			trazabilidadOt1.setFecha(fecha);
			trazabilidadOt1.setFechaFin(fechaFin);
			trazabilidadOt1.setUsuario(usuario);
			trazabilidadOt1.setDescripcion(descripcion);
			trazabilidadOt1.setNotas(notas);
			trazabilidadOt1.setFechaLimite(fechaLimite);

			trazabilidadOt2.setOtId(otId);
			trazabilidadOt2.setFecha(fecha);
			trazabilidadOt2.setFechaFin(fechaFin);
			trazabilidadOt2.setUsuario(usuario);
			trazabilidadOt2.setDescripcion(descripcion);
			trazabilidadOt2.setNotas(notas);
			trazabilidadOt2.setFechaLimite(fechaLimite);

			otService.saveTrazabilidadOt(trazabilidadOt1);
			Assert.assertNotNull("save trazabilidadOt1:", trazabilidadOt1.getId());
			
			//Prueba update
			otService.saveTrazabilidadOt(trazabilidadOt1);
								
			trazabilidadOt1 = otService.getTrazabilidadOtById(trazabilidadOt1.getId());
			Assert.assertNotNull("Consulta por Id1:", trazabilidadOt1);
			
		} catch (SmException e) {
			logger.error("SmExcepcion en crud ", e);
			Assert.assertTrue("Excepcion en crud:", false);
		}
		//*********************************
		//Pruebas borrado
		//*********************************
		try{
			otService.deleteTrazabilidadOt(trazabilidadOt1.getId());	
			Assert.assertTrue("Borrado OK", true);	
		} catch (SmException e) {
			Assert.assertTrue("Excepcion en borrado crud:", false);
		}
		
		//*********************************
		//Pruebas errores
		//*********************************
		try {
			otService.deleteTrazabilidadOt(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de null en crud:", true);
		}
		
		try {
			otService.canDeleteTrazabilidadOt(null);
			Assert.assertTrue("Error: No genera excepcion por canDelete", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por canDelete null:", true);
		}
		
		try {
			otService.getTrazabilidadOtById(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de nullen crud:", true);
		}
			
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void findEntriesTrazabilidadOtTest() {
		if(logger.isDebugEnabled())logger.debug("findEntriesTrazabilidadOtTest:");
		
		try {
			List<FilterItem> filterList=new ArrayList<>();
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Filtro"));
			int count = otService.countTrazabilidadOt(filterList);
			Assert.assertTrue("Count", (count >= 0));
			
			List<SmpaotTrazabilidadOt> list = otService.findEntriesTrazabilidadOt(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesTrazabilidadOt", list);
			
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_ID, null, null));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumberList(FilterOtApi.FIELD_ID, Arrays.asList(new Long[]  {1L, 2L, 3L})));
			list = otService.findEntriesTrazabilidadOt(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesTrazabilidadOt", list);
			

			//Filtro NUMERO
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_OTID, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_OTID, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_OTID, 1L, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_OTID, 1L, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_OTID, 1L, FilterConditionNumberEnum.MORE_THAN_OR_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_OTID, 1L, FilterConditionNumberEnum.LESS_THAN_OR_EQUAL));
			list = otService.findEntriesTrazabilidadOt(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesTrazabilidadOt", list);

			//Filtro fecha DATETIME
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_FECHA, null, null));
			filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterOtApi.FIELD_FECHA, DateTimeUtils.now().minusHours(1), DateTimeUtils.now()));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHA, FilterConditionWithoutValues.TODAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHA, FilterConditionWithoutValues.FIRST_YESTERDAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHA, FilterConditionWithoutValues.THIS_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHA, FilterConditionWithoutValues.FIRST_LAST_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHA, FilterConditionWithoutValues.LAST_TWO_WEEKS));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHA, FilterConditionWithoutValues.THIS_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHA, FilterConditionWithoutValues.LAST_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHA, FilterConditionWithoutValues.THIS_YEAR));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHA, FilterConditionWithoutValues.NONE));
			list = otService.findEntriesTrazabilidadOt(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesTrazabilidadOt", list);
			

			//Filtro fecha DATETIME
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_FECHAFIN, null, null));
			filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterOtApi.FIELD_FECHAFIN, DateTimeUtils.now().minusHours(1), DateTimeUtils.now()));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAFIN, FilterConditionWithoutValues.TODAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAFIN, FilterConditionWithoutValues.FIRST_YESTERDAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAFIN, FilterConditionWithoutValues.THIS_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAFIN, FilterConditionWithoutValues.FIRST_LAST_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAFIN, FilterConditionWithoutValues.LAST_TWO_WEEKS));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAFIN, FilterConditionWithoutValues.THIS_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAFIN, FilterConditionWithoutValues.LAST_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAFIN, FilterConditionWithoutValues.THIS_YEAR));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAFIN, FilterConditionWithoutValues.NONE));
			list = otService.findEntriesTrazabilidadOt(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesTrazabilidadOt", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_USUARIO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_USUARIO, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_USUARIO, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_USUARIO, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_USUARIO, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesTrazabilidadOt(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesTrazabilidadOt", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_DESCRIPCION, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_DESCRIPCION, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_DESCRIPCION, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_DESCRIPCION, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_DESCRIPCION, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesTrazabilidadOt(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesTrazabilidadOt", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_NOTAS, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_NOTAS, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_NOTAS, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_NOTAS, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_NOTAS, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesTrazabilidadOt(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesTrazabilidadOt", list);

			//Filtro fecha DATETIME
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_FECHALIMITE, null, null));
			filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterOtApi.FIELD_FECHALIMITE, DateTimeUtils.now().minusHours(1), DateTimeUtils.now()));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHALIMITE, FilterConditionWithoutValues.TODAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHALIMITE, FilterConditionWithoutValues.FIRST_YESTERDAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHALIMITE, FilterConditionWithoutValues.THIS_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHALIMITE, FilterConditionWithoutValues.FIRST_LAST_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHALIMITE, FilterConditionWithoutValues.LAST_TWO_WEEKS));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHALIMITE, FilterConditionWithoutValues.THIS_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHALIMITE, FilterConditionWithoutValues.LAST_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHALIMITE, FilterConditionWithoutValues.THIS_YEAR));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHALIMITE, FilterConditionWithoutValues.NONE));
			list = otService.findEntriesTrazabilidadOt(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesTrazabilidadOt", list);
			
			Assert.assertTrue("Consultas OK", true);	
		} catch (SmException e) {
			logger.error("SmException findEntriesTrazabilidadOt "+e);
			Assert.assertTrue("Falla findEntriesTrazabilidadOt:", false);
		}
	}	

	@Test
	@Transactional
	@Rollback(true)
	public void createTrazabilidadOtTest() {
		if(logger.isDebugEnabled())logger.debug("createTrazabilidadOtTest:");
		
		try{
			Long id = null;
			Long otId=null;
			String usuario=null;
			String descripcion=null;
			String notas=null;
			LocalDateTime fechaLimite=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_create_TrazabilidadOt: ***

			//TODO Completar asigancion campos para pruebas unitarias
			Long p1 = otId;
			String p2 = usuario;
			String p3 = descripcion;
			String p4 = notas;
			LocalDateTime p5 = fechaLimite;

//*** SM-APPBUILDER:USER-CONTENT:END ***
			id = otService.createTrazabilidadOt(
			p1 //otId
			,p2 //usuario
			,p3 //descripcion
			,p4 //notas
			,p5 //fechaLimite
		);

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_valida_create_TrazabilidadOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			Assert.assertNotNull("Respuesta encontrada", id);
		} catch(Exception e){
			logger.error("Excepcion en createTrazabilidadOtTest:", e);
			Assert.fail("Excepcion en createTrazabilidadOtTest: "+e);
		}
	}
	

	@Test
	@Transactional
	@Rollback(true)
	public void crudFormularioIngresoTest() {
		if(logger.isDebugEnabled())logger.debug("crudFormularioIngresoTest:");
		
		SmpaotFormularioIngreso formularioIngreso1 = new SmpaotFormularioIngreso();
		SmpaotFormularioIngreso formularioIngreso2 = new SmpaotFormularioIngreso();
		
		//*********************************
		//Pruebas CRUD basico
		//*********************************		
		try {
			Long otId=null;
			LocalDateTime fecha=null;
			String usuario=null;
			String placa=null;
			String marca=null;
			String serie=null;
			String claseVehiculo=null;
			String tipoCombustible=null;
			String responsable=null;
			String celularResponsable=null;
			String emailResponsable=null;
			Integer kilometraje=null;
			String fotoPlaca=null;
			String fotoKilometraje=null;
			String notas=null;
			String firma=null;
			Boolean tieneHerramientas=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_FormularioIngreso: ***

			//TODO Completar asigancion campos para pruebas unitarias

//*** SM-APPBUILDER:USER-CONTENT:END ***
			formularioIngreso1.setOtId(otId);
			formularioIngreso1.setFecha(fecha);
			formularioIngreso1.setUsuario(usuario);
			formularioIngreso1.setPlaca(placa);
			formularioIngreso1.setMarca(marca);
			formularioIngreso1.setSerie(serie);
			formularioIngreso1.setClaseVehiculo(claseVehiculo);
			formularioIngreso1.setTipoCombustible(tipoCombustible);
			formularioIngreso1.setResponsable(responsable);
			formularioIngreso1.setCelularResponsable(celularResponsable);
			formularioIngreso1.setEmailResponsable(emailResponsable);
			formularioIngreso1.setKilometraje(kilometraje);
			formularioIngreso1.setFotoPlaca(fotoPlaca);
			formularioIngreso1.setFotoKilometraje(fotoKilometraje);
			formularioIngreso1.setNotas(notas);
			formularioIngreso1.setFirma(firma);
			formularioIngreso1.setTieneHerramientas(tieneHerramientas);

			formularioIngreso2.setOtId(otId);
			formularioIngreso2.setFecha(fecha);
			formularioIngreso2.setUsuario(usuario);
			formularioIngreso2.setPlaca(placa);
			formularioIngreso2.setMarca(marca);
			formularioIngreso2.setSerie(serie);
			formularioIngreso2.setClaseVehiculo(claseVehiculo);
			formularioIngreso2.setTipoCombustible(tipoCombustible);
			formularioIngreso2.setResponsable(responsable);
			formularioIngreso2.setCelularResponsable(celularResponsable);
			formularioIngreso2.setEmailResponsable(emailResponsable);
			formularioIngreso2.setKilometraje(kilometraje);
			formularioIngreso2.setFotoPlaca(fotoPlaca);
			formularioIngreso2.setFotoKilometraje(fotoKilometraje);
			formularioIngreso2.setNotas(notas);
			formularioIngreso2.setFirma(firma);
			formularioIngreso2.setTieneHerramientas(tieneHerramientas);

			otService.saveFormularioIngreso(formularioIngreso1);
			Assert.assertNotNull("save formularioIngreso1:", formularioIngreso1.getId());
			
			//Prueba update
			otService.saveFormularioIngreso(formularioIngreso1);
								
			formularioIngreso1 = otService.getFormularioIngresoById(formularioIngreso1.getId());
			Assert.assertNotNull("Consulta por Id1:", formularioIngreso1);
			
		} catch (SmException e) {
			logger.error("SmExcepcion en crud ", e);
			Assert.assertTrue("Excepcion en crud:", false);
		}
		//*********************************
		//Pruebas borrado
		//*********************************
		try{
			otService.deleteFormularioIngreso(formularioIngreso1.getId());	
			Assert.assertTrue("Borrado OK", true);	
		} catch (SmException e) {
			Assert.assertTrue("Excepcion en borrado crud:", false);
		}
		
		//*********************************
		//Pruebas errores
		//*********************************
		try {
			otService.deleteFormularioIngreso(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de null en crud:", true);
		}
		
		try {
			otService.canDeleteFormularioIngreso(null);
			Assert.assertTrue("Error: No genera excepcion por canDelete", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por canDelete null:", true);
		}
		
		try {
			otService.getFormularioIngresoById(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de nullen crud:", true);
		}
			
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void findEntriesFormularioIngresoTest() {
		if(logger.isDebugEnabled())logger.debug("findEntriesFormularioIngresoTest:");
		
		try {
			List<FilterItem> filterList=new ArrayList<>();
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Filtro"));
			int count = otService.countFormularioIngreso(filterList);
			Assert.assertTrue("Count", (count >= 0));
			
			List<SmpaotFormularioIngreso> list = otService.findEntriesFormularioIngreso(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesFormularioIngreso", list);
			
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_ID, null, null));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumberList(FilterOtApi.FIELD_ID, Arrays.asList(new Long[]  {1L, 2L, 3L})));
			list = otService.findEntriesFormularioIngreso(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesFormularioIngreso", list);
			

			//Filtro NUMERO
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_OTID, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_OTID, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_OTID, 1L, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_OTID, 1L, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_OTID, 1L, FilterConditionNumberEnum.MORE_THAN_OR_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_OTID, 1L, FilterConditionNumberEnum.LESS_THAN_OR_EQUAL));
			list = otService.findEntriesFormularioIngreso(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesFormularioIngreso", list);

			//Filtro fecha DATETIME
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_FECHA, null, null));
			filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterOtApi.FIELD_FECHA, DateTimeUtils.now().minusHours(1), DateTimeUtils.now()));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHA, FilterConditionWithoutValues.TODAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHA, FilterConditionWithoutValues.FIRST_YESTERDAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHA, FilterConditionWithoutValues.THIS_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHA, FilterConditionWithoutValues.FIRST_LAST_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHA, FilterConditionWithoutValues.LAST_TWO_WEEKS));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHA, FilterConditionWithoutValues.THIS_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHA, FilterConditionWithoutValues.LAST_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHA, FilterConditionWithoutValues.THIS_YEAR));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHA, FilterConditionWithoutValues.NONE));
			list = otService.findEntriesFormularioIngreso(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesFormularioIngreso", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_USUARIO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_USUARIO, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_USUARIO, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_USUARIO, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_USUARIO, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesFormularioIngreso(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesFormularioIngreso", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_PLACA, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_PLACA, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_PLACA, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_PLACA, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_PLACA, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesFormularioIngreso(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesFormularioIngreso", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_MARCA, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_MARCA, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_MARCA, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_MARCA, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_MARCA, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesFormularioIngreso(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesFormularioIngreso", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_SERIE, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_SERIE, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_SERIE, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_SERIE, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_SERIE, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesFormularioIngreso(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesFormularioIngreso", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_CLASEVEHICULO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_CLASEVEHICULO, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_CLASEVEHICULO, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_CLASEVEHICULO, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_CLASEVEHICULO, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesFormularioIngreso(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesFormularioIngreso", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_TIPOCOMBUSTIBLE, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_TIPOCOMBUSTIBLE, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_TIPOCOMBUSTIBLE, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_TIPOCOMBUSTIBLE, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_TIPOCOMBUSTIBLE, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesFormularioIngreso(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesFormularioIngreso", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_RESPONSABLE, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_RESPONSABLE, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_RESPONSABLE, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_RESPONSABLE, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_RESPONSABLE, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesFormularioIngreso(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesFormularioIngreso", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_CELULARRESPONSABLE, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_CELULARRESPONSABLE, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_CELULARRESPONSABLE, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_CELULARRESPONSABLE, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_CELULARRESPONSABLE, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesFormularioIngreso(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesFormularioIngreso", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_EMAILRESPONSABLE, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_EMAILRESPONSABLE, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_EMAILRESPONSABLE, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_EMAILRESPONSABLE, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_EMAILRESPONSABLE, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesFormularioIngreso(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesFormularioIngreso", list);

			//Filtro NUMERO
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_KILOMETRAJE, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_KILOMETRAJE, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_KILOMETRAJE, 1, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_KILOMETRAJE, 1, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_KILOMETRAJE, 1, FilterConditionNumberEnum.MORE_THAN_OR_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_KILOMETRAJE, 1, FilterConditionNumberEnum.LESS_THAN_OR_EQUAL));
			list = otService.findEntriesFormularioIngreso(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesFormularioIngreso", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_FOTOPLACA, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_FOTOPLACA, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_FOTOPLACA, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_FOTOPLACA, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_FOTOPLACA, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesFormularioIngreso(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesFormularioIngreso", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_FOTOKILOMETRAJE, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_FOTOKILOMETRAJE, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_FOTOKILOMETRAJE, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_FOTOKILOMETRAJE, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_FOTOKILOMETRAJE, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesFormularioIngreso(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesFormularioIngreso", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_NOTAS, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_NOTAS, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_NOTAS, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_NOTAS, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_NOTAS, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesFormularioIngreso(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesFormularioIngreso", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_FIRMA, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_FIRMA, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_FIRMA, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_FIRMA, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_FIRMA, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesFormularioIngreso(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesFormularioIngreso", list);

			//Filtro BOOLEAN
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_TIENEHERRAMIENTAS, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_TIENEHERRAMIENTAS, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterOtApi.FIELD_TIENEHERRAMIENTAS, true, FilterConditionBooleanEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterOtApi.FIELD_TIENEHERRAMIENTAS, false, FilterConditionBooleanEnum.FIRST_NOT_EQUALS));
			list = otService.findEntriesFormularioIngreso(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesFormularioIngreso", list);
			
			Assert.assertTrue("Consultas OK", true);	
		} catch (SmException e) {
			logger.error("SmException findEntriesFormularioIngreso "+e);
			Assert.assertTrue("Falla findEntriesFormularioIngreso:", false);
		}
	}	

	@Test
	@Transactional
	@Rollback(true)
	public void crudFormularioSalidaTest() {
		if(logger.isDebugEnabled())logger.debug("crudFormularioSalidaTest:");
		
		SmpaotFormularioSalida formularioSalida1 = new SmpaotFormularioSalida();
		SmpaotFormularioSalida formularioSalida2 = new SmpaotFormularioSalida();
		
		//*********************************
		//Pruebas CRUD basico
		//*********************************		
		try {
			Long otId=null;
			LocalDateTime fecha=null;
			String usuario=null;
			SmpaotFormularioIngreso formularioIngreso=null;
			Long formularioIngresoId=null;
			String notas=null;
			String firma=null;
			Boolean recibeASatisfaccion=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_FormularioSalida: ***

			//TODO Completar asigancion campos para pruebas unitarias

//*** SM-APPBUILDER:USER-CONTENT:END ***
			formularioSalida1.setOtId(otId);
			formularioSalida1.setFecha(fecha);
			formularioSalida1.setUsuario(usuario);
			formularioSalida1.setFormularioIngreso(formularioIngreso);
			formularioSalida1.setFormularioIngresoId(formularioIngresoId);
			formularioSalida1.setNotas(notas);
			formularioSalida1.setFirma(firma);
			formularioSalida1.setRecibeASatisfaccion(recibeASatisfaccion);

			formularioSalida2.setOtId(otId);
			formularioSalida2.setFecha(fecha);
			formularioSalida2.setUsuario(usuario);
			formularioSalida2.setFormularioIngreso(formularioIngreso);
			formularioSalida2.setFormularioIngresoId(formularioIngresoId);
			formularioSalida2.setNotas(notas);
			formularioSalida2.setFirma(firma);
			formularioSalida2.setRecibeASatisfaccion(recibeASatisfaccion);

			otService.saveFormularioSalida(formularioSalida1);
			Assert.assertNotNull("save formularioSalida1:", formularioSalida1.getId());
			
			//Prueba update
			otService.saveFormularioSalida(formularioSalida1);
								
			formularioSalida1 = otService.getFormularioSalidaById(formularioSalida1.getId());
			Assert.assertNotNull("Consulta por Id1:", formularioSalida1);
			
		} catch (SmException e) {
			logger.error("SmExcepcion en crud ", e);
			Assert.assertTrue("Excepcion en crud:", false);
		}
		//*********************************
		//Pruebas borrado
		//*********************************
		try{
			otService.deleteFormularioSalida(formularioSalida1.getId());	
			Assert.assertTrue("Borrado OK", true);	
		} catch (SmException e) {
			Assert.assertTrue("Excepcion en borrado crud:", false);
		}
		
		//*********************************
		//Pruebas errores
		//*********************************
		try {
			otService.deleteFormularioSalida(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de null en crud:", true);
		}
		
		try {
			otService.canDeleteFormularioSalida(null);
			Assert.assertTrue("Error: No genera excepcion por canDelete", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por canDelete null:", true);
		}
		
		try {
			otService.getFormularioSalidaById(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de nullen crud:", true);
		}
			
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void findEntriesFormularioSalidaTest() {
		if(logger.isDebugEnabled())logger.debug("findEntriesFormularioSalidaTest:");
		
		try {
			List<FilterItem> filterList=new ArrayList<>();
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Filtro"));
			int count = otService.countFormularioSalida(filterList);
			Assert.assertTrue("Count", (count >= 0));
			
			List<SmpaotFormularioSalida> list = otService.findEntriesFormularioSalida(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesFormularioSalida", list);
			
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_ID, null, null));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumberList(FilterOtApi.FIELD_ID, Arrays.asList(new Long[]  {1L, 2L, 3L})));
			list = otService.findEntriesFormularioSalida(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesFormularioSalida", list);
			

			//Filtro NUMERO
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_OTID, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_OTID, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_OTID, 1L, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_OTID, 1L, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_OTID, 1L, FilterConditionNumberEnum.MORE_THAN_OR_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_OTID, 1L, FilterConditionNumberEnum.LESS_THAN_OR_EQUAL));
			list = otService.findEntriesFormularioSalida(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesFormularioSalida", list);

			//Filtro fecha DATETIME
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_FECHA, null, null));
			filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterOtApi.FIELD_FECHA, DateTimeUtils.now().minusHours(1), DateTimeUtils.now()));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHA, FilterConditionWithoutValues.TODAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHA, FilterConditionWithoutValues.FIRST_YESTERDAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHA, FilterConditionWithoutValues.THIS_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHA, FilterConditionWithoutValues.FIRST_LAST_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHA, FilterConditionWithoutValues.LAST_TWO_WEEKS));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHA, FilterConditionWithoutValues.THIS_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHA, FilterConditionWithoutValues.LAST_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHA, FilterConditionWithoutValues.THIS_YEAR));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHA, FilterConditionWithoutValues.NONE));
			list = otService.findEntriesFormularioSalida(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesFormularioSalida", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_USUARIO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_USUARIO, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_USUARIO, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_USUARIO, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_USUARIO, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesFormularioSalida(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesFormularioSalida", list);

			//Filtro ENTIDAD
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_FORMULARIOINGRESO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FORMULARIOINGRESO, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterOtApi.FIELD_FORMULARIOINGRESO, 1L, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterOtApi.FIELD_FORMULARIOINGRESO, 2L, FilterConditionEntityEnum.FIRST_NOT_EQUALS));					
			list = otService.findEntriesFormularioSalida(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesFormularioSalida", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_NOTAS, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_NOTAS, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_NOTAS, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_NOTAS, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_NOTAS, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesFormularioSalida(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesFormularioSalida", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_FIRMA, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_FIRMA, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_FIRMA, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_FIRMA, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_FIRMA, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesFormularioSalida(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesFormularioSalida", list);

			//Filtro BOOLEAN
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_RECIBEASATISFACCION, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_RECIBEASATISFACCION, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterOtApi.FIELD_RECIBEASATISFACCION, true, FilterConditionBooleanEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterOtApi.FIELD_RECIBEASATISFACCION, false, FilterConditionBooleanEnum.FIRST_NOT_EQUALS));
			list = otService.findEntriesFormularioSalida(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesFormularioSalida", list);
			
			Assert.assertTrue("Consultas OK", true);	
		} catch (SmException e) {
			logger.error("SmException findEntriesFormularioSalida "+e);
			Assert.assertTrue("Falla findEntriesFormularioSalida:", false);
		}
	}	

	@Test
	@Transactional
	@Rollback(true)
	public void createFormularioSalidaTest() {
		if(logger.isDebugEnabled())logger.debug("createFormularioSalidaTest:");
		
		try{
			Long id = null;
			Long otId=null;
			String usuario=null;
			SmpaotFormularioIngreso formularioIngreso=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_create_FormularioSalida: ***

			//TODO Completar asigancion campos para pruebas unitarias
			Long p1 = otId;
			String p2 = usuario;
			formularioIngreso=new SmpaotFormularioIngreso();
			otService.saveFormularioIngreso(formularioIngreso);
			Long p3 = formularioIngreso.getId();

//*** SM-APPBUILDER:USER-CONTENT:END ***
			id = otService.createFormularioSalida(
			p1 //otId
			,p2 //usuario
			,p3 //formularioIngreso
		);

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_valida_create_FormularioSalida: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			Assert.assertNotNull("Respuesta encontrada", id);
		} catch(Exception e){
			logger.error("Excepcion en createFormularioSalidaTest:", e);
			Assert.fail("Excepcion en createFormularioSalidaTest: "+e);
		}
	}
	

	@Test
	@Transactional
	@Rollback(true)
	public void crudRepuestosOtTest() {
		if(logger.isDebugEnabled())logger.debug("crudRepuestosOtTest:");
		
		SmpaotRepuestosOt repuestosOt1 = new SmpaotRepuestosOt();
		SmpaotRepuestosOt repuestosOt2 = new SmpaotRepuestosOt();
		
		//*********************************
		//Pruebas CRUD basico
		//*********************************		
		try {
			Long otId=null;
			LocalDateTime fecha=null;
			String usuario=null;
			String codigoRepuesto=null;
			String nombreRepuesto=null;
			Integer unidades=null;
			Double valorSinIva=null;
			Double valorIva=null;
			LocalDate fechaFinGarantia=null;
			String notas=null;
			Boolean adicional=null;
			Boolean aprobado=null;
			String evidencia=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_RepuestosOt: ***

			//TODO Completar asigancion campos para pruebas unitarias

//*** SM-APPBUILDER:USER-CONTENT:END ***
			repuestosOt1.setOtId(otId);
			repuestosOt1.setFecha(fecha);
			repuestosOt1.setUsuario(usuario);
			repuestosOt1.setCodigoRepuesto(codigoRepuesto);
			repuestosOt1.setNombreRepuesto(nombreRepuesto);
			repuestosOt1.setUnidades(unidades);
			repuestosOt1.setValorSinIva(valorSinIva);
			repuestosOt1.setValorIva(valorIva);
			repuestosOt1.setFechaFinGarantia(fechaFinGarantia);
			repuestosOt1.setNotas(notas);
			repuestosOt1.setAdicional(adicional);
			repuestosOt1.setAprobado(aprobado);
			repuestosOt1.setEvidencia(evidencia);

			repuestosOt2.setOtId(otId);
			repuestosOt2.setFecha(fecha);
			repuestosOt2.setUsuario(usuario);
			repuestosOt2.setCodigoRepuesto(codigoRepuesto);
			repuestosOt2.setNombreRepuesto(nombreRepuesto);
			repuestosOt2.setUnidades(unidades);
			repuestosOt2.setValorSinIva(valorSinIva);
			repuestosOt2.setValorIva(valorIva);
			repuestosOt2.setFechaFinGarantia(fechaFinGarantia);
			repuestosOt2.setNotas(notas);
			repuestosOt2.setAdicional(adicional);
			repuestosOt2.setAprobado(aprobado);
			repuestosOt2.setEvidencia(evidencia);

			otService.saveRepuestosOt(repuestosOt1);
			Assert.assertNotNull("save repuestosOt1:", repuestosOt1.getId());
			
			//Prueba update
			otService.saveRepuestosOt(repuestosOt1);
								
			repuestosOt1 = otService.getRepuestosOtById(repuestosOt1.getId());
			Assert.assertNotNull("Consulta por Id1:", repuestosOt1);
			
		} catch (SmException e) {
			logger.error("SmExcepcion en crud ", e);
			Assert.assertTrue("Excepcion en crud:", false);
		}
		//*********************************
		//Pruebas borrado
		//*********************************
		try{
			otService.deleteRepuestosOt(repuestosOt1.getId());	
			Assert.assertTrue("Borrado OK", true);	
		} catch (SmException e) {
			Assert.assertTrue("Excepcion en borrado crud:", false);
		}
		
		//*********************************
		//Pruebas errores
		//*********************************
		try {
			otService.deleteRepuestosOt(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de null en crud:", true);
		}
		
		try {
			otService.canDeleteRepuestosOt(null);
			Assert.assertTrue("Error: No genera excepcion por canDelete", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por canDelete null:", true);
		}
		
		try {
			otService.getRepuestosOtById(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de nullen crud:", true);
		}
			
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void findEntriesRepuestosOtTest() {
		if(logger.isDebugEnabled())logger.debug("findEntriesRepuestosOtTest:");
		
		try {
			List<FilterItem> filterList=new ArrayList<>();
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Filtro"));
			int count = otService.countRepuestosOt(filterList);
			Assert.assertTrue("Count", (count >= 0));
			
			List<SmpaotRepuestosOt> list = otService.findEntriesRepuestosOt(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesRepuestosOt", list);
			
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_ID, null, null));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumberList(FilterOtApi.FIELD_ID, Arrays.asList(new Long[]  {1L, 2L, 3L})));
			list = otService.findEntriesRepuestosOt(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesRepuestosOt", list);
			

			//Filtro NUMERO
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_OTID, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_OTID, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_OTID, 1L, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_OTID, 1L, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_OTID, 1L, FilterConditionNumberEnum.MORE_THAN_OR_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_OTID, 1L, FilterConditionNumberEnum.LESS_THAN_OR_EQUAL));
			list = otService.findEntriesRepuestosOt(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesRepuestosOt", list);

			//Filtro fecha DATETIME
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_FECHA, null, null));
			filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterOtApi.FIELD_FECHA, DateTimeUtils.now().minusHours(1), DateTimeUtils.now()));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHA, FilterConditionWithoutValues.TODAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHA, FilterConditionWithoutValues.FIRST_YESTERDAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHA, FilterConditionWithoutValues.THIS_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHA, FilterConditionWithoutValues.FIRST_LAST_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHA, FilterConditionWithoutValues.LAST_TWO_WEEKS));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHA, FilterConditionWithoutValues.THIS_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHA, FilterConditionWithoutValues.LAST_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHA, FilterConditionWithoutValues.THIS_YEAR));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHA, FilterConditionWithoutValues.NONE));
			list = otService.findEntriesRepuestosOt(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesRepuestosOt", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_USUARIO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_USUARIO, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_USUARIO, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_USUARIO, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_USUARIO, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesRepuestosOt(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesRepuestosOt", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_CODIGOREPUESTO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_CODIGOREPUESTO, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_CODIGOREPUESTO, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_CODIGOREPUESTO, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_CODIGOREPUESTO, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesRepuestosOt(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesRepuestosOt", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_NOMBREREPUESTO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_NOMBREREPUESTO, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_NOMBREREPUESTO, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_NOMBREREPUESTO, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_NOMBREREPUESTO, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesRepuestosOt(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesRepuestosOt", list);

			//Filtro NUMERO
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_UNIDADES, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_UNIDADES, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_UNIDADES, 1, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_UNIDADES, 1, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_UNIDADES, 1, FilterConditionNumberEnum.MORE_THAN_OR_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_UNIDADES, 1, FilterConditionNumberEnum.LESS_THAN_OR_EQUAL));
			list = otService.findEntriesRepuestosOt(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesRepuestosOt", list);

			//Filtro NUMERO
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_VALORSINIVA, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_VALORSINIVA, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_VALORSINIVA, 1.0, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_VALORSINIVA, 1.0, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_VALORSINIVA, 1.0, FilterConditionNumberEnum.MORE_THAN_OR_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_VALORSINIVA, 1.0, FilterConditionNumberEnum.LESS_THAN_OR_EQUAL));
			list = otService.findEntriesRepuestosOt(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesRepuestosOt", list);

			//Filtro NUMERO
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_VALORIVA, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_VALORIVA, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_VALORIVA, 1.0, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_VALORIVA, 1.0, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_VALORIVA, 1.0, FilterConditionNumberEnum.MORE_THAN_OR_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_VALORIVA, 1.0, FilterConditionNumberEnum.LESS_THAN_OR_EQUAL));
			list = otService.findEntriesRepuestosOt(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesRepuestosOt", list);
			
			//Filtro fecha DATE
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_FECHAFINGARANTIA, null, null));
			filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterOtApi.FIELD_FECHAFINGARANTIA, DateTimeUtils.now().minusHours(1), DateTimeUtils.now()));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAFINGARANTIA, FilterConditionWithoutValues.TODAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAFINGARANTIA, FilterConditionWithoutValues.FIRST_YESTERDAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAFINGARANTIA, FilterConditionWithoutValues.THIS_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAFINGARANTIA, FilterConditionWithoutValues.FIRST_LAST_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAFINGARANTIA, FilterConditionWithoutValues.LAST_TWO_WEEKS));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAFINGARANTIA, FilterConditionWithoutValues.THIS_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAFINGARANTIA, FilterConditionWithoutValues.LAST_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAFINGARANTIA, FilterConditionWithoutValues.THIS_YEAR));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAFINGARANTIA, FilterConditionWithoutValues.NONE));
			list = otService.findEntriesRepuestosOt(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesRepuestosOt", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_NOTAS, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_NOTAS, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_NOTAS, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_NOTAS, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_NOTAS, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesRepuestosOt(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesRepuestosOt", list);

			//Filtro BOOLEAN
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_ADICIONAL, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_ADICIONAL, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterOtApi.FIELD_ADICIONAL, true, FilterConditionBooleanEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterOtApi.FIELD_ADICIONAL, false, FilterConditionBooleanEnum.FIRST_NOT_EQUALS));
			list = otService.findEntriesRepuestosOt(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesRepuestosOt", list);
			

			//Filtro BOOLEAN
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_APROBADO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_APROBADO, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterOtApi.FIELD_APROBADO, true, FilterConditionBooleanEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterOtApi.FIELD_APROBADO, false, FilterConditionBooleanEnum.FIRST_NOT_EQUALS));
			list = otService.findEntriesRepuestosOt(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesRepuestosOt", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_EVIDENCIA, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_EVIDENCIA, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_EVIDENCIA, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_EVIDENCIA, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_EVIDENCIA, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesRepuestosOt(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesRepuestosOt", list);
			Assert.assertTrue("Consultas OK", true);	
		} catch (SmException e) {
			logger.error("SmException findEntriesRepuestosOt "+e);
			Assert.assertTrue("Falla findEntriesRepuestosOt:", false);
		}
	}	

	@Test
	@Transactional
	@Rollback(true)
	public void createRepuestosOtTest() {
		if(logger.isDebugEnabled())logger.debug("createRepuestosOtTest:");
		
		try{
			Long id = null;
			Long otId=null;
			String usuario=null;
			String codigoRepuesto=null;
			String nombreRepuesto=null;
			Integer unidades=null;
			Double valorSinIva=null;
			Double valorIva=null;
			String notas=null;
			Boolean adicional=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_create_RepuestosOt: ***

			//TODO Completar asigancion campos para pruebas unitarias
			Long p1 = otId;
			String p2 = usuario;
			String p3 = codigoRepuesto;
			String p4 = nombreRepuesto;
			Integer p5 = unidades;
			Double p6 = valorSinIva;
			Double p7 = valorIva;
			String p8 = notas;
			Boolean p9 = adicional;

//*** SM-APPBUILDER:USER-CONTENT:END ***
			id = otService.createRepuestosOt(
			p1 //otId
			,p2 //usuario
			,p3 //codigoRepuesto
			,p4 //nombreRepuesto
			,p5 //unidades
			,p6 //valorSinIva
			,p7 //valorIva
			,p8 //notas
			,p9 //adicional
		);

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_valida_create_RepuestosOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			Assert.assertNotNull("Respuesta encontrada", id);
		} catch(Exception e){
			logger.error("Excepcion en createRepuestosOtTest:", e);
			Assert.fail("Excepcion en createRepuestosOtTest: "+e);
		}
	}
	

	@Test
	@Transactional
	@Rollback(true)
	public void crudServiciosOtTest() {
		if(logger.isDebugEnabled())logger.debug("crudServiciosOtTest:");
		
		SmpaotServiciosOt serviciosOt1 = new SmpaotServiciosOt();
		SmpaotServiciosOt serviciosOt2 = new SmpaotServiciosOt();
		
		//*********************************
		//Pruebas CRUD basico
		//*********************************		
		try {
			Long otId=null;
			LocalDateTime fecha=null;
			String usuario=null;
			String codigoServicio=null;
			String nombreServicio=null;
			Double valorSinIva=null;
			Double valorIva=null;
			String notas=null;
			Boolean adicional=null;
			Boolean aprobado=null;
			Integer unidades=null;
			String evidencia=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_ServiciosOt: ***

			//TODO Completar asigancion campos para pruebas unitarias

//*** SM-APPBUILDER:USER-CONTENT:END ***
			serviciosOt1.setOtId(otId);
			serviciosOt1.setFecha(fecha);
			serviciosOt1.setUsuario(usuario);
			serviciosOt1.setCodigoServicio(codigoServicio);
			serviciosOt1.setNombreServicio(nombreServicio);
			serviciosOt1.setValorSinIva(valorSinIva);
			serviciosOt1.setValorIva(valorIva);
			serviciosOt1.setNotas(notas);
			serviciosOt1.setAdicional(adicional);
			serviciosOt1.setAprobado(aprobado);
			serviciosOt1.setUnidades(unidades);
			serviciosOt1.setEvidencia(evidencia);

			serviciosOt2.setOtId(otId);
			serviciosOt2.setFecha(fecha);
			serviciosOt2.setUsuario(usuario);
			serviciosOt2.setCodigoServicio(codigoServicio);
			serviciosOt2.setNombreServicio(nombreServicio);
			serviciosOt2.setValorSinIva(valorSinIva);
			serviciosOt2.setValorIva(valorIva);
			serviciosOt2.setNotas(notas);
			serviciosOt2.setAdicional(adicional);
			serviciosOt2.setAprobado(aprobado);
			serviciosOt2.setUnidades(unidades);
			serviciosOt2.setEvidencia(evidencia);

			otService.saveServiciosOt(serviciosOt1);
			Assert.assertNotNull("save serviciosOt1:", serviciosOt1.getId());
			
			//Prueba update
			otService.saveServiciosOt(serviciosOt1);
								
			serviciosOt1 = otService.getServiciosOtById(serviciosOt1.getId());
			Assert.assertNotNull("Consulta por Id1:", serviciosOt1);
			
		} catch (SmException e) {
			logger.error("SmExcepcion en crud ", e);
			Assert.assertTrue("Excepcion en crud:", false);
		}
		//*********************************
		//Pruebas borrado
		//*********************************
		try{
			otService.deleteServiciosOt(serviciosOt1.getId());	
			Assert.assertTrue("Borrado OK", true);	
		} catch (SmException e) {
			Assert.assertTrue("Excepcion en borrado crud:", false);
		}
		
		//*********************************
		//Pruebas errores
		//*********************************
		try {
			otService.deleteServiciosOt(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de null en crud:", true);
		}
		
		try {
			otService.canDeleteServiciosOt(null);
			Assert.assertTrue("Error: No genera excepcion por canDelete", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por canDelete null:", true);
		}
		
		try {
			otService.getServiciosOtById(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de nullen crud:", true);
		}
			
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void findEntriesServiciosOtTest() {
		if(logger.isDebugEnabled())logger.debug("findEntriesServiciosOtTest:");
		
		try {
			List<FilterItem> filterList=new ArrayList<>();
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Filtro"));
			int count = otService.countServiciosOt(filterList);
			Assert.assertTrue("Count", (count >= 0));
			
			List<SmpaotServiciosOt> list = otService.findEntriesServiciosOt(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesServiciosOt", list);
			
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_ID, null, null));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumberList(FilterOtApi.FIELD_ID, Arrays.asList(new Long[]  {1L, 2L, 3L})));
			list = otService.findEntriesServiciosOt(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesServiciosOt", list);
			

			//Filtro NUMERO
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_OTID, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_OTID, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_OTID, 1L, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_OTID, 1L, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_OTID, 1L, FilterConditionNumberEnum.MORE_THAN_OR_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_OTID, 1L, FilterConditionNumberEnum.LESS_THAN_OR_EQUAL));
			list = otService.findEntriesServiciosOt(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesServiciosOt", list);

			//Filtro fecha DATETIME
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_FECHA, null, null));
			filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterOtApi.FIELD_FECHA, DateTimeUtils.now().minusHours(1), DateTimeUtils.now()));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHA, FilterConditionWithoutValues.TODAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHA, FilterConditionWithoutValues.FIRST_YESTERDAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHA, FilterConditionWithoutValues.THIS_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHA, FilterConditionWithoutValues.FIRST_LAST_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHA, FilterConditionWithoutValues.LAST_TWO_WEEKS));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHA, FilterConditionWithoutValues.THIS_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHA, FilterConditionWithoutValues.LAST_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHA, FilterConditionWithoutValues.THIS_YEAR));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHA, FilterConditionWithoutValues.NONE));
			list = otService.findEntriesServiciosOt(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesServiciosOt", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_USUARIO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_USUARIO, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_USUARIO, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_USUARIO, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_USUARIO, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesServiciosOt(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesServiciosOt", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_CODIGOSERVICIO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_CODIGOSERVICIO, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_CODIGOSERVICIO, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_CODIGOSERVICIO, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_CODIGOSERVICIO, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesServiciosOt(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesServiciosOt", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_NOMBRESERVICIO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_NOMBRESERVICIO, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_NOMBRESERVICIO, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_NOMBRESERVICIO, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_NOMBRESERVICIO, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesServiciosOt(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesServiciosOt", list);

			//Filtro NUMERO
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_VALORSINIVA, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_VALORSINIVA, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_VALORSINIVA, 1.0, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_VALORSINIVA, 1.0, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_VALORSINIVA, 1.0, FilterConditionNumberEnum.MORE_THAN_OR_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_VALORSINIVA, 1.0, FilterConditionNumberEnum.LESS_THAN_OR_EQUAL));
			list = otService.findEntriesServiciosOt(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesServiciosOt", list);

			//Filtro NUMERO
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_VALORIVA, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_VALORIVA, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_VALORIVA, 1.0, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_VALORIVA, 1.0, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_VALORIVA, 1.0, FilterConditionNumberEnum.MORE_THAN_OR_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_VALORIVA, 1.0, FilterConditionNumberEnum.LESS_THAN_OR_EQUAL));
			list = otService.findEntriesServiciosOt(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesServiciosOt", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_NOTAS, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_NOTAS, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_NOTAS, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_NOTAS, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_NOTAS, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesServiciosOt(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesServiciosOt", list);

			//Filtro BOOLEAN
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_ADICIONAL, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_ADICIONAL, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterOtApi.FIELD_ADICIONAL, true, FilterConditionBooleanEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterOtApi.FIELD_ADICIONAL, false, FilterConditionBooleanEnum.FIRST_NOT_EQUALS));
			list = otService.findEntriesServiciosOt(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesServiciosOt", list);
			

			//Filtro BOOLEAN
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_APROBADO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_APROBADO, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterOtApi.FIELD_APROBADO, true, FilterConditionBooleanEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterOtApi.FIELD_APROBADO, false, FilterConditionBooleanEnum.FIRST_NOT_EQUALS));
			list = otService.findEntriesServiciosOt(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesServiciosOt", list);
			

			//Filtro NUMERO
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_UNIDADES, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_UNIDADES, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_UNIDADES, 1, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_UNIDADES, 1, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_UNIDADES, 1, FilterConditionNumberEnum.MORE_THAN_OR_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_UNIDADES, 1, FilterConditionNumberEnum.LESS_THAN_OR_EQUAL));
			list = otService.findEntriesServiciosOt(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesServiciosOt", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_EVIDENCIA, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_EVIDENCIA, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_EVIDENCIA, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_EVIDENCIA, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_EVIDENCIA, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesServiciosOt(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesServiciosOt", list);
			Assert.assertTrue("Consultas OK", true);	
		} catch (SmException e) {
			logger.error("SmException findEntriesServiciosOt "+e);
			Assert.assertTrue("Falla findEntriesServiciosOt:", false);
		}
	}	

	@Test
	@Transactional
	@Rollback(true)
	public void createServiciosOtTest() {
		if(logger.isDebugEnabled())logger.debug("createServiciosOtTest:");
		
		try{
			Long id = null;
			Long otId=null;
			String usuario=null;
			String codigoServicio=null;
			String nombreServicio=null;
			Double valorSinIva=null;
			Double valorIva=null;
			String notas=null;
			Boolean adicional=null;
			Integer unidades=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_create_ServiciosOt: ***

			//TODO Completar asigancion campos para pruebas unitarias
			Long p1 = otId;
			String p2 = usuario;
			String p3 = codigoServicio;
			String p4 = nombreServicio;
			Double p5 = valorSinIva;
			Double p6 = valorIva;
			String p7 = notas;
			Boolean p8 = adicional;
			Integer p9 = unidades;

//*** SM-APPBUILDER:USER-CONTENT:END ***
			id = otService.createServiciosOt(
			p1 //otId
			,p2 //usuario
			,p3 //codigoServicio
			,p4 //nombreServicio
			,p5 //valorSinIva
			,p6 //valorIva
			,p7 //notas
			,p8 //adicional
			,p9 //unidades
		);

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_content_valida_create_ServiciosOt: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
			Assert.assertNotNull("Respuesta encontrada", id);
		} catch(Exception e){
			logger.error("Excepcion en createServiciosOtTest:", e);
			Assert.fail("Excepcion en createServiciosOtTest: "+e);
		}
	}
	

	@Test
	@Transactional
	@Rollback(true)
	public void crudContratoTest() {
		if(logger.isDebugEnabled())logger.debug("crudContratoTest:");
		
		SmpaotContrato contrato1 = new SmpaotContrato();
		SmpaotContrato contrato2 = new SmpaotContrato();
		
		//*********************************
		//Pruebas CRUD basico
		//*********************************		
		try {
			String codigo=null;
			String descripcion=null;
			LocalDate fechaInicio=null;
			LocalDate fechaFin=null;
			Boolean activo=null;
			String correosNotificacion=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_Contrato: ***

			//TODO Completar asigancion campos para pruebas unitarias
			codigo = "COD1";
//*** SM-APPBUILDER:USER-CONTENT:END ***
			contrato1.setCodigo(codigo);
			contrato1.setDescripcion(descripcion);
			contrato1.setFechaInicio(fechaInicio);
			contrato1.setFechaFin(fechaFin);
			contrato1.setActivo(activo);
			contrato1.setCorreosNotificacion(correosNotificacion);

			contrato2.setCodigo(codigo);
			contrato2.setDescripcion(descripcion);
			contrato2.setFechaInicio(fechaInicio);
			contrato2.setFechaFin(fechaFin);
			contrato2.setActivo(activo);
			contrato2.setCorreosNotificacion(correosNotificacion);

			otService.saveContrato(contrato1);
			Assert.assertNotNull("save contrato1:", contrato1.getId());
			
			//Prueba update
			otService.saveContrato(contrato1);
								
			contrato1 = otService.getContratoById(contrato1.getId());
			Assert.assertNotNull("Consulta por Id1:", contrato1);
			
		} catch (SmException e) {
			logger.error("SmExcepcion en crud ", e);
			Assert.assertTrue("Excepcion en crud:", false);
		}
		//*********************************
		//Pruebas guardar entidad con mismo codigo
		//*********************************
		try{
			otService.saveContrato(contrato2);
			Assert.assertNotNull("save contrato2:", contrato2.getId());
		} catch (SmException e) {
			Assert.assertTrue("Excepcion por codigo unico:", true);
		}
		
		//*********************************
		//Pruebas borrado
		//*********************************
		try{
			otService.deleteContrato(contrato1.getId());	
			Assert.assertTrue("Borrado OK", true);	
		} catch (SmException e) {
			Assert.assertTrue("Excepcion en borrado crud:", false);
		}
		
		//*********************************
		//Pruebas errores
		//*********************************
		try {
			otService.deleteContrato(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de null en crud:", true);
		}
		
		try {
			otService.canDeleteContrato(null);
			Assert.assertTrue("Error: No genera excepcion por canDelete", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por canDelete null:", true);
		}
		
		try {
			otService.getContratoById(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de nullen crud:", true);
		}
			
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void findEntriesContratoTest() {
		if(logger.isDebugEnabled())logger.debug("findEntriesContratoTest:");
		
		try {
			List<FilterItem> filterList=new ArrayList<>();
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Filtro"));
			int count = otService.countContrato(filterList);
			Assert.assertTrue("Count", (count >= 0));
			
			List<SmpaotContrato> list = otService.findEntriesContrato(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesContrato", list);
			
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_ID, null, null));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumberList(FilterOtApi.FIELD_ID, Arrays.asList(new Long[]  {1L, 2L, 3L})));
			list = otService.findEntriesContrato(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesContrato", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_CODIGO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_CODIGO, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesContrato(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesContrato", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_DESCRIPCION, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_DESCRIPCION, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_DESCRIPCION, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_DESCRIPCION, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_DESCRIPCION, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesContrato(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesContrato", list);
			
			//Filtro fecha DATE
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_FECHAINICIO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterOtApi.FIELD_FECHAINICIO, DateTimeUtils.now().minusHours(1), DateTimeUtils.now()));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAINICIO, FilterConditionWithoutValues.TODAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAINICIO, FilterConditionWithoutValues.FIRST_YESTERDAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAINICIO, FilterConditionWithoutValues.THIS_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAINICIO, FilterConditionWithoutValues.FIRST_LAST_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAINICIO, FilterConditionWithoutValues.LAST_TWO_WEEKS));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAINICIO, FilterConditionWithoutValues.THIS_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAINICIO, FilterConditionWithoutValues.LAST_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAINICIO, FilterConditionWithoutValues.THIS_YEAR));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAINICIO, FilterConditionWithoutValues.NONE));
			list = otService.findEntriesContrato(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesContrato", list);
			
			//Filtro fecha DATE
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_FECHAFIN, null, null));
			filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterOtApi.FIELD_FECHAFIN, DateTimeUtils.now().minusHours(1), DateTimeUtils.now()));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAFIN, FilterConditionWithoutValues.TODAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAFIN, FilterConditionWithoutValues.FIRST_YESTERDAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAFIN, FilterConditionWithoutValues.THIS_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAFIN, FilterConditionWithoutValues.FIRST_LAST_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAFIN, FilterConditionWithoutValues.LAST_TWO_WEEKS));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAFIN, FilterConditionWithoutValues.THIS_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAFIN, FilterConditionWithoutValues.LAST_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAFIN, FilterConditionWithoutValues.THIS_YEAR));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_FECHAFIN, FilterConditionWithoutValues.NONE));
			list = otService.findEntriesContrato(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesContrato", list);

			//Filtro BOOLEAN
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_ACTIVO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_ACTIVO, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterOtApi.FIELD_ACTIVO, true, FilterConditionBooleanEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterOtApi.FIELD_ACTIVO, false, FilterConditionBooleanEnum.FIRST_NOT_EQUALS));
			list = otService.findEntriesContrato(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesContrato", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_CORREOSNOTIFICACION, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_CORREOSNOTIFICACION, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_CORREOSNOTIFICACION, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_CORREOSNOTIFICACION, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_CORREOSNOTIFICACION, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesContrato(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesContrato", list);
			Assert.assertTrue("Consultas OK", true);	
		} catch (SmException e) {
			logger.error("SmException findEntriesContrato "+e);
			Assert.assertTrue("Falla findEntriesContrato:", false);
		}
	}	

	@Test
	@Transactional
	@Rollback(true)
	public void crudPresupuestoTest() {
		if(logger.isDebugEnabled())logger.debug("crudPresupuestoTest:");
		
		SmpaotPresupuesto presupuesto1 = new SmpaotPresupuesto();
		SmpaotPresupuesto presupuesto2 = new SmpaotPresupuesto();
		
		//*********************************
		//Pruebas CRUD basico
		//*********************************		
		try {
			SmpaotContrato contrato=null;
			Long contratoId=null;
			SmpaotCategoriaPresupuesto categoria=null;
			SmpaotEntidad entidad=null;
			Long entidadId=null;
			SmpaotTaller taller=null;
			Long tallerId=null;
			Double valorPresupuesto=null;
			SmpaotEstadoPresupuesto estado=null;
			String notas=null;
			LocalDateTime ultimaActualizacion=null;
			Double valorCerrado=null;
			Double valorReservado=null;
			String mensajesSistema=null;
			Boolean alarmaGenerada=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_Presupuesto: ***
			contrato=new SmpaotContrato();
			contrato.setCodigo("CONTRATO1");
			otService.saveContrato(contrato);
			
			entidad=new SmpaotEntidad();
			entidad.setCodigo("ENTIDAD1");
			otService.saveEntidad(entidad);
			
			taller=new SmpaotTaller();
			taller.setCodigo("TALLER1");
			otService.saveTaller(taller);
			
			contratoId=contrato.getId();
			categoria = SmpaotCategoriaPresupuesto.ENTIDAD;
			entidadId=entidad.getId();
			tallerId=taller.getId();
			

//*** SM-APPBUILDER:USER-CONTENT:END ***
			presupuesto1.setContrato(contrato);
			presupuesto1.setContratoId(contratoId);
			presupuesto1.setCategoria(categoria);
			presupuesto1.setEntidad(entidad);
			presupuesto1.setEntidadId(entidadId);
			presupuesto1.setTaller(taller);
			presupuesto1.setTallerId(tallerId);
			presupuesto1.setValorPresupuesto(valorPresupuesto);
			presupuesto1.setEstado(estado);
			presupuesto1.setNotas(notas);
			presupuesto1.setUltimaActualizacion(ultimaActualizacion);
			presupuesto1.setValorCerrado(valorCerrado);
			presupuesto1.setValorReservado(valorReservado);
			presupuesto1.setMensajesSistema(mensajesSistema);
			presupuesto1.setAlarmaGenerada(alarmaGenerada);

			presupuesto2.setContrato(contrato);
			presupuesto2.setContratoId(contratoId);
			presupuesto2.setCategoria(categoria);
			presupuesto2.setEntidad(entidad);
			presupuesto2.setEntidadId(entidadId);
			presupuesto2.setTaller(taller);
			presupuesto2.setTallerId(tallerId);
			presupuesto2.setValorPresupuesto(valorPresupuesto);
			presupuesto2.setEstado(estado);
			presupuesto2.setNotas(notas);
			presupuesto2.setUltimaActualizacion(ultimaActualizacion);
			presupuesto2.setValorCerrado(valorCerrado);
			presupuesto2.setValorReservado(valorReservado);
			presupuesto2.setMensajesSistema(mensajesSistema);
			presupuesto2.setAlarmaGenerada(alarmaGenerada);

			otService.savePresupuesto(presupuesto1);
			Assert.assertNotNull("save presupuesto1:", presupuesto1.getId());
			
			//Prueba update
			otService.savePresupuesto(presupuesto1);
								
			presupuesto1 = otService.getPresupuestoById(presupuesto1.getId());
			Assert.assertNotNull("Consulta por Id1:", presupuesto1);
			
		} catch (SmException e) {
			logger.error("SmExcepcion en crud ", e);
			Assert.assertTrue("Excepcion en crud:", false);
		}
		//*********************************
		//Pruebas borrado
		//*********************************
		try{
			otService.deletePresupuesto(presupuesto1.getId());	
			Assert.assertTrue("Borrado OK", true);	
		} catch (SmException e) {
			Assert.assertTrue("Excepcion en borrado crud:", false);
		}
		
		//*********************************
		//Pruebas errores
		//*********************************
		try {
			otService.deletePresupuesto(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de null en crud:", true);
		}
		
		try {
			otService.canDeletePresupuesto(null);
			Assert.assertTrue("Error: No genera excepcion por canDelete", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por canDelete null:", true);
		}
		
		try {
			otService.getPresupuestoById(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de nullen crud:", true);
		}
			
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void findEntriesPresupuestoTest() {
		if(logger.isDebugEnabled())logger.debug("findEntriesPresupuestoTest:");
		
		try {
			List<FilterItem> filterList=new ArrayList<>();
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Filtro"));
			int count = otService.countPresupuesto(filterList);
			Assert.assertTrue("Count", (count >= 0));
			
			List<SmpaotPresupuesto> list = otService.findEntriesPresupuesto(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesPresupuesto", list);
			
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_ID, null, null));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumberList(FilterOtApi.FIELD_ID, Arrays.asList(new Long[]  {1L, 2L, 3L})));
			list = otService.findEntriesPresupuesto(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesPresupuesto", list);
			

			//Filtro ENTIDAD
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_CONTRATO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_CONTRATO, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterOtApi.FIELD_CONTRATO, 1L, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterOtApi.FIELD_CONTRATO, 2L, FilterConditionEntityEnum.FIRST_NOT_EQUALS));					
			list = otService.findEntriesPresupuesto(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesPresupuesto", list);
			

			//Filtro ENUM
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_CATEGORIA, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_CATEGORIA, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemEnumCode(FilterOtApi.FIELD_CATEGORIA, "ENTIDAD", FilterConditionEnumTypeEnum.FIRST_ONE_OR_MORE));
			filterList.add(FindEntriesUtil.getFilterItemEnumCode(FilterOtApi.FIELD_CATEGORIA, "ENTIDAD", FilterConditionEnumTypeEnum.FIRST_NOT_EQUALS));					
			list = otService.findEntriesPresupuesto(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesPresupuesto", list);
			

			//Filtro ENTIDAD
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_ENTIDAD, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_ENTIDAD, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterOtApi.FIELD_ENTIDAD, 1L, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterOtApi.FIELD_ENTIDAD, 2L, FilterConditionEntityEnum.FIRST_NOT_EQUALS));					
			list = otService.findEntriesPresupuesto(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesPresupuesto", list);
			

			//Filtro ENTIDAD
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_TALLER, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_TALLER, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterOtApi.FIELD_TALLER, 1L, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterOtApi.FIELD_TALLER, 2L, FilterConditionEntityEnum.FIRST_NOT_EQUALS));					
			list = otService.findEntriesPresupuesto(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesPresupuesto", list);
			

			//Filtro NUMERO
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_VALORPRESUPUESTO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_VALORPRESUPUESTO, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_VALORPRESUPUESTO, 1.0, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_VALORPRESUPUESTO, 1.0, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_VALORPRESUPUESTO, 1.0, FilterConditionNumberEnum.MORE_THAN_OR_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_VALORPRESUPUESTO, 1.0, FilterConditionNumberEnum.LESS_THAN_OR_EQUAL));
			list = otService.findEntriesPresupuesto(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesPresupuesto", list);

			//Filtro ENUM
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_ESTADO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_ESTADO, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemEnumCode(FilterOtApi.FIELD_ESTADO, "ACTIVO", FilterConditionEnumTypeEnum.FIRST_ONE_OR_MORE));
			filterList.add(FindEntriesUtil.getFilterItemEnumCode(FilterOtApi.FIELD_ESTADO, "ACTIVO", FilterConditionEnumTypeEnum.FIRST_NOT_EQUALS));					
			list = otService.findEntriesPresupuesto(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesPresupuesto", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_NOTAS, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_NOTAS, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_NOTAS, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_NOTAS, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_NOTAS, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesPresupuesto(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesPresupuesto", list);

			//Filtro fecha DATETIME
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_ULTIMAACTUALIZACION, null, null));
			filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterOtApi.FIELD_ULTIMAACTUALIZACION, DateTimeUtils.now().minusHours(1), DateTimeUtils.now()));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_ULTIMAACTUALIZACION, FilterConditionWithoutValues.TODAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_ULTIMAACTUALIZACION, FilterConditionWithoutValues.FIRST_YESTERDAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_ULTIMAACTUALIZACION, FilterConditionWithoutValues.THIS_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_ULTIMAACTUALIZACION, FilterConditionWithoutValues.FIRST_LAST_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_ULTIMAACTUALIZACION, FilterConditionWithoutValues.LAST_TWO_WEEKS));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_ULTIMAACTUALIZACION, FilterConditionWithoutValues.THIS_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_ULTIMAACTUALIZACION, FilterConditionWithoutValues.LAST_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_ULTIMAACTUALIZACION, FilterConditionWithoutValues.THIS_YEAR));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_ULTIMAACTUALIZACION, FilterConditionWithoutValues.NONE));
			list = otService.findEntriesPresupuesto(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesPresupuesto", list);
			

			//Filtro NUMERO
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_VALORCERRADO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_VALORCERRADO, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_VALORCERRADO, 1.0, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_VALORCERRADO, 1.0, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_VALORCERRADO, 1.0, FilterConditionNumberEnum.MORE_THAN_OR_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_VALORCERRADO, 1.0, FilterConditionNumberEnum.LESS_THAN_OR_EQUAL));
			list = otService.findEntriesPresupuesto(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesPresupuesto", list);

			//Filtro NUMERO
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_VALORRESERVADO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_VALORRESERVADO, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_VALORRESERVADO, 1.0, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_VALORRESERVADO, 1.0, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_VALORRESERVADO, 1.0, FilterConditionNumberEnum.MORE_THAN_OR_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterOtApi.FIELD_VALORRESERVADO, 1.0, FilterConditionNumberEnum.LESS_THAN_OR_EQUAL));
			list = otService.findEntriesPresupuesto(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesPresupuesto", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_MENSAJESSISTEMA, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_MENSAJESSISTEMA, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_MENSAJESSISTEMA, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_MENSAJESSISTEMA, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterOtApi.FIELD_MENSAJESSISTEMA, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = otService.findEntriesPresupuesto(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesPresupuesto", list);

			//Filtro BOOLEAN
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterOtApi.FIELD_ALARMAGENERADA, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterOtApi.FIELD_ALARMAGENERADA, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterOtApi.FIELD_ALARMAGENERADA, true, FilterConditionBooleanEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterOtApi.FIELD_ALARMAGENERADA, false, FilterConditionBooleanEnum.FIRST_NOT_EQUALS));
			list = otService.findEntriesPresupuesto(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesPresupuesto", list);
			
			Assert.assertTrue("Consultas OK", true);	
		} catch (SmException e) {
			logger.error("SmException findEntriesPresupuesto "+e);
			Assert.assertTrue("Falla findEntriesPresupuesto:", false);
		}
	}	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:customJunitMethods: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
