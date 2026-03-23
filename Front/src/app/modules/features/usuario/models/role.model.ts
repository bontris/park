/** Interface for Role  */
export interface Role {
    id: number;
    code: string;
    nombre: string;
    description?: string;
}

/** Interface for Role to create object */
export interface CreateRoleDto extends Omit<Role, 'id'> { }

