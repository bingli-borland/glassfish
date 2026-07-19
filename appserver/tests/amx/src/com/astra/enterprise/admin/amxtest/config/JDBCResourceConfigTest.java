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
import com.sun.appserv.management.config.DomainConfig;
import com.sun.appserv.management.config.JDBCConnectionPoolConfig;
import com.sun.appserv.management.config.JDBCResourceConfig;

import java.util.Map;

/**
 */
public final class JDBCResourceConfigTest
        extends ResourceConfigTestBase {
    private static final String JDBC_RESOURCE_POOL_NAME_BASE = "JDBCResourceConfigMgrTest.test-pool";
    private static final String JDBC_DATASOURCE_CLASSNAME = "com.pointbase.xa.xaDataSource";
    private static final Map<String, String> OPTIONAL = null;

    private JDBCConnectionPoolConfig mPool;

    public JDBCResourceConfigTest() {
        mPool = null;
        if (checkNotOffline("ensureDefaultInstance")) {
            ensureDefaultInstance(getDomainConfig());
        }
    }

    public static String
    getDefaultInstanceName() {
        return getDefaultInstanceName("JDBCResourceConfig");
    }

    public static JDBCResourceConfig
    ensureDefaultInstance(final DomainConfig domainConfig) {
        JDBCResourceConfig result =
                domainConfig.getResourcesConfig().getJDBCResourceConfigMap().get(getDefaultInstanceName());

        if (result == null) {
            final JDBCConnectionPoolConfig pool =
                    JDBCConnectionPoolConfigTest.ensureDefaultInstance(domainConfig);

            result = createInstance(domainConfig,
                                    getDefaultInstanceName(), pool.getName(), OPTIONAL);
        }

        return result;
    }

    public static JDBCResourceConfig
    createInstance(
            final DomainConfig domainConfig,
            final String name,
            final String datasourceClassname,
            final Map<String, String> optional) {
        return domainConfig.getResourcesConfig().createJDBCResourceConfig(
                name, datasourceClassname, optional);
    }


    protected Container
    getProgenyContainer() {
        return getDomainConfig();
    }

    protected String
    getProgenyJ2EEType() {
        return XTypes.JDBC_RESOURCE_CONFIG;
    }


    protected void
    removeProgeny(final String name) {
        getDomainConfig().getResourcesConfig().removeJDBCConnectionPoolConfig(name);
    }

    protected String
    getProgenyTestName() {
        return ("jdbc/JDBCResourceConfigMgrTest");
    }

    private JDBCConnectionPoolConfig
    createPool(final String name) {
        try {
            getDomainConfig().getResourcesConfig().removeJDBCConnectionPoolConfig(name);
        }
        catch (Exception e) {
        }

        final JDBCConnectionPoolConfig config =
                getDomainConfig().getResourcesConfig().createJDBCConnectionPoolConfig(name, JDBC_DATASOURCE_CLASSNAME, null);

        return (config);
    }

    protected final AMXConfig
    createProgeny(
            final String name,
            final Map<String, String> options) {
        mPool = createPool(name + "-temppool");

        final JDBCResourceConfig config =
                getDomainConfig().getResourcesConfig().createJDBCResourceConfig(name, mPool.getName(), options);
        assert (config != null);

        addReference(config);

        return (config);
    }

    protected final void
    remove(String name) {
        getDomainConfig().getResourcesConfig().removeJDBCResourceConfig(name);

        if (mPool != null) {
            getDomainConfig().getResourcesConfig().removeJDBCConnectionPoolConfig(mPool.getName());
            mPool = null;
        }
    }

}


