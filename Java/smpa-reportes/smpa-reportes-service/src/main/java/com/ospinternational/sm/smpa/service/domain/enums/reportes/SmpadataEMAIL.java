package com.ospinternational.sm.smpa.service.domain.enums.reportes;

/** 
* Enum notificación email
*/

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
public enum SmpadataEMAIL {


	;

	/** tag para internacionalizacion */
	private String tag;

	/** constructor de la clase */
	SmpadataEMAIL(String tag
		){
		this.tag=tag;
	}


//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	/**
	 * Get Value
	 * @return {@link SmpadataEMAIL#tag}
	 */
	public String getTag() {
		return tag;
	}


}
