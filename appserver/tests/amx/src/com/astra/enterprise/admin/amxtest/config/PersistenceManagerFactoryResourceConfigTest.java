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
import com.sun.appserv.management.config.PersistenceManagerFactoryResourceConfig;

import java.util.Map;

/**
 */
public final class PersistenceManagerFactoryResourceConfigTest
        extends ResourceConfigTestBase {
    public PersistenceManagerFactoryResourceConfigTest() {
        if (checkNotOffline("ensureDefaultInstance")) {
            ensureDefaultInstance(getDomainConfig());
        }
    }

    public static String
    getDefaultInstanceName() {
        return getDefaultInstanceName("PersistenceManagerFactoryResourceConfig");
    }

    public static PersistenceManagerFactoryResourceConfig
    ensureDefaultInstance(final DomainConfig dc) {
        PersistenceManagerFactoryResourceConfig result =
                dc.getResourcesConfig().getPersistenceManagerFactoryResourceConfigMap().get(getDefaultInstanceName());

        if (result == null) {
            result = createInstance(dc,
                                    getDefaultInstanceName(),
                                    null);
        }

        return result;
    }

    public static PersistenceManagerFactoryResourceConfig
    createInstance(
            final DomainConfig dc,
            final String name,
            final Map<String, String> optional) {
        return dc.getResourcesConfig().createPersistenceManagerFactoryResourceConfig(
                name, optional);
    }


    protected Container
    getProgenyContainer() {
        return getDomainConfig();
    }

    protected String
    getProgenyJ2EEType() {
        return XTypes.PERSISTENCE_MANAGER_FACTORY_RESOURCE_CONFIG;
    }


    protected void
    removeProgeny(final String name) {
        getDomainConfig().getResourcesConfig().removePersistenceManagerFactoryResourceConfig(name);
    }

    protected final AMXConfig
    createProgeny(
            final String name,
            final Map<String, String> options) {
        final PersistenceManagerFactoryResourceConfig config =
                getDomainConfig().getResourcesConfig().createPersistenceManagerFactoryResourceConfig(name, options);

        addReference(config);

        return (config);
    }
}


