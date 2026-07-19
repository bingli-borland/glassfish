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


package com.astra.enterprise.admin.amxtest.config;

import com.sun.appserv.management.base.Util;
import com.sun.appserv.management.config.ModuleMonitoringLevelsConfig;
import com.sun.appserv.management.config.MonitoringServiceConfig;
import com.astra.enterprise.admin.amxtest.AMXTestBase;

import javax.management.AttributeList;
import javax.management.JMException;
import java.io.IOException;


/**
 */
public final class ModuleMonitoringLevelsConfigTest
        extends AMXTestBase {
    public ModuleMonitoringLevelsConfigTest() {
    }

    public void
    testGetAll() throws JMException, IOException {
        final ModuleMonitoringLevelsConfig mml = getModuleMonitoringLevelsConfig();

        final String[] allNames = new String[ ModuleMonitoringLevelsConfig.ALL_LEVEL_NAMES.size() ];
        ModuleMonitoringLevelsConfig.ALL_LEVEL_NAMES.toArray( allNames );
        
        final AttributeList attrs = Util.getExtra(mml).getAttributes( allNames );
        assert allNames.length == attrs.size();
    }


        public void
    testCreateRemove() {
        ModuleMonitoringLevelsConfig existing = getModuleMonitoringLevelsConfig();

        final MonitoringServiceConfig mon = getConfigConfig().getMonitoringServiceConfig();
        mon.removeModuleMonitoringLevelsConfig();
        final ModuleMonitoringLevelsConfig newMM = mon.createModuleMonitoringLevelsConfig(null);
    }
}


