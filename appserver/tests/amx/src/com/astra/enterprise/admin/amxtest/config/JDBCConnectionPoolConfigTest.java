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
* $Header: /cvs/glassfish/admin/mbeanapi-impl/tests/com.astra.enterprise.admin.amxtest/config/JDBCConnectionPoolConfigTest.java,v 1.6 2007/05/05 05:23:54 tcfujii Exp $
* $Revision: 1.6 $
* $Date: 2007/05/05 05:23:54 $
*/
package com.astra.enterprise.admin.amxtest.config;

import com.sun.appserv.management.base.Container;
import com.sun.appserv.management.base.XTypes;
import com.sun.appserv.management.config.AMXConfig;
import com.sun.appserv.management.config.DomainConfig;
import com.sun.appserv.management.config.JDBCConnectionPoolConfig;

import java.util.Map;

/**
 */
public final class JDBCConnectionPoolConfigTest
        extends ConfigMgrTestBase {
    private static final String JDBC_DATASOURCE_CLASSNAME = "com.pointbase.xa.xaDataSource";


    public JDBCConnectionPoolConfigTest() {
        if (checkNotOffline("ensureDefaultInstance")) {
            ensureDefaultInstance(getDomainConfig());
        }
    }

    public static String
    getDefaultInstanceName() {
        return getDefaultInstanceName("JDBCConnectionPoolConfig");
    }

    public static JDBCConnectionPoolConfig
    ensureDefaultInstance(final DomainConfig domainConfig) {
        JDBCConnectionPoolConfig result =
                domainConfig.getResourcesConfig().getJDBCConnectionPoolConfigMap().get(
                        getDefaultInstanceName());

        if (result == null) {
            result = createInstance(domainConfig,
                                    getDefaultInstanceName(), JDBC_DATASOURCE_CLASSNAME, null);
        }

        return result;
    }

    public static JDBCConnectionPoolConfig
    createInstance(
            final DomainConfig domainConfig,
            final String name,
            final String datasourceClassname,
            final Map<String, String> optional) {
        return domainConfig.getResourcesConfig().createJDBCConnectionPoolConfig(
                name, datasourceClassname, optional);
    }


    protected Container
    getProgenyContainer() {
        return getDomainConfig();
    }

    protected String
    getProgenyJ2EEType() {
        return XTypes.JDBC_CONNECTION_POOL_CONFIG;
    }


    protected void
    removeProgeny(final String name) {
        getDomainConfig().getResourcesConfig().removeJDBCConnectionPoolConfig(name);
    }

    protected final AMXConfig
    createProgeny(
            String name,
            Map<String, String> options) {
        final JDBCConnectionPoolConfig config =
                getDomainConfig().getResourcesConfig().createJDBCConnectionPoolConfig(name,
                                                                 JDBC_DATASOURCE_CLASSNAME,
                                                                 options);
        assert (config != null);
        return (config);
    }
}


