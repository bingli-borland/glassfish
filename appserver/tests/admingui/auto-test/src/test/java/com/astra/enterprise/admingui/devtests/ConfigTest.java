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
 * @author jeremylv
 *
 */
public class ConfigTest extends BaseSeleniumTestClass {

    public static final String ID_CLUSTERS_TABLE = "propertyForm:configs";
    
    @Test
    public void testCreateAndDeleteConfig() {
        final String configName= "test-config-"+generateRandomString();
        gotoDasPage();
        clickByIdAction("treeForm:tree:configurations:configurations_link");
        clickByIdAction("propertyForm:configs:topActionsGroup1:newButton");
        setFieldValue("propertyForm:propertySheet:propertSectionTextField:NameProp:Name", configName);
        clickByIdAction("propertyForm:propertyContentPage:topButtons:okButton");
        
        String prefix = getTableRowByValue(ID_CLUSTERS_TABLE, configName, "col1");
        try {
            assertEquals(configName, getText(prefix + "col1:link"));
        } catch (Error e) {
            verificationErrors.append(e.toString());
        };

        String clickId = getTableRowByValue(ID_CLUSTERS_TABLE, configName, "col1")+"col0:select";
        clickByIdAction(clickId);
        clickByIdAction("propertyForm:configs:topActionsGroup1:button1");
        closeAlertAndGetItsText();
        waitForAlertProcess("modalBody");
    }
}
