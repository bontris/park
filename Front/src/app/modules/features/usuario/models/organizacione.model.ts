/** Interface for Organizacione  */
export interface Organizacione {
    id: number;
    code: string;
    nombre: string;
    email: string;
    direccion: string;
    nit: string;
    observaciones?: string;
    logo: string;
}

/** Interface for Organizacione to create object */
export interface CreateOrganizacioneDto extends Omit<Organizacione, 'id'> { }

