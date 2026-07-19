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

import com.sun.appserv.management.config.ConfigConfig;
import com.sun.appserv.management.config.ConnectorServiceConfig;
import com.astra.enterprise.admin.amxtest.AMXTestBase;

/**
 */
public final class ConnectorServiceConfigTest
        extends AMXTestBase {
    public ConnectorServiceConfigTest() {
        if (checkNotOffline("ensureDefaultInstance")) {
            ensureDefaultInstance(getConfigConfig());
        }
    }

    public static ConnectorServiceConfig
    ensureDefaultInstance(final ConfigConfig configConfig) {
        return configConfig.createConnectorServiceConfig();
    }

    public synchronized void
    testCreateRemove() {
        if (checkNotOffline("testCreateRemove")) {
            final ConfigConfig configConfig = getConfigConfig();

            // remove first, in case it's there
            configConfig.removeConnectorServiceConfig();

            // create and remove
            configConfig.createConnectorServiceConfig();
            configConfig.removeConnectorServiceConfig();

            // leave it there
            ensureDefaultInstance(configConfig);
        }
    }

    public synchronized void
    testGetters() {
        if (checkNotOffline("ensureDefaultInstance")) {
            ensureDefaultInstance(getConfigConfig());

            final ConnectorServiceConfig cs = getConfigConfig().getConnectorServiceConfig();

            final String value = cs.getShutdownTimeoutInSeconds();
            assert (value != null);

            try {
                final String newValue = "" + (Integer.parseInt(value) + 1);
                cs.setShutdownTimeoutInSeconds(newValue);
                final String after = cs.getShutdownTimeoutInSeconds();
                assert (after.equals(newValue));

                cs.setShutdownTimeoutInSeconds("30");
                cs.setShutdownTimeoutInSeconds(newValue);
            }
            catch (Exception e) {
                warning(getRootCauseStackTrace(e));

                failure("ConnectorServiceConfig.setShutdownTimeoutInSeconds FAILED " +
                        "(bug #6307916 in com.sun.appserv:type=connector-service MBean)");
            }
        }
    }
}










