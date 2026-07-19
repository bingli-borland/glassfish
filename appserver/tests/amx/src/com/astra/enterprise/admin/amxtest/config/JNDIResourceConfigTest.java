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
import com.sun.appserv.management.config.JNDIResourceConfig;

import java.util.Map;

/**
 */
public final class JNDIResourceConfigTest
        extends ResourceConfigTestBase {
    private static final String JNDI_RESOURCE_JNDI_LOOKUP_NAME = "jndi/jndiTest";
    private static final String JNDI_RESOURCE_RES_TYPE = "javax.sql.DataSource";
    private static final String JNDI_RESOURCE_FACTORY_CLASS = "com.sun.jdo.spi.persistence.support.sqlstore.impl.PersistenceManagerFactoryImpl";
    private static final Map<String, String> OPTIONAL = null;

    public JNDIResourceConfigTest() {
        if (checkNotOffline("ensureDefaultInstance")) {
            ensureDefaultInstance(getDomainConfig());
        }
    }

    public static String
    getDefaultInstanceName() {
        return getDefaultInstanceName("JNDIResourceConfig");
    }

    public static JNDIResourceConfig
    ensureDefaultInstance(final DomainConfig dc) {
        JNDIResourceConfig result =
                dc.getResourcesConfig().getJNDIResourceConfigMap().get(getDefaultInstanceName());

        if (result == null) {
            result = createInstance(dc,
                                    getDefaultInstanceName(),
                                    JNDI_RESOURCE_JNDI_LOOKUP_NAME,
                                    JNDI_RESOURCE_RES_TYPE,
                                    JNDI_RESOURCE_FACTORY_CLASS,
                                    OPTIONAL);
        }

        return result;
    }

    public static JNDIResourceConfig
    createInstance(
            final DomainConfig dc,
            final String name,
            final String jndiLookupName,
            final String resType,
            final String factoryClass,
            final Map<String, String> optional) {
        return dc.getResourcesConfig().createJNDIResourceConfig(
                name, jndiLookupName, resType, factoryClass, optional);
    }


    protected Container
    getProgenyContainer() {
        return getDomainConfig();
    }

    protected String
    getProgenyJ2EEType() {
        return XTypes.JNDI_RESOURCE_CONFIG;
    }


    protected void
    removeProgeny(final String name) {
        final JNDIResourceConfig item =
                getDomainConfig().getResourcesConfig().getJNDIResourceConfigMap().get(name);

        getDomainConfig().getResourcesConfig().removeJNDIResourceConfig(name);
    }

    protected final AMXConfig
    createProgeny(
            final String name,
            final Map<String, String> options) {
        final JNDIResourceConfig config = getDomainConfig().getResourcesConfig().createJNDIResourceConfig(name,
                                                                                     JNDI_RESOURCE_JNDI_LOOKUP_NAME,
                                                                                     JNDI_RESOURCE_RES_TYPE,
                                                                                     JNDI_RESOURCE_FACTORY_CLASS,
                                                                                     options);

        addReference(config);

        return (config);
    }
}


