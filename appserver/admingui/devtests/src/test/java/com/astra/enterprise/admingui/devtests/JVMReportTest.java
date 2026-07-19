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

public class JVMReportTest extends BaseSeleniumTestClass {
    private static final String TRIGGER_SERVER = "General Information";
    private static final String TRIGGER_JVM = "server";


    @Test
    public void testJVMLink() {
        clickAndWait("treeForm:tree:applicationServer:applicationServer_link", TRIGGER_SERVER);
        isTextPresent("JVM Report");
        clickAndWait("propertyForm:propertySheet:serverGeneralPropSheet:jvmProp:jvmlink", TRIGGER_JVM);
        isTextPresent("Operating System Information");
    }        
}

