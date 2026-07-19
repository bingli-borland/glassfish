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

import org.junit.Assert;
import org.junit.Test;

import static org.junit.Assert.assertTrue;

public class WorkSecurityMapTest extends BaseSeleniumTestClass {

    private static final String TRIGGER_WORK_SECURITY_MAPS = "i18njca.workSecurityMaps.pageTitleHelp";
    private static final String TRIGGER_NEW_WORK_SECURITY_MAP = "i18njca.workSecurityMap.newPageTitleHelp";
    public static final String TRIGGER_EDIT_WORK_SECURITY_MAP = "i18njca.workSecurityMap.editPageTitleHelp";

    @Test
    public void testWorkSecurityMaps() throws Exception {
        final String testWorkSecurityMap = generateRandomString();
        final String testGroupMapKey = generateRandomString();
        final String testGroupMapValue = generateRandomString();

        clickAndWait("treeForm:tree:resources:Connectors:workSecurityMaps:workSecurityMaps_link", TRIGGER_WORK_SECURITY_MAPS);

        clickAndWait("propertyForm:resourcesTable:topActionsGroup1:newButton", TRIGGER_NEW_WORK_SECURITY_MAP);

        setFieldValue("propertyForm:propertySheet:propertSectionTextField:mapNameNew:mapName", testWorkSecurityMap);
        setFieldValue("propertyForm:propertySheet:propertSectionTextField:groupProp:eisgrouptext", testGroupMapKey + "=" + testGroupMapValue);
        clickAndWait("propertyForm:propertyContentPage:topButtons:newButton", TRIGGER_WORK_SECURITY_MAPS);

        assertTrue(isTextPresent(testWorkSecurityMap));
        clickAndWait(getLinkIdByLinkText("propertyForm:resourcesTable", testWorkSecurityMap), TRIGGER_EDIT_WORK_SECURITY_MAP);
        Assert.assertEquals(testGroupMapKey + "=" + testGroupMapValue, getFieldValue("propertyForm:propertySheet:propertSectionTextField:groupProp:eisgrouptext"));
        clickAndWait("propertyForm:propertyContentPage:topButtons:cancelButton", TRIGGER_WORK_SECURITY_MAPS);

        deleteRow("propertyForm:resourcesTable:topActionsGroup1:button1", "propertyForm:resourcesTable", testWorkSecurityMap);
    }
}
