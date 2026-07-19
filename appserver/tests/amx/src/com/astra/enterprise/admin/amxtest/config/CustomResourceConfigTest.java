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
import com.sun.appserv.management.config.CustomResourceConfig;
import com.sun.appserv.management.config.DomainConfig;

import java.util.HashMap;
import java.util.Map;

/**
 */
public final class CustomResourceConfigTest
        extends ResourceConfigTestBase {
    static final Map<String, String> OPTIONAL = new HashMap<String, String>();

    // doesn't exist, just give a syntactically valid name
    static private final String RES_TYPE = "CustomResourceConfigTest.Dummy";
    static private final String FACTORY_CLASS =
            "com.astra.enterprise.admin.amxtest.config.CustomResourceConfigTestDummy";

    public CustomResourceConfigTest() {
        if (checkNotOffline("ensureDefaultInstance")) {
            ensureDefaultInstance(getDomainConfig());
        }
    }

    public static String
    getDefaultInstanceName() {
        return getDefaultInstanceName("CustomResourceConfig");
    }


    public static CustomResourceConfig
    ensureDefaultInstance(final DomainConfig domainConfig) {
        CustomResourceConfig result =
                domainConfig.getResourcesConfig().getCustomResourceConfigMap().get(getDefaultInstanceName());

        if (result == null) {
            result = createInstance(domainConfig,
                                    getDefaultInstanceName(), RES_TYPE, FACTORY_CLASS, null);
        }

        return result;
    }

    public static CustomResourceConfig
    createInstance(
            final DomainConfig domainConfig,
            final String name,
            final String resType,
            final String factoryClass,
            final Map<String, String> optional) {
        final CustomResourceConfig config =
                domainConfig.getResourcesConfig().createCustomResourceConfig(name, resType, factoryClass, optional);

        return config;
    }


    protected Container
    getProgenyContainer() {
        return getDomainConfig();
    }

    protected String
    getProgenyJ2EEType() {
        return XTypes.CUSTOM_RESOURCE_CONFIG;
    }


    protected void
    removeProgeny(final String name) {
        getDomainConfig().getResourcesConfig().removeCustomResourceConfig(name);
    }

    protected String
    getProgenyTestName() {
        return ("CustomResourceConfigTest");
    }

    protected final AMXConfig
    createProgeny(
            final String name,
            final Map<String, String> options) {
        final CustomResourceConfig config =
                createInstance(getDomainConfig(), name, RES_TYPE, FACTORY_CLASS, options);

        addReference(config);

        return config;
    }
}


