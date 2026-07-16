package com.ospinternational.sm.smpa.api.data.enums.reportes;

/** 
* Enum notificación email
*/

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
public enum SmpadataEMAILApi {


	;

	/** tag para internacionalizacion */
	private String tag;

	/** constructor de la enumeracion */
	SmpadataEMAILApi(String tag
		){
		this.tag=tag;
	}


//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

	/**
	 * Get Value
	 * @return {@link SmpadataEMAILApi#tag}
	 */
	public String getTag() {
		return tag;
	}


}
