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

import com.sun.enterprise.config.serverbeans.Applications;
import com.astra.enterprise.api.admin.config.ApplicationName;
import static org.junit.Assert.assertTrue;
import org.junit.Before;
import org.junit.Test;

import java.util.Collection;

/**
 * Modules related tests
 */
public class ModulesTest extends ConfigApiTest {

    @Override
    public String getFileName() {
        return "DomainTest";
    }

    Collection<? extends ApplicationName> modules = null;

    @Before
    public void setup() {
        Applications apps = getHabitat().getService(Applications.class);
        assertTrue(apps!=null);
        modules = apps.getModules();
        assertTrue(modules!=null);

    }

    @Test
    public void modulesTest() {
        for (ApplicationName module : modules) {
            logger.fine("Found module " + module.getName());
            assertTrue(module.getName()!=null);
        }
    }
}
