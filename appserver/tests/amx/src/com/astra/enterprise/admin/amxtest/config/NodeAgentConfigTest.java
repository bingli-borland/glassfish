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

import com.sun.appserv.management.config.JMXConnectorConfig;
import com.sun.appserv.management.config.NodeAgentConfig;
import com.astra.enterprise.admin.amxtest.AMXTestBase;

import java.util.Map;


/**
 */
public final class NodeAgentConfigTest
        extends AMXTestBase {
    public NodeAgentConfigTest() {
    }

    private void
    sanityCheck(final NodeAgentConfig na) {
        final JMXConnectorConfig jmx = na.getJMXConnectorConfig();

        final String startServers = na.getStartServersInStartup();
        na.setStartServersInStartup(startServers);

        final String name = na.getSystemJMXConnectorName();
        na.setSystemJMXConnectorName(name);
    }

    public void
    testGetters() {
        final Map<String, NodeAgentConfig> m = getDomainConfig().getNodeAgentsConfig().getNodeAgentConfigMap();

        if (m.size() == 0) {
            warning("NodeAgentConfigTest: no NodeAgentConfigs to test");
        } else {
            for (final NodeAgentConfig na : m.values()) {
                sanityCheck(na);
            }
        }
    }

}


