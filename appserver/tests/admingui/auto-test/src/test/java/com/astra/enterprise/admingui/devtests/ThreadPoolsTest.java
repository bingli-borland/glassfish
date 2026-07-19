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


package com.astra.enterprise.admingui.devtests;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
/**
 * 
 * @author Jeremy Lv
 *
 */
public class ThreadPoolsTest extends BaseSeleniumTestClass {

    @Test
    public void testAddThreadPool() {
        gotoDasPage();
        final String threadPoolName = "testThreadPool"+generateRandomString();

        clickAndWait("treeForm:tree:configurations:server-config:threadPools:threadPools_link");
        clickAndWait("propertyForm:configs:topActionsGroup1:newButton");
        setFieldValue("propertyForm:propertySheet:propertSectionTextField:nameProp:nameText", threadPoolName);
        setFieldValue("propertyForm:propertySheet:propertSectionTextField:max:max", "8192");
        setFieldValue("propertyForm:propertySheet:propertSectionTextField:maxThread:maxThread", "10");
        setFieldValue("propertyForm:propertySheet:propertSectionTextField:minThread:minThread", "4");
        setFieldValue("propertyForm:propertySheet:propertSectionTextField:timeout:timeout", "1800");
        clickAndWait("propertyForm:propertyContentPage:topButtons:newButton");
        
        String prefix = getTableRowByValue("propertyForm:configs", threadPoolName, "col1");
        assertEquals(threadPoolName, getText(prefix + "col1:link"));
        
        String clickId = prefix + "col1:link";
        clickAndWait(clickId);
        
        assertEquals("8192", getValue("propertyForm:propertySheet:propertSectionTextField:max:max", "value"));
        assertEquals("10", getValue("propertyForm:propertySheet:propertSectionTextField:maxThread:maxThread", "value"));
        assertEquals("4", getValue("propertyForm:propertySheet:propertSectionTextField:minThread:minThread", "value"));
        assertEquals("1800", getValue("propertyForm:propertySheet:propertSectionTextField:timeout:timeout", "value"));
        clickAndWait("propertyForm:propertyContentPage:topButtons:cancelButton");

        deleteRow("propertyForm:configs:topActionsGroup1:button1", "propertyForm:configs", threadPoolName);
    }
}
