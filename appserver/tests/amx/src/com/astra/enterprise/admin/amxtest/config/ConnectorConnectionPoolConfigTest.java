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

import com.sun.appserv.management.base.Container;
import com.sun.appserv.management.base.XTypes;
import com.sun.appserv.management.config.AMXConfig;
import com.sun.appserv.management.config.ConnectorConnectionPoolConfig;
import com.sun.appserv.management.config.ConnectorConnectionPoolConfigKeys;
import com.sun.appserv.management.config.DomainConfig;
import com.sun.appserv.management.util.misc.MapUtil;

import java.util.Map;

/**
 */
public final class ConnectorConnectionPoolConfigTest
        extends ConfigMgrTestBase {
    private static final String CONNECTOR_DEF_NAME = "javax.resource.cci.ConnectionFactory";
    private static final String RESOURCE_ADAPTOR_NAME = "cciblackbox-tx";
    private static final Map<String, String> OPTIONS = MapUtil.newMap(
            ConnectorConnectionPoolConfigKeys.IGNORE_MISSING_REFERENCES_KEY, "true");

    public ConnectorConnectionPoolConfigTest() {
        if (checkNotOffline("ensureDefaultInstance")) {
            ensureDefaultInstance(getDomainConfig());
        }
    }

    public static String
    getDefaultInstanceName() {
        return getDefaultInstanceName("ConnectorConnectionPoolConfig");
    }

    public static ConnectorConnectionPoolConfig
    ensureDefaultInstance(final DomainConfig dc) {
        ConnectorConnectionPoolConfig result =
                dc.getResourcesConfig().getConnectorConnectionPoolConfigMap().get(getDefaultInstanceName());

        if (result == null) {
            result = createInstance(dc, getDefaultInstanceName(),
                                    ResourceAdapterConfigTest.ensureDefaultInstance(dc).getName(),
                                    CONNECTOR_DEF_NAME, OPTIONS);
        }

        return result;
    }

    public static ConnectorConnectionPoolConfig
    createInstance(
            final DomainConfig dc,
            final String name,
            final String resourceAdapterName,
            final String connectorDefinitionName,
            Map<String, String> optional) {
        return dc.getResourcesConfig().createConnectorConnectionPoolConfig(name,
                                                      connectorDefinitionName, resourceAdapterName, optional);
    }

    protected Container
    getProgenyContainer() {
        return getDomainConfig();
    }

    protected String
    getProgenyJ2EEType() {
        return XTypes.CONNECTOR_CONNECTION_POOL_CONFIG;
    }

    protected void
    removeProgeny(final String name) {
        getDomainConfig().getResourcesConfig().removeConnectorConnectionPoolConfig(name);
    }

    protected final AMXConfig
    createProgeny(
            final String name,
            final Map<String, String> options) {
        final Map<String, String> allOptions = MapUtil.newMap(OPTIONS, options);

        final ConnectorConnectionPoolConfig config =
                getDomainConfig().getResourcesConfig().createConnectorConnectionPoolConfig(
                        name,
                        RESOURCE_ADAPTOR_NAME,
                        CONNECTOR_DEF_NAME, allOptions);
        return (config);
    }
}


