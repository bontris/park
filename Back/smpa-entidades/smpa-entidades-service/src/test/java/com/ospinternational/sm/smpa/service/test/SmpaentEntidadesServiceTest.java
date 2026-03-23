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
import com.ospinternational.sm.smpa.service.domain.entidades.SmpaentVehiculo;
import com.ospinternational.sm.smpa.service.domain.entidades.SmpaentEntidad;
import com.ospinternational.sm.smpa.service.bean.entidades.EntidadesService;
import com.ospinternational.sm.smpa.api.parameter.entidades.SmpaentEntidadCreateParameter;
import com.ospinternational.sm.smpa.api.defaults.enums.entidades.FilterEntidadesApi;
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


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Pruebas Unitarias
 * @author OSP International
 *
 */
@RunWith(SpringJUnit4ClassRunner.class)
@EnableAsync
@ContextConfiguration(classes={SmpaentEntidadesTestConfig.class})
@Rollback(true) //Si true no guarda datos en db
public class SmpaentEntidadesServiceTest 
{

	private final transient Logger logger = LoggerFactory.getLogger(getClass());
	
	@Autowired
	private EntidadesService entidadesService;
	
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
	public void crudEntidadTest() {
		if(logger.isDebugEnabled())logger.debug("crudEntidadTest:");
		
		SmpaentEntidad entidad1 = new SmpaentEntidad();
		SmpaentEntidad entidad2 = new SmpaentEntidad();
		
		//*********************************
		//Pruebas CRUD basico
		//*********************************		
		try {
			String codigo=null;
			String nombre=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_Entidad: ***
			codigo="ENTIDAD1";
//TODO
//*** SM-APPBUILDER:USER-CONTENT:END ***
			entidad1.setCodigo(codigo);
			entidad1.setNombre(nombre);

			entidad2.setCodigo(codigo);
			entidad2.setNombre(nombre);

			entidadesService.saveEntidad(entidad1);
			Assert.assertNotNull("save entidad1:", entidad1.getId());
			
			//Prueba update
			entidadesService.saveEntidad(entidad1);
								
			entidad1 = entidadesService.getEntidadById(entidad1.getId());
			Assert.assertNotNull("Consulta por Id1:", entidad1);
			
		} catch (SmException e) {
			logger.error("SmExcepcion en crud ", e);
			Assert.assertTrue("Excepcion en crud:", false);
		}
		//*********************************
		//Pruebas guardar entidad con mismo codigo
		//*********************************
		try{
			entidadesService.saveEntidad(entidad2);
			Assert.assertNotNull("save entidad2:", entidad2.getId());
		} catch (SmException e) {
			Assert.assertTrue("Excepcion por codigo unico:", true);
		}
		
		//*********************************
		//Pruebas borrado
		//*********************************
		try{
			entidadesService.deleteEntidad(entidad1.getId());	
			Assert.assertTrue("Borrado OK", true);	
		} catch (SmException e) {
			Assert.assertTrue("Excepcion en borrado crud:", false);
		}
		
		//*********************************
		//Pruebas errores
		//*********************************
		try {
			entidadesService.deleteEntidad(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de null en crud:", true);
		}
		
		try {
			entidadesService.canDeleteEntidad(null);
			Assert.assertTrue("Error: No genera excepcion por canDelete", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por canDelete null:", true);
		}
		
		try {
			entidadesService.getEntidadById(999999999L);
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
			int count = entidadesService.countEntidad(filterList);
			Assert.assertTrue("Count", (count >= 0));
			
			List<SmpaentEntidad> list = entidadesService.findEntriesEntidad(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesEntidad", list);
			
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterEntidadesApi.FIELD_ID, null, null));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterEntidadesApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterEntidadesApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumberList(FilterEntidadesApi.FIELD_ID, Arrays.asList(new Long[]  {1L, 2L, 3L})));
			list = entidadesService.findEntriesEntidad(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesEntidad", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterEntidadesApi.FIELD_CODIGO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterEntidadesApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterEntidadesApi.FIELD_CODIGO, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterEntidadesApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterEntidadesApi.FIELD_CODIGO, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = entidadesService.findEntriesEntidad(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesEntidad", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterEntidadesApi.FIELD_NOMBRE, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterEntidadesApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterEntidadesApi.FIELD_NOMBRE, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterEntidadesApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterEntidadesApi.FIELD_NOMBRE, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = entidadesService.findEntriesEntidad(filterList, FindEntriesUtil.getPagination(10));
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
			
			codigo="POL";
			
			String p1 = codigo;
			String p2 = nombre;

//*** SM-APPBUILDER:USER-CONTENT:END ***
			id = entidadesService.createEntidad(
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
	public void crudVehiculoTest() {
		if(logger.isDebugEnabled())logger.debug("crudVehiculoTest:");
		
		SmpaentVehiculo vehiculo1 = new SmpaentVehiculo();
		SmpaentVehiculo vehiculo2 = new SmpaentVehiculo();
		
		//*********************************
		//Pruebas CRUD basico
		//*********************************		
		try {
			String placa=null;
			SmpaentEntidad entidad=null;
			Long entidadId=null;
			String alias=null;
			String marca=null;
			String serie=null;
			Integer modelo=null;
			String claseVehiculo=null;
			String tipoCombustible=null;
			Boolean activo=null;
			LocalDateTime creacion=null;
			LocalDate inicioServicio=null;
			LocalDate finServicio=null;
			String observaciones=null;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:test_crud_Vehiculo: ***
			placa="PLACA1";
			marca="MARCA1";
			serie="SERIE1";			
			
			entidad = new SmpaentEntidad();	
			entidad.setCodigo("ENTIDAD1");
			entidadesService.saveEntidad(entidad );		
			
			entidadId=entidad.getId();
//TODO
//*** SM-APPBUILDER:USER-CONTENT:END ***
			vehiculo1.setPlaca(placa);
			vehiculo1.setEntidad(entidad);
			vehiculo1.setEntidadId(entidadId);
			vehiculo1.setAlias(alias);
			vehiculo1.setMarca(marca);
			vehiculo1.setSerie(serie);
			vehiculo1.setModelo(modelo);
			vehiculo1.setClaseVehiculo(claseVehiculo);
			vehiculo1.setTipoCombustible(tipoCombustible);
			vehiculo1.setActivo(activo);
			vehiculo1.setCreacion(creacion);
			vehiculo1.setInicioServicio(inicioServicio);
			vehiculo1.setFinServicio(finServicio);
			vehiculo1.setObservaciones(observaciones);

			vehiculo2.setPlaca(placa);
			vehiculo2.setEntidad(entidad);
			vehiculo2.setEntidadId(entidadId);
			vehiculo2.setAlias(alias);
			vehiculo2.setMarca(marca);
			vehiculo2.setSerie(serie);
			vehiculo2.setModelo(modelo);
			vehiculo2.setClaseVehiculo(claseVehiculo);
			vehiculo2.setTipoCombustible(tipoCombustible);
			vehiculo2.setActivo(activo);
			vehiculo2.setCreacion(creacion);
			vehiculo2.setInicioServicio(inicioServicio);
			vehiculo2.setFinServicio(finServicio);
			vehiculo2.setObservaciones(observaciones);

			entidadesService.saveVehiculo(vehiculo1);
			Assert.assertNotNull("save vehiculo1:", vehiculo1.getId());
			
			//Prueba update
			entidadesService.saveVehiculo(vehiculo1);
								
			vehiculo1 = entidadesService.getVehiculoById(vehiculo1.getId());
			Assert.assertNotNull("Consulta por Id1:", vehiculo1);
			
		} catch (SmException e) {
			logger.error("SmExcepcion en crud ", e);
			Assert.assertTrue("Excepcion en crud:", false);
		}
		//*********************************
		//Pruebas guardar entidad con mismo codigo
		//*********************************
		try{
			entidadesService.saveVehiculo(vehiculo2);
			Assert.assertNotNull("save vehiculo2:", vehiculo2.getId());
		} catch (SmException e) {
			Assert.assertTrue("Excepcion por codigo unico:", true);
		}
		
		//*********************************
		//Pruebas borrado
		//*********************************
		try{
			entidadesService.deleteVehiculo(vehiculo1.getId());	
			Assert.assertTrue("Borrado OK", true);	
		} catch (SmException e) {
			Assert.assertTrue("Excepcion en borrado crud:", false);
		}
		
		//*********************************
		//Pruebas errores
		//*********************************
		try {
			entidadesService.deleteVehiculo(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de null en crud:", true);
		}
		
		try {
			entidadesService.canDeleteVehiculo(null);
			Assert.assertTrue("Error: No genera excepcion por canDelete", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por canDelete null:", true);
		}
		
		try {
			entidadesService.getVehiculoById(999999999L);
			Assert.assertTrue("Error: No genera excepcion por borrado", false);
		} catch (SmException e1) {
			Assert.assertTrue("Excepcion por borrado de nullen crud:", true);
		}
			
	}	
			

	@Test
	@Transactional
	@Rollback(true)
	public void findEntriesVehiculoTest() {
		if(logger.isDebugEnabled())logger.debug("findEntriesVehiculoTest:");
		
		try {
			List<FilterItem> filterList=new ArrayList<>();
			filterList.add(FindEntriesUtil.getFilterItemCommonFilter("Filtro"));
			int count = entidadesService.countVehiculo(filterList);
			Assert.assertTrue("Count", (count >= 0));
			
			List<SmpaentVehiculo> list = entidadesService.findEntriesVehiculo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesVehiculo", list);
			
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterEntidadesApi.FIELD_ID, null, null));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterEntidadesApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterEntidadesApi.FIELD_ID, 1, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumberList(FilterEntidadesApi.FIELD_ID, Arrays.asList(new Long[]  {1L, 2L, 3L})));
			list = entidadesService.findEntriesVehiculo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesVehiculo", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterEntidadesApi.FIELD_PLACA, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterEntidadesApi.FIELD_PLACA, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterEntidadesApi.FIELD_PLACA, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterEntidadesApi.FIELD_PLACA, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterEntidadesApi.FIELD_PLACA, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = entidadesService.findEntriesVehiculo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesVehiculo", list);

			//Filtro ENTIDAD
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterEntidadesApi.FIELD_ENTIDAD, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterEntidadesApi.FIELD_ENTIDAD, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterEntidadesApi.FIELD_ENTIDAD, 1L, FilterConditionEntityEnum.FIRST_ONE_OR_MORE));
			filterList.add(FindEntriesUtil.getFilterItemEntityId(FilterEntidadesApi.FIELD_ENTIDAD, 2L, FilterConditionEntityEnum.FIRST_NOT_EQUALS));					
			list = entidadesService.findEntriesVehiculo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesVehiculo", list);
			

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterEntidadesApi.FIELD_ALIAS, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterEntidadesApi.FIELD_ALIAS, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterEntidadesApi.FIELD_ALIAS, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterEntidadesApi.FIELD_ALIAS, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterEntidadesApi.FIELD_ALIAS, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = entidadesService.findEntriesVehiculo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesVehiculo", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterEntidadesApi.FIELD_MARCA, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterEntidadesApi.FIELD_MARCA, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterEntidadesApi.FIELD_MARCA, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterEntidadesApi.FIELD_MARCA, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterEntidadesApi.FIELD_MARCA, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = entidadesService.findEntriesVehiculo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesVehiculo", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterEntidadesApi.FIELD_SERIE, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterEntidadesApi.FIELD_SERIE, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterEntidadesApi.FIELD_SERIE, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterEntidadesApi.FIELD_SERIE, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterEntidadesApi.FIELD_SERIE, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = entidadesService.findEntriesVehiculo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesVehiculo", list);

			//Filtro NUMERO
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterEntidadesApi.FIELD_MODELO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterEntidadesApi.FIELD_MODELO, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterEntidadesApi.FIELD_MODELO, 1, FilterConditionNumberEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterEntidadesApi.FIELD_MODELO, 1, FilterConditionNumberEnum.FIRST_NOT_EQUALS));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterEntidadesApi.FIELD_MODELO, 1, FilterConditionNumberEnum.MORE_THAN_OR_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemNumber(FilterEntidadesApi.FIELD_MODELO, 1, FilterConditionNumberEnum.LESS_THAN_OR_EQUAL));
			list = entidadesService.findEntriesVehiculo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesVehiculo", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterEntidadesApi.FIELD_CLASEVEHICULO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterEntidadesApi.FIELD_CLASEVEHICULO, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterEntidadesApi.FIELD_CLASEVEHICULO, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterEntidadesApi.FIELD_CLASEVEHICULO, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterEntidadesApi.FIELD_CLASEVEHICULO, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = entidadesService.findEntriesVehiculo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesVehiculo", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterEntidadesApi.FIELD_TIPOCOMBUSTIBLE, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterEntidadesApi.FIELD_TIPOCOMBUSTIBLE, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterEntidadesApi.FIELD_TIPOCOMBUSTIBLE, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterEntidadesApi.FIELD_TIPOCOMBUSTIBLE, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterEntidadesApi.FIELD_TIPOCOMBUSTIBLE, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = entidadesService.findEntriesVehiculo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesVehiculo", list);

			//Filtro BOOLEAN
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterEntidadesApi.FIELD_ACTIVO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterEntidadesApi.FIELD_ACTIVO, FilterConditionWithoutValues.NONE));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterEntidadesApi.FIELD_ACTIVO, true, FilterConditionBooleanEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemBoolean(FilterEntidadesApi.FIELD_ACTIVO, false, FilterConditionBooleanEnum.FIRST_NOT_EQUALS));
			list = entidadesService.findEntriesVehiculo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesVehiculo", list);
			

			//Filtro fecha DATETIME
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterEntidadesApi.FIELD_CREACION, null, null));
			filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterEntidadesApi.FIELD_CREACION, DateTimeUtils.now().minusHours(1), DateTimeUtils.now()));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterEntidadesApi.FIELD_CREACION, FilterConditionWithoutValues.TODAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterEntidadesApi.FIELD_CREACION, FilterConditionWithoutValues.FIRST_YESTERDAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterEntidadesApi.FIELD_CREACION, FilterConditionWithoutValues.THIS_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterEntidadesApi.FIELD_CREACION, FilterConditionWithoutValues.FIRST_LAST_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterEntidadesApi.FIELD_CREACION, FilterConditionWithoutValues.LAST_TWO_WEEKS));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterEntidadesApi.FIELD_CREACION, FilterConditionWithoutValues.THIS_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterEntidadesApi.FIELD_CREACION, FilterConditionWithoutValues.LAST_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterEntidadesApi.FIELD_CREACION, FilterConditionWithoutValues.THIS_YEAR));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterEntidadesApi.FIELD_CREACION, FilterConditionWithoutValues.NONE));
			list = entidadesService.findEntriesVehiculo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesVehiculo", list);
			
			
			//Filtro fecha DATE
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterEntidadesApi.FIELD_INICIOSERVICIO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterEntidadesApi.FIELD_INICIOSERVICIO, DateTimeUtils.now().minusHours(1), DateTimeUtils.now()));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterEntidadesApi.FIELD_INICIOSERVICIO, FilterConditionWithoutValues.TODAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterEntidadesApi.FIELD_INICIOSERVICIO, FilterConditionWithoutValues.FIRST_YESTERDAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterEntidadesApi.FIELD_INICIOSERVICIO, FilterConditionWithoutValues.THIS_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterEntidadesApi.FIELD_INICIOSERVICIO, FilterConditionWithoutValues.FIRST_LAST_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterEntidadesApi.FIELD_INICIOSERVICIO, FilterConditionWithoutValues.LAST_TWO_WEEKS));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterEntidadesApi.FIELD_INICIOSERVICIO, FilterConditionWithoutValues.THIS_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterEntidadesApi.FIELD_INICIOSERVICIO, FilterConditionWithoutValues.LAST_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterEntidadesApi.FIELD_INICIOSERVICIO, FilterConditionWithoutValues.THIS_YEAR));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterEntidadesApi.FIELD_INICIOSERVICIO, FilterConditionWithoutValues.NONE));
			list = entidadesService.findEntriesVehiculo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesVehiculo", list);
			
			//Filtro fecha DATE
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterEntidadesApi.FIELD_FINSERVICIO, null, null));
			filterList.add(FindEntriesUtil.getFilterItemDateTimeBetween(FilterEntidadesApi.FIELD_FINSERVICIO, DateTimeUtils.now().minusHours(1), DateTimeUtils.now()));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterEntidadesApi.FIELD_FINSERVICIO, FilterConditionWithoutValues.TODAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterEntidadesApi.FIELD_FINSERVICIO, FilterConditionWithoutValues.FIRST_YESTERDAY));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterEntidadesApi.FIELD_FINSERVICIO, FilterConditionWithoutValues.THIS_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterEntidadesApi.FIELD_FINSERVICIO, FilterConditionWithoutValues.FIRST_LAST_WEEK));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterEntidadesApi.FIELD_FINSERVICIO, FilterConditionWithoutValues.LAST_TWO_WEEKS));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterEntidadesApi.FIELD_FINSERVICIO, FilterConditionWithoutValues.THIS_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterEntidadesApi.FIELD_FINSERVICIO, FilterConditionWithoutValues.LAST_MONTH));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterEntidadesApi.FIELD_FINSERVICIO, FilterConditionWithoutValues.THIS_YEAR));
			filterList.add(FindEntriesUtil.getFilterItemWithoutValue(FilterEntidadesApi.FIELD_FINSERVICIO, FilterConditionWithoutValues.NONE));
			list = entidadesService.findEntriesVehiculo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesVehiculo", list);

			//Filtro STRING
			filterList=new ArrayList<>();
			filterList.add(new FilterItem(FilterEntidadesApi.FIELD_OBSERVACIONES, null, null));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterEntidadesApi.FIELD_OBSERVACIONES, "", FilterConditionStringEnum.FIRST_EQUAL));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterEntidadesApi.FIELD_OBSERVACIONES, "", FilterConditionStringEnum.NONE));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterEntidadesApi.FIELD_OBSERVACIONES, "", FilterConditionStringEnum.FIRST_CONTAINS));
			filterList.add(FindEntriesUtil.getFilterItemString(FilterEntidadesApi.FIELD_OBSERVACIONES, "", FilterConditionStringEnum.FIRST_NOT_CONTAINS));
			list = entidadesService.findEntriesVehiculo(filterList, FindEntriesUtil.getPagination(10));
			Assert.assertNotNull("findEntriesVehiculo", list);
			Assert.assertTrue("Consultas OK", true);	
		} catch (SmException e) {
			logger.error("SmException findEntriesVehiculo "+e);
			Assert.assertTrue("Falla findEntriesVehiculo:", false);
		}
	}	
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:customJunitMethods: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
