/**
 * Modelo Entidad permisorol
 */

import { LongDateFormatKey } from "moment";
import { Permiso } from "../../permiso/models/permiso.model";
import { Rol } from "../../rol/models/rol.model";

export interface Permisorol {
	
    rol: Rol;
	permiso: Permiso;
    id: number;

}

export interface PermisorolCode{
    codigo: string;
}

export interface PermisorolPermiso{
    rolId: number;
    rolCode: string;
    permisos: string[];
}

export interface PermisorolIdPermisoId{
    rolId: number;
    permisoId: number;   
}