package com.ospinternational.sm.smpa.service.util.reportes;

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
public class SmpadataReportesDataModelUtil {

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
		// Entidad Tema 
		//*********************************************
		columns = new ArrayList<SmDataModelColumn>();
		tables.add(new SmDataModelTable(
				"Tema", //name
				"Tema", //nameApi;
				"smpadata_tema", //nameDb;
				columns,
				"Tema de Notificación" //description;
				));		
		columns.add(new SmDataModelColumn("id", "id", "n_id", SmDataModelBaseColumnType.LONG, "ID único del registro"));
		columns.add(new SmDataModelColumn("Código", "codigo", "s_codigo", SmDataModelBaseColumnType.STRING, "Código", null));
		columns.add(new SmDataModelColumn("Nombre", "nombre", "s_nombre", SmDataModelBaseColumnType.STRING, "Nombre", null));
		columns.add(new SmDataModelColumn("Habilitado", "habilitado", "b_habilitado", SmDataModelBaseColumnType.BOOLEAN, "Habilitado", null));
		columns.add(new SmDataModelColumn("habilitadoPerfilAdministrador", "habilitadoPerfilAdministrador", "b_habilitadoperfiladministrador", SmDataModelBaseColumnType.BOOLEAN, "habilitadoPerfilAdministrador", null));
		columns.add(new SmDataModelColumn("habilitadoPerfilSupervisor", "habilitadoPerfilSupervisor", "b_habilitadoperfilsupervisor", SmDataModelBaseColumnType.BOOLEAN, "habilitadoPerfilSupervisor", null));
		columns.add(new SmDataModelColumn("habilitadoPerfilEntidad", "habilitadoPerfilEntidad", "b_habilitadoperfilentidad", SmDataModelBaseColumnType.BOOLEAN, "habilitadoPerfilEntidad", null));
		columns.add(new SmDataModelColumn("habilitadoPerfilTaller", "habilitadoPerfilTaller", "b_habilitadoperfiltaller", SmDataModelBaseColumnType.BOOLEAN, "habilitadoPerfilTaller", null));
		columns.add(new SmDataModelColumn("Habilitado Email", "habilitadoEmail", "b_habilitadoemail", SmDataModelBaseColumnType.BOOLEAN, "Habilitado Email", null));

		//*********************************************
		// Entidad SuscripcionTema 
		//*********************************************
		columns = new ArrayList<SmDataModelColumn>();
		tables.add(new SmDataModelTable(
				"Subscripción", //name
				"SuscripcionTema", //nameApi;
				"smpadata_suscripciontema", //nameDb;
				columns,
				"Subscripción a Tema" //description;
				));		
		columns.add(new SmDataModelColumn("id", "id", "n_id", SmDataModelBaseColumnType.LONG, "ID único del registro"));
		columns.add(new SmDataModelColumn("Tema", "tema", "n_tema_id", SmDataModelBaseColumnType.ENTITY, "Tema", new SmDataModelRelation("Tema", "smpadata_tema", "n_id")));
		columns.add(new SmDataModelColumn("Usuario", "usuarioId", "n_usuarioid", SmDataModelBaseColumnType.LONG, "Usuario", null));

		//*********************************************
		// Entidad Mensaje 
		//*********************************************
		columns = new ArrayList<SmDataModelColumn>();
		tables.add(new SmDataModelTable(
				"Mensaje", //name
				"Mensaje", //nameApi;
				"smpadata_mensaje", //nameDb;
				columns,
				"Mensaje de Notificación" //description;
				));		
		columns.add(new SmDataModelColumn("id", "id", "n_id", SmDataModelBaseColumnType.LONG, "ID único del registro"));
		columns.add(new SmDataModelColumn("Tema", "tema", "n_tema_id", SmDataModelBaseColumnType.ENTITY, "Tema", new SmDataModelRelation("Tema", "smpadata_tema", "n_id")));
		columns.add(new SmDataModelColumn("Asunto", "asunto", "s_asunto", SmDataModelBaseColumnType.STRING, "Asunto", null));
		columns.add(new SmDataModelColumn("Contenido", "contenido", "s_contenido", SmDataModelBaseColumnType.STRING, "Contenido", null));
		columns.add(new SmDataModelColumn("Fecha Envio", "fechaEnvio", "d_fechaenvio", SmDataModelBaseColumnType.LOCALDATETIME, "Fecha Envio", null));
		columns.add(new SmDataModelColumn("Creación", "creacion", "d_creacion", SmDataModelBaseColumnType.LOCALDATETIME, "Fecha Creación", null));
		columns.add(new SmDataModelColumn("Usuario Creación", "usuarioCreacion", "s_usuariocreacion", SmDataModelBaseColumnType.STRING, "Usuario Creación", null));
		columns.add(new SmDataModelColumn("Procesado", "procesado", "b_procesado", SmDataModelBaseColumnType.BOOLEAN, "Procesado", null));

		//*********************************************
		// Entidad Notificacion 
		//*********************************************
		columns = new ArrayList<SmDataModelColumn>();
		tables.add(new SmDataModelTable(
				"Notificación", //name
				"Notificacion", //nameApi;
				"smpadata_notificacion", //nameDb;
				columns,
				"Notificación" //description;
				));		
		columns.add(new SmDataModelColumn("id", "id", "n_id", SmDataModelBaseColumnType.LONG, "ID único del registro"));
		columns.add(new SmDataModelColumn("Mensaje", "mensaje", "n_mensaje_id", SmDataModelBaseColumnType.ENTITY, "Mensaje", new SmDataModelRelation("Mensaje", "smpadata_mensaje", "n_id")));
		columns.add(new SmDataModelColumn("Usuario", "usuarioId", "n_usuarioid", SmDataModelBaseColumnType.LONG, "Usuario", null));
		columns.add(new SmDataModelColumn("Fecha", "fecha", "d_fecha", SmDataModelBaseColumnType.LOCALDATETIME, "Fecha", null));
		columns.add(new SmDataModelColumn("Entregado", "entregado", "b_entregado", SmDataModelBaseColumnType.BOOLEAN, "Entregado", null));
		columns.add(new SmDataModelColumn("Fecha Entregado", "fechaEntregado", "d_fechaentregado", SmDataModelBaseColumnType.LOCALDATETIME, "Fecha Entregado", null));
		columns.add(new SmDataModelColumn("Leido", "leido", "b_leido", SmDataModelBaseColumnType.BOOLEAN, "Leido", null));
		columns.add(new SmDataModelColumn("Fecha Leido", "fechaLeido", "d_fechaleido", SmDataModelBaseColumnType.LOCALDATETIME, "Fecha Leido", null));

		//*********************************************
		// Entidad Reportes 
		//*********************************************
		columns = new ArrayList<SmDataModelColumn>();
		tables.add(new SmDataModelTable(
				"Reportes", //name
				"Reportes", //nameApi;
				"smpadata_reportes", //nameDb;
				columns,
				"Tabla para guardar y controlar la generación de reportes" //description;
				));		
		columns.add(new SmDataModelColumn("id", "id", "n_id", SmDataModelBaseColumnType.LONG, "ID único del registro"));
		columns.add(new SmDataModelColumn("Tipo", "tipo", "s_tipo", SmDataModelBaseColumnType.STRING, "Tipo de reporte", null));
		columns.add(new SmDataModelColumn("Parametros", "parametros", "s_parametros", SmDataModelBaseColumnType.STRING, "Filtros o parametros del reportes", null));
		columns.add(new SmDataModelColumn("Código", "codigo", "s_codigo", SmDataModelBaseColumnType.STRING, "Codigo unico del reporte", null));
		columns.add(new SmDataModelColumn("creación", "creacion", "d_creacion", SmDataModelBaseColumnType.LOCALDATETIME, "fecha creación del reporte", null));
		columns.add(new SmDataModelColumn("% avance", "avance", "n_avance", SmDataModelBaseColumnType.INTEGER, "Porcentaje de avance del reporte", null));
		columns.add(new SmDataModelColumn("Codigo Media", "codigoMedia", "s_codigomedia", SmDataModelBaseColumnType.STRING, "Codigo del Archivo en Media", null));
		columns.add(new SmDataModelColumn("Error", "error", "s_error", SmDataModelBaseColumnType.STRING, "Mensaje de error en caso de que ocurra", null));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:end: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return model;		
	}

}
