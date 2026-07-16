package com.ospinternational.sm.smpa.service.util.seguridad;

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
public class SmpasegSeguridadDataModelUtil {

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
		// Entidad Dominio 
		//*********************************************
		columns = new ArrayList<SmDataModelColumn>();
		tables.add(new SmDataModelTable(
				"Dominio", //name
				"Dominio", //nameApi;
				"smpaseg_dominio", //nameDb;
				columns,
				"Dominio o Tenant" //description;
				));		
		columns.add(new SmDataModelColumn("id", "id", "n_id", SmDataModelBaseColumnType.LONG, "ID único del registro"));
		columns.add(new SmDataModelColumn("Nombre", "nombre", "s_nombre", SmDataModelBaseColumnType.STRING, "Nombre", null));
		columns.add(new SmDataModelColumn("Habilitao", "habilitado", "b_habilitado", SmDataModelBaseColumnType.BOOLEAN, "Habilitado", null));
		columns.add(new SmDataModelColumn("Código", "codigo", "s_codigo", SmDataModelBaseColumnType.STRING, "Codigo Unico", null));

		//*********************************************
		// Entidad Rol 
		//*********************************************
		columns = new ArrayList<SmDataModelColumn>();
		tables.add(new SmDataModelTable(
				"Perfil", //name
				"Rol", //nameApi;
				"smpaseg_rol", //nameDb;
				columns,
				"Roles o Perfiles de usuario del sistema SMPA" //description;
				));		
		columns.add(new SmDataModelColumn("id", "id", "n_id", SmDataModelBaseColumnType.LONG, "ID único del registro"));
		columns.add(new SmDataModelColumn("Borrado", null, "n_deleted", SmDataModelBaseColumnType.BOOLEAN, "Indicador de borrado logico. Si true entonces  el registro debe tomarse como borrado"));
		columns.add(new SmDataModelColumn("Codigo", "codigo", "s_codigo", SmDataModelBaseColumnType.STRING, "Codigo del Rol", null));
		columns.add(new SmDataModelColumn("Nombre", "nombre", "s_nombre", SmDataModelBaseColumnType.STRING, "Nombre del rol de usuario", null));
		columns.add(new SmDataModelColumn("Categoria", "categoria", "e_categoria", SmDataModelBaseColumnType.ENUM, "Categoria", null));
		columns.add(new SmDataModelColumn("Nivel", "nivel", "n_nivel", SmDataModelBaseColumnType.INTEGER, "Nivel de jerarquia", null));
		columns.add(new SmDataModelColumn("Descripcion", "descripcion", "s_descripcion", SmDataModelBaseColumnType.STRING, "Descripción del Rol", null));
		columns.add(new SmDataModelColumn("Ultimo Cambio", "ultimoCambio", "d_ultimocambio", SmDataModelBaseColumnType.LOCALDATETIME, "fecha ultimo cambio en el registro", null));
		columns.add(new SmDataModelColumn("Creación", "creacion", "d_creacion", SmDataModelBaseColumnType.LOCALDATETIME, "Fecha de Creación", null));

		//*********************************************
		// Entidad Organizacion 
		//*********************************************
		columns = new ArrayList<SmDataModelColumn>();
		tables.add(new SmDataModelTable(
				"Organización", //name
				"Organizacion", //nameApi;
				"smpaseg_organizacion", //nameDb;
				columns,
				"Organización o Empresa" //description;
				));		
		columns.add(new SmDataModelColumn("id", "id", "n_id", SmDataModelBaseColumnType.LONG, "ID único del registro"));
		columns.add(new SmDataModelColumn("Borrado", null, "n_deleted", SmDataModelBaseColumnType.BOOLEAN, "Indicador de borrado logico. Si true entonces  el registro debe tomarse como borrado"));
		columns.add(new SmDataModelColumn("Código", "codigo", "s_codigo", SmDataModelBaseColumnType.STRING, "Codigo Unico", null));
		columns.add(new SmDataModelColumn("Nombre", "nombre", "s_nombre", SmDataModelBaseColumnType.STRING, "Nombre", null));
		columns.add(new SmDataModelColumn("Categoria", "categoria", "e_categoria", SmDataModelBaseColumnType.ENUM, "Categoria Organizacion - Debe coincidrr con los roles", null));
		columns.add(new SmDataModelColumn("Categoria taller", "categoriaTaller", "n_categoriataller_id", SmDataModelBaseColumnType.ENTITY, "Categoria del taller. Permite crear listas de repuestos", new SmDataModelRelation("Categoria taller", "smpaseg_categoriataller", "n_id")));
		columns.add(new SmDataModelColumn("Logo", "logo", "s_logo", SmDataModelBaseColumnType.STRING, "Ruta para descargar logo", null));
		columns.add(new SmDataModelColumn("Email contacto", "email", "s_email", SmDataModelBaseColumnType.STRING, "Email contacto", null));
		columns.add(new SmDataModelColumn("Dirección", "direccion", "s_direccion", SmDataModelBaseColumnType.STRING, "Direccion", null));
		columns.add(new SmDataModelColumn("NIT", "nit", "s_nit", SmDataModelBaseColumnType.STRING, "NIT", null));
		columns.add(new SmDataModelColumn("Observaciones", "observaciones", "s_observaciones", SmDataModelBaseColumnType.STRING, "Observaciones", null));

		//*********************************************
		// Entidad Usuario 
		//*********************************************
		columns = new ArrayList<SmDataModelColumn>();
		tables.add(new SmDataModelTable(
				"Usuario", //name
				"Usuario", //nameApi;
				"smpaseg_usuario", //nameDb;
				columns,
				"Usuario del sistema SMPA" //description;
				));		
		columns.add(new SmDataModelColumn("id", "id", "n_id", SmDataModelBaseColumnType.LONG, "ID único del registro"));
		columns.add(new SmDataModelColumn("Borrado", null, "n_deleted", SmDataModelBaseColumnType.BOOLEAN, "Indicador de borrado logico. Si true entonces  el registro debe tomarse como borrado"));
		columns.add(new SmDataModelColumn("Correo Electronico", "email", "s_email", SmDataModelBaseColumnType.STRING, "Correo Electronico que corresponde al nombre de usuario", null));
		columns.add(new SmDataModelColumn("Rol", "rol", "n_rol_id", SmDataModelBaseColumnType.ENTITY, "Rol asignado al usuario", new SmDataModelRelation("Perfil", "smpaseg_rol", "n_id")));
		columns.add(new SmDataModelColumn("Organización", "organizacion", "n_organizacion_id", SmDataModelBaseColumnType.ENTITY, "Organizacion o Empresa", new SmDataModelRelation("Organización", "smpaseg_organizacion", "n_id")));
		columns.add(new SmDataModelColumn("Contraseña", "password", "s_password", SmDataModelBaseColumnType.STRING, "Contraseña", null));
		columns.add(new SmDataModelColumn("habilitar", "habilitar", "b_habilitar", SmDataModelBaseColumnType.BOOLEAN, "Desactivar/Activar Usuario: checkbox.", null));
		columns.add(new SmDataModelColumn("Nombre", "nombre", "s_nombre", SmDataModelBaseColumnType.STRING, "Nombre del Usuario", null));
		columns.add(new SmDataModelColumn("Apellidos", "apellidos", "s_apellidos", SmDataModelBaseColumnType.STRING, "Apellidos del usuario", null));
		columns.add(new SmDataModelColumn("Celular", "celular", "s_celular", SmDataModelBaseColumnType.STRING, "Numero de celular del usuario", null));
		columns.add(new SmDataModelColumn("Fecha Expiracion Password", "expiraPassword", "d_expirapassword", SmDataModelBaseColumnType.LOCALDATETIME, "Fecha Expiracion de contraseña", null));
		columns.add(new SmDataModelColumn("Fecha de Actualizacion", "fechaActualizacion", "d_fechaactualizacion", SmDataModelBaseColumnType.LOCALDATETIME, "Fecha de Actualizacion", null));
		columns.add(new SmDataModelColumn("Fecha de creacion", "fechaCreacion", "d_fechacreacion", SmDataModelBaseColumnType.LOCALDATETIME, "Fecha de creacion", null));
		columns.add(new SmDataModelColumn("Area", "area", "s_area", SmDataModelBaseColumnType.STRING, "Area de la compañia a la que pertenece el usuario", null));
		columns.add(new SmDataModelColumn("Dominio", "dominio", "n_dominio_id", SmDataModelBaseColumnType.ENTITY, "Dominio o Tenant", new SmDataModelRelation("Dominio", "smpaseg_dominio", "n_id")));
		columns.add(new SmDataModelColumn("Push Key", "pushKey", "s_pushkey", SmDataModelBaseColumnType.STRING, "Key para notificaciones push", null));

		//*********************************************
		// Entidad Permiso 
		//*********************************************
		columns = new ArrayList<SmDataModelColumn>();
		tables.add(new SmDataModelTable(
				"Permiso", //name
				"Permiso", //nameApi;
				"smpaseg_permiso", //nameDb;
				columns,
				"Permiso del microservicio seguridad SMPA" //description;
				));		
		columns.add(new SmDataModelColumn("id", "id", "n_id", SmDataModelBaseColumnType.LONG, "ID único del registro"));
		columns.add(new SmDataModelColumn("Código", "codigo", "s_codigo", SmDataModelBaseColumnType.STRING, "Código para la entidad Permiso - SMPA", null));
		columns.add(new SmDataModelColumn("Descripción", "descripcion", "s_descripcion", SmDataModelBaseColumnType.STRING, "Descripción de la entidad Permiso - SMPA", null));

		//*********************************************
		// Entidad PermisoRol 
		//*********************************************
		columns = new ArrayList<SmDataModelColumn>();
		tables.add(new SmDataModelTable(
				"PermisoRol", //name
				"PermisoRol", //nameApi;
				"smpaseg_permisorol", //nameDb;
				columns,
				"PermisoRol de la entidad Rol - SMPA" //description;
				));		
		columns.add(new SmDataModelColumn("id", "id", "n_id", SmDataModelBaseColumnType.LONG, "ID único del registro"));
		columns.add(new SmDataModelColumn("Rol", "rol", "n_rol_id", SmDataModelBaseColumnType.ENTITY, "Relacion de Rol con la entidad - SMPA", new SmDataModelRelation("Perfil", "smpaseg_rol", "n_id")));
		columns.add(new SmDataModelColumn("Permiso", "permiso", "n_permiso_id", SmDataModelBaseColumnType.ENTITY, "Permiso", new SmDataModelRelation("Permiso", "smpaseg_permiso", "n_id")));
		columns.add(new SmDataModelColumn("Fecha de Creación", "fechaCreacion", "d_fechacreacion", SmDataModelBaseColumnType.LOCALDATETIME, "Fecha de creación del permiso asociado al rol", null));

		//*********************************************
		// Entidad AuditoriaUsuarios 
		//*********************************************
		columns = new ArrayList<SmDataModelColumn>();
		tables.add(new SmDataModelTable(
				"Auditoria usuarios", //name
				"AuditoriaUsuarios", //nameApi;
				"smpaseg_auditoriausuarios", //nameDb;
				columns,
				"Auditoria usuarios del sistema SMPApara los intentos de LOGIN, RESTABLECE CONTRASEÑA, FALLA CONTRASEÑA" //description;
				));		
		columns.add(new SmDataModelColumn("id", "id", "n_id", SmDataModelBaseColumnType.LONG, "ID único del registro"));
		columns.add(new SmDataModelColumn("Borrado", null, "n_deleted", SmDataModelBaseColumnType.BOOLEAN, "Indicador de borrado logico. Si true entonces  el registro debe tomarse como borrado"));
		columns.add(new SmDataModelColumn("Accion realizada", "accion", "e_accion", SmDataModelBaseColumnType.ENUM, "Acción realizada por el usuario", null));
		columns.add(new SmDataModelColumn("Fecha de accion", "fecha", "d_fecha", SmDataModelBaseColumnType.LOCALDATETIME, "Fecha de accion", null));
		columns.add(new SmDataModelColumn("Usuario", "usuario", "n_usuario_id", SmDataModelBaseColumnType.ENTITY, "Usuario", new SmDataModelRelation("Usuario", "smpaseg_usuario", "n_id")));
		columns.add(new SmDataModelColumn("Detalle", "detalle", "s_detalle", SmDataModelBaseColumnType.STRING, "Detalle", null));

		//*********************************************
		// Entidad CategoriaTaller 
		//*********************************************
		columns = new ArrayList<SmDataModelColumn>();
		tables.add(new SmDataModelTable(
				"Categoria taller", //name
				"CategoriaTaller", //nameApi;
				"smpaseg_categoriataller", //nameDb;
				columns,
				"Categoria taller. Permite crear listas de repuestos especificas" //description;
				));		
		columns.add(new SmDataModelColumn("id", "id", "n_id", SmDataModelBaseColumnType.LONG, "ID único del registro"));
		columns.add(new SmDataModelColumn("Borrado", null, "n_deleted", SmDataModelBaseColumnType.BOOLEAN, "Indicador de borrado logico. Si true entonces  el registro debe tomarse como borrado"));
		columns.add(new SmDataModelColumn("Código", "codigo", "s_codigo", SmDataModelBaseColumnType.STRING, "Codigo Unico", null));
		columns.add(new SmDataModelColumn("Descripción", "descripcion", "s_descripcion", SmDataModelBaseColumnType.STRING, "Descripción de la categoria", null));
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:end: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

		return model;		
	}

}
