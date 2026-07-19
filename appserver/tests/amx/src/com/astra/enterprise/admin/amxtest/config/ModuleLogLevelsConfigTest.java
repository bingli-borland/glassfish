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


/*
* $Header: /cvs/glassfish/admin/mbeanapi-impl/tests/com.astra.enterprise.admin.amxtest/config/ModuleLogLevelsConfigTest.java,v 1.6 2007/05/05 05:23:55 tcfujii Exp $
* $Revision: 1.6 $
* $Date: 2007/05/05 05:23:55 $
*/
package com.astra.enterprise.admin.amxtest.config;

import com.sun.appserv.management.config.LogLevelValues;
import com.sun.appserv.management.config.ModuleLogLevelsConfig;
import com.astra.enterprise.admin.amxtest.AMXTestBase;

import java.util.Map;


/**
 */
public final class ModuleLogLevelsConfigTest
        extends AMXTestBase {
    public ModuleLogLevelsConfigTest() {
    }

    protected ModuleLogLevelsConfig
    getModuleLogLevelsConfig() {
        return getConfigConfig().getLogServiceConfig().getModuleLogLevelsConfig();
    }

/*
    public void
    testGetAll() {
        final ModuleLogLevelsConfig config = getModuleLogLevelsConfig();

        final Map<String, String> all = config.getAllLevels();
        assert (all.size() == 24);
    }

    public void
    testChangeAll() {
        final ModuleLogLevelsConfig config = getModuleLogLevelsConfig();

        config.changeAll(LogLevelValues.FINE);
        // verify that they were all changed
        Map<String, String> all = config.getAllLevels();
        for (final String value : all.values()) {
            assert (value.equals(LogLevelValues.FINE));
        }

        config.changeAll(LogLevelValues.INFO);
        // verify that they were all changed
        all = config.getAllLevels();
        for (final String value : all.values()) {
            assert (value.equals(LogLevelValues.INFO));
        }
    }
*/
}


