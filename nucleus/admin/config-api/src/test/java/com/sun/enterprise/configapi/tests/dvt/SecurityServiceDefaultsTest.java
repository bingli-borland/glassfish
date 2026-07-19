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


package com.sun.enterprise.configapi.tests.dvt;

import com.sun.enterprise.config.serverbeans.SecurityService;
import com.sun.enterprise.configapi.tests.ConfigApiTest;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Tests the JdbcConnectionPool config bean's defaults.
 * @author Kedar Mhaswade (km@dev.java.net)
 */

public class SecurityServiceDefaultsTest extends ConfigApiTest {

    SecurityService ss = null;
    
    public SecurityServiceDefaultsTest() {
    }

    @Override
    public String getFileName() {
        return ("SecurityServiceDefaults"); //this is the xml to load
    }

    @Before
    public void setUp() {
        ss = super.getHabitat().getService(SecurityService.class);
    }

    @After
    public void tearDown() {
        ss = null;
    }

    // TODO add test methods here.
    // The methods must be annotated with annotation @Test. For example:
    //
    @Test
    public void testFewDefaults() {
        assertEquals("file", ss.getDefaultRealm());
        assertEquals("true", ss.getActivateDefaultPrincipalToRoleMapping());
        assertEquals("AttributeDeprecated", ss.getAnonymousRole());
        assertEquals("false", ss.getAuditEnabled());
        assertEquals("default", ss.getAuditModules());
        assertEquals("default", ss.getJacc());
    }
}
