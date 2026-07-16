package com.ospinternational.sm.smpa.service.domain.enums.reportes;

/** 
* Enum notificación web
*/

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
public enum SmpadataWEB {


	;

	/** tag para internacionalizacion */
	private String tag;

	/** constructor de la clase */
	SmpadataWEB(String tag
		){
		this.tag=tag;
	}


//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	/**
	 * Get Value
	 * @return {@link SmpadataWEB#tag}
	 */
	public String getTag() {
		return tag;
	}


}
