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


package com.sun.enterprise.v3.admin;

import static org.junit.Assert.*;
import org.junit.Test;
import org.junit.Before;
import com.astra.enterprise.api.admin.ParameterMap;
import com.sun.enterprise.v3.admin.AdminAdapter;
import java.util.Properties;


/**
 * junit test to test AdminAdapter class
 */
public class AdminAdapterTest {
    private AdminAdapter aa = null;

    @Test
    public void extractParametersTest() {
        ParameterMap props = aa.extractParameters("uniquetablenames=false&createtables=true&target=server&libraries=foo.jar&dbvendorname=test&deploymentplan=test");
        Properties correctProps = new Properties();
        correctProps.put("uniquetablenames", "false");
        correctProps.put("createtables", "true");
        correctProps.put("target", "server");
        correctProps.put("libraries", "foo.jar");
        correctProps.put("dbvendorname", "test");
        correctProps.put("deploymentplan", "test");
        for (String prop : correctProps.stringPropertyNames()) {
            assertEquals("compare Properties",
                correctProps.getProperty(prop), props.getOne(prop));
        }
    }

    @Before
    public void setup() {
        aa = new PublicAdminAdapter();
    }
}
