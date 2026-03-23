package com.ospinternational.sm.smpa.service.util.media;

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
public class SmpamedMediaDataModelUtil {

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
		// Entidad Archivo 
		//*********************************************
		columns = new ArrayList<SmDataModelColumn>();
		tables.add(new SmDataModelTable(
				"Archivo", //name
				"Archivo", //nameApi;
				"smpamed_archivo", //nameDb;
				columns,
				"Archivo" //description;
				));		
		columns.add(new SmDataModelColumn("id", "id", "n_id", SmDataModelBaseColumnType.LONG, "ID único del registro"));
		columns.add(new SmDataModelColumn("Nombre", "nombre", "s_nombre", SmDataModelBaseColumnType.STRING, "Nombre archivo", null));
		columns.add(new SmDataModelColumn("Código", "codigo", "s_codigo", SmDataModelBaseColumnType.STRING, "Codigo Unico", null));
		columns.add(new SmDataModelColumn("Tipo", "tipo", "s_tipo", SmDataModelBaseColumnType.STRING, "Tipo del archivo (MIME Type)", null));
		columns.add(new SmDataModelColumn("Público", "publico", "b_publico", SmDataModelBaseColumnType.BOOLEAN, "Archivo es publico. Se puede descargar sin autenticacion", null));
		columns.add(new SmDataModelColumn("Descripción", "descripcion", "s_descripcion", SmDataModelBaseColumnType.STRING, "Descripcion", null));
		columns.add(new SmDataModelColumn("Usuario", "usuario", "s_usuario", SmDataModelBaseColumnType.STRING, "Usuario que sube el archivo", null));
		columns.add(new SmDataModelColumn("Ruta", "ruta", "s_ruta", SmDataModelBaseColumnType.STRING, "Ruta relativa del archivo", null));
		columns.add(new SmDataModelColumn("Creación", "creacion", "d_creacion", SmDataModelBaseColumnType.LOCALDATETIME, "Fecha y hora carga archivo", null));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:end: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return model;		
	}

}
