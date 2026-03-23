/**
 * Modelo Entidad rol
 */
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

export interface Rol {

	/** Id del registro */
	id: number;
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/** Codigo del Rol */
	codigo: string;

	/** Nombre del rol de usuario */
	nombre: string;

	/** Descripción del Rol */
	descripcion: string;

	/** Nivel de jerarquia */
	nivel: number;

	/** fecha ultimo cambio en el registro */
	ultimoCambio: Date;

	/** Fecha de Creación */
	creacion: Date;

	/** Categoria */
	categoria: CategoriaRol;

}


//*** SM-APPBUILDER:USER-CONTENT:START:BODY:models: ***


export interface DownloadPdfRol extends Partial<Rol> { }

export interface ShowDtoRol extends Partial<Rol> { }



//*** SM-APPBUILDER:USER-CONTENT:END ***

export enum CategoriaRol {
	/** Administrador Dominio */
	ADMIN_DOMINIO = "CATEGORIAROL.ADMIN_DOMINIO"
	/** Administrador */
	,ADMINISTRADOR = "CATEGORIAROL.ADMINISTRADOR"
	/** Supervisor */
	,SUPERVISOR = "CATEGORIAROL.SUPERVISOR"
	/** Entidad */
	,ENTIDAD = "CATEGORIAROL.ENTIDAD"
	/** Taller */
	,TALLER = "CATEGORIAROL.TALLER"
}


export enum CategoriaRolApi {
	/** Administrador Dominio */
	ADMIN_DOMINIO = "ADMIN_DOMINIO"
	/** Administrador */
	,ADMINISTRADOR = "ADMINISTRADOR"
	/** Supervisor */
	,SUPERVISOR = "SUPERVISOR"
	/** Entidad */
	,ENTIDAD = "ENTIDAD"
	/** Taller */
	,TALLER = "TALLER"
}