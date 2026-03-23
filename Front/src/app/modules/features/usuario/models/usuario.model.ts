/**
 * Modelo Entidad usuario
 */
import { Dominio } from '../../dominio/models/dominio.model';
import { Organizacion } from '../../organizacion/models/organizacion.model';
import { Rol } from '../../rol/models/rol.model';

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

export interface Usuario {
    //*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

    //*** SM-APPBUILDER:USER-CONTENT:END ***
    /** Id del registro */
    id: number;

    /** Correo Electronico que corresponde al nombre de usuario */
    email: string;

    /** Desactivar/Activar Usuario: checkbox. */
    habilitar: boolean;

    /** Contraseña */
    password: string;

    /** Nombre del Usuario */
    nombre: string;

    /** Numero de celular del usuario */
    celular: string;

    /** Area del usuario */
    area: string;

    /** Rol asignado al usuario */
    rol: Rol;

	/** Organizacion o Empresa */
	organizacion: Organizacion;

    dominio: Dominio;

    /** Apellidos del usuario */
    apellidos: string;

    /** Fecha de Actualizacion */
    fechaActualizacion: Date;

    /** Fecha Expiracion de contraseña */
    expiraPassword: Date;

    /** Fecha de creacion */
    fechaCreacion: Date;

	/** Key para notificaciones push */
	pushKey: string;
}

export interface DownloadPdfUsuarioOmit
    extends Omit<Usuario, 'id' | 'password'> {}
export interface DownloadPdfUsuario extends Partial<DownloadPdfUsuarioOmit> {}

export interface ShowDtoUsuario extends Partial<Usuario> {}

// import { Role } from "./role.model";

// export interface Usuario {
//     id: number;
//     email: string;
//     password: string;
//     habilitar: boolean;
//     nombre: string;
//     apellidos?: string;
//     celular?: string;
//     expiraPassword?: Date;
//     fechaActualizacion?: Date;
//     fechaCreacion: Date;
//     rol: Role;
// }

// export interface CreateDtoUsuario extends Omit<Usuario, 'id'> { }

// export interface UpdateDtoUsuario extends Partial<CreateDtoUsuario> { }

// /** Datos de descarga para la lista de usuarios */
// export interface DownloadPdfUsuarioOmit extends Omit<UpdateDtoUsuario, 'id' | 'password'> { }
// export interface DownloadPdfUsuario extends Partial<DownloadPdfUsuarioOmit> { }

// export interface ShowDtoUsuario extends Omit<Usuario, 'password'> { }
// // export interface ShowDtoUsuario extends Partial<DownloadPdfUsuarioOmit> { }
