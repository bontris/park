package com.ospinternational.sm.smpa.service.test;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.test.annotation.Rollback;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import com.ospinternational.sm.smpa.service.bean.parametros.ParametrosService;
import com.ospinternational.sm.smpa.service.test.SmpaparParametrosTestConfig;

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Pruebas Unitarias
 * @author OSP International
 *
 */
@RunWith(SpringJUnit4ClassRunner.class)
@EnableAsync
@ContextConfiguration(classes={SmpaparParametrosTestConfig.class})
@Rollback(true) //Si true no guarda datos en db
public class SmpaparParametrosServiceJunit 
{

	private final transient Logger logger = LoggerFactory.getLogger(getClass());
	
	@Autowired
	private ParametrosService parametrosService;
	
	@Test
	public void test(){
		if(logger.isDebugEnabled())logger.debug("Test:");
		Assert.assertTrue("Todo Bien", true);
	}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:custom: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***

}
