package com.ospinternational.sm.smpa.service.util.entidades;

import java.util.ArrayList;
import java.util.List;

import com.ospinternational.sm.exception.SmException;
import com.ospinternational.sm.api.datamodel.SmDataModelBaseColumnType;
import com.ospinternational.sm.api.datamodel.SmDataModelColumn;
import com.ospinternational.sm.api.datamodel.SmDataModelData;
import com.ospinternational.sm.api.datamodel.SmDataModelRelation;
import com.ospinternational.sm.api.datamodel.SmDataModelTable;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

/**
 * Utilitario que retorna estructura con modelo de datos del microservicio
 * @author OSP International
 *
 */
public class SmpaentEntidadesDataModelUtil {

	/**
	 * Retorna estructura con modleo de datos API y DB
	 * @param filter
	 * @return Modelo de datos
	 */
	public static SmDataModelData getSmDataModelData(String filter) throws SmException{
		SmDataModelData model = new SmDataModelData();
		
		List<SmDataModelTable> tables=new ArrayList<SmDataModelTable>();
		model.setTables(tables);
		List<SmDataModelColumn> columns = null;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		//*********************************************
		// Entidad Entidad 
		//*********************************************
		columns = new ArrayList<SmDataModelColumn>();
		tables.add(new SmDataModelTable(
				"Entidad", //name
				"Entidad", //nameApi;
				"smpaent_entidad", //nameDb;
				columns,
				"Entidad u Organismo con vehiculos" //description;
				));		
		columns.add(new SmDataModelColumn("id", "id", "n_id", SmDataModelBaseColumnType.LONG, "ID único del registro"));
		columns.add(new SmDataModelColumn("Borrado", null, "n_deleted", SmDataModelBaseColumnType.BOOLEAN, "Indicador de borrado logico. Si true entonces  el registro debe tomarse como borrado"));
		columns.add(new SmDataModelColumn("Código", "codigo", "s_codigo", SmDataModelBaseColumnType.STRING, "Codigo Unico", null));
		columns.add(new SmDataModelColumn("Nombre", "nombre", "s_nombre", SmDataModelBaseColumnType.STRING, "Nombre", null));

		//*********************************************
		// Entidad Vehiculo 
		//*********************************************
		columns = new ArrayList<SmDataModelColumn>();
		tables.add(new SmDataModelTable(
				"Vehiculos", //name
				"Vehiculo", //nameApi;
				"smpaent_vehiculo", //nameDb;
				columns,
				"Vehiculos" //description;
				));		
		columns.add(new SmDataModelColumn("id", "id", "n_id", SmDataModelBaseColumnType.LONG, "ID único del registro"));
		columns.add(new SmDataModelColumn("Borrado", null, "n_deleted", SmDataModelBaseColumnType.BOOLEAN, "Indicador de borrado logico. Si true entonces  el registro debe tomarse como borrado"));
		columns.add(new SmDataModelColumn("Placa", "placa", "s_placa", SmDataModelBaseColumnType.STRING, "Placa", null));
		columns.add(new SmDataModelColumn("Entidad", "entidad", "n_entidad_id", SmDataModelBaseColumnType.ENTITY, "Entidad", new SmDataModelRelation("Entidad", "smpaent_entidad", "n_id")));
		columns.add(new SmDataModelColumn("Alias", "alias", "s_alias", SmDataModelBaseColumnType.STRING, "Alias o Identificador Alterno", null));
		columns.add(new SmDataModelColumn("Marca", "marca", "s_marca", SmDataModelBaseColumnType.STRING, "Marca", null));
		columns.add(new SmDataModelColumn("Serie", "serie", "s_serie", SmDataModelBaseColumnType.STRING, "Serie", null));
		columns.add(new SmDataModelColumn("modelo", "modelo", "n_modelo", SmDataModelBaseColumnType.INTEGER, "Modelo", null));
		columns.add(new SmDataModelColumn("Clase", "claseVehiculo", "s_clasevehiculo", SmDataModelBaseColumnType.STRING, "Clase Vehiculo", null));
		columns.add(new SmDataModelColumn("Tipo Combustible", "tipoCombustible", "s_tipocombustible", SmDataModelBaseColumnType.STRING, "Tipo Combustible", null));
		columns.add(new SmDataModelColumn("Activo", "activo", "b_activo", SmDataModelBaseColumnType.BOOLEAN, "Activo", null));
		columns.add(new SmDataModelColumn("Creación", "creacion", "d_creacion", SmDataModelBaseColumnType.LOCALDATETIME, "Creacion", null));
		columns.add(new SmDataModelColumn("Inicio Servicio", "inicioServicio", "d_inicioservicio", SmDataModelBaseColumnType.LOCALDATE, "Fecha Inicio Servicio", null));
		columns.add(new SmDataModelColumn("Fin Servicio", "finServicio", "d_finservicio", SmDataModelBaseColumnType.LOCALDATE, "Fecha Fin Servicio", null));
		columns.add(new SmDataModelColumn("Observaciones", "observaciones", "s_observaciones", SmDataModelBaseColumnType.STRING, "Observaciones", null));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:end: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return model;		
	}

}
