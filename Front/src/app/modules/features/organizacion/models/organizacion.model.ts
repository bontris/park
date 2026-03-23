/**
 * Modelo Entidad organizacion
 */

import { Categoriataller } from "../../categoriataller/models/categoriataller.model";

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

export interface Organizacion {

	/** Id del registro */
	id: number;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/** Codigo Unico */
	codigo: string;

	/** Nombre */
	nombre: string;

	/** Categoria Organizacion - Debe coincidrr con los roles */
	categoria: CategoriaRol;

	/** Ruta para descargar logo */
	logo: string;

	/** Email contacto */
	email: string;

	/** Direccion */
	direccion: string;

	/** NIT */
	nit: string;

	/** Observaciones */
	observaciones: string;

	/**Categoria taller */
	categoriaTaller:Categoriataller;

	/**correos Notificacion */
	correosNotificacion:string;

}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:models: ***


export interface DownloadPdfOrganizacion extends Partial<Organizacion> { }

export interface ShowDtoOrganizacion extends Partial<Organizacion> { }

//*** SM-APPBUILDER:USER-CONTENT:END ***

/** ENUMERARION PARA CAMPO categoria: Categoria ROL */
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
