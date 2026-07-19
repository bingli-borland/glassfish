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
* $Header: /cvs/glassfish/admin/mbeanapi-impl/tests/com.astra.enterprise.admin.amxtest/config/ResourceAdapterConfigTest.java,v 1.5 2007/05/05 05:23:55 tcfujii Exp $
* $Revision: 1.5 $
* $Date: 2007/05/05 05:23:55 $
*/
package com.astra.enterprise.admin.amxtest.config;


import com.sun.appserv.management.config.DomainConfig;
import com.sun.appserv.management.config.ResourceAdapterConfig;
import com.astra.enterprise.admin.amxtest.AMXTestBase;


/**
 */
public final class ResourceAdapterConfigTest
        extends AMXTestBase {
    public ResourceAdapterConfigTest() {
        if (checkNotOffline("ensureDefaultInstance")) {
            ensureDefaultInstance(getDomainConfig());
        }
    }

    public static String
    getDefaultInstanceName() {
        return getDefaultInstanceName("ResourceAdapterConfig");
    }

    public static ResourceAdapterConfig
    ensureDefaultInstance(final DomainConfig domainConfig) {
        ResourceAdapterConfig result =
                domainConfig.getResourcesConfig().getResourceAdapterConfigMap().get(getDefaultInstanceName());

        if (result == null) {
            result = createInstance(domainConfig, getDefaultInstanceName());
        }

        return result;
    }

    public static ResourceAdapterConfig
    createInstance(
            final DomainConfig domainConfig,
            final String name) {
        final ResourceAdapterConfig rac =
                domainConfig.getResourcesConfig().createResourceAdapterConfig(name, null);

        return rac;
    }

    private void
    testGetters(final ResourceAdapterConfig resAdapterConfig) {
        resAdapterConfig.getResourceAdapterName();
        resAdapterConfig.getThreadPoolIDs();
    }

    public void
    testCreateRemove() {
        if (checkNotOffline("testCreateSSL")) {
            final ResourceAdapterConfig resAdapterConfig =
                    createInstance(getDomainConfig(),
                                   "ResourceAdapterConfigTest.testCreateRemove");

            try {
                testGetters(resAdapterConfig);
            }
            finally {
                getDomainConfig().getResourcesConfig().removeResourceAdapterConfig(resAdapterConfig.getName());
            }
        }
    }

}



























