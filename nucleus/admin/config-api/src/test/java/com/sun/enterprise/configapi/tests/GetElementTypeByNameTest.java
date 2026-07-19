/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * bing.li                            2026-07-17                              Initial version
 *
 */


package com.sun.enterprise.configapi.tests;

import org.junit.Test;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import org.jvnet.hk2.config.ConfigBeanProxy;
import org.jvnet.hk2.config.ConfigSupport;
import com.sun.enterprise.config.serverbeans.Config;

/**
 * Test the getElementTypeByName ConfigSupport API
 *
 * @Author Jerome Dochez 
 */
public class GetElementTypeByNameTest extends ConfigApiTest {

    public String getFileName() {
        return "DomainTest";
    }


    @Test
    public void testAppRoot() {
        Config c = getHabitat().getService(Config.class);
        Class<? extends ConfigBeanProxy> elementType = null;
        try {
            elementType = ConfigSupport.getElementTypeByName(c, "admin-service");
        } catch (Exception e) {
            e.printStackTrace();
        }
        assertNotNull(elementType);
        assertTrue(elementType.getName().endsWith("AdminService"));
    }
}
