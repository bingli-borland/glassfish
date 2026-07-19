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
import static org.junit.Assert.assertTrue;
/**
 * 
 * @author Jeremy Lv
 *
 */
public class JVMReportTest extends BaseSeleniumTestClass {


    @Test
    public void testJVMLink() {
        gotoDasPage();
        clickAndWait("treeForm:tree:applicationServer:applicationServer_link");
        assertEquals("JVM Report",getText("propertyForm:propertySheet:serverGeneralPropSheet:jvmProp:jvmlink"));
        String winHandleBefore = driver.getWindowHandle();
        
        clickAndWait("propertyForm:propertySheet:serverGeneralPropSheet:jvmProp:jvmlink");
        for(String winHandle : driver.getWindowHandles()){
            driver.switchTo().window(winHandle);
        }
        isElementPresent("propertyForm:propertyContentPage:propertySheet:viewPropertySection:ViewProp:View");
        assertTrue(getText("propertyForm:propertyContentPage:propertySheet:reportPropertySection:ReportProp:Report").contains("Operating System Information"));
        driver.close();
        
        driver.switchTo().window(winHandleBefore);
    }
}

