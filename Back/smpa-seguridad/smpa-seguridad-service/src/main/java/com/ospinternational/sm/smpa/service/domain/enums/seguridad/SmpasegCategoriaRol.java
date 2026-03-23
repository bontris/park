package com.ospinternational.sm.smpa.service.domain.enums.seguridad;

/** 
* Categoria ROL
*/
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
public enum SmpasegCategoriaRol {

	/**Administrador Dominio*/
	ADMIN_DOMINIO("smpa_seguridad_service.enum.categoriarol.admin_dominio"
		),
	/**Administrador*/
	ADMINISTRADOR("smpa_seguridad_service.enum.categoriarol.administrador"
		),
	/**Supervisor*/
	SUPERVISOR("smpa_seguridad_service.enum.categoriarol.supervisor"
		),
	/**Entidad u organismo*/
	ENTIDAD("smpa_seguridad_service.enum.categoriarol.entidad"
		),
	/**Taller*/
	TALLER("smpa_seguridad_service.enum.categoriarol.taller"
		),

	;

	/** tag para internacionalizacion */
	private String tag;

	/** constructor de la clase */
	SmpasegCategoriaRol(String tag
		){
		this.tag=tag;
	}

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	/**
	 * Get Value
	 * @return {@link SmpasegCategoriaRol#tag}
	 */
	public String getTag() {
		return tag;
	}


}
