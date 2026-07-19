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
import com.sun.appserv.management.config.AdminObjectResourceConfig;
import com.sun.appserv.management.config.DomainConfig;

import java.util.Map;

/**
 */
public final class AdminObjectResourceConfigTest
        extends ResourceConfigTestBase {
    private static final String ADM_OBJ_RES_TYPE = "user";
    private static final String ADM_OBJ_RES_ADAPTER = "cciblackbox-tx";


    public AdminObjectResourceConfigTest() {
        if (checkNotOffline("ensureDefaultInstance")) {
            ensureDefaultInstance(getDomainConfig());
        }
    }

    public static String
    getDefaultInstanceName() {
        return getDefaultInstanceName("AdminObjectResourceConfig");
    }

    public static AdminObjectResourceConfig
    ensureDefaultInstance(final DomainConfig domainConfig) {
        AdminObjectResourceConfig result =
                domainConfig.getResourcesConfig().getAdminObjectResourceConfigMap().get(getDefaultInstanceName());

        if (result == null) {
            result = createInstance(
                    domainConfig,
                    getDefaultInstanceName(),
                    ADM_OBJ_RES_TYPE,
                    ADM_OBJ_RES_ADAPTER,
                    null);
        }

        return result;
    }

    public static AdminObjectResourceConfig
    createInstance(
            final DomainConfig domainConfig,
            final String name,
            final String resType,
            final String resAdapter,
            final Map<String, String> optional) {
        return domainConfig.getResourcesConfig().createAdminObjectResourceConfig(name,
                                                            resType, resAdapter, optional);
    }


    protected Container
    getProgenyContainer() {
        return getDomainConfig();
    }

    protected String
    getProgenyJ2EEType() {
        return XTypes.ADMIN_OBJECT_RESOURCE_CONFIG;
    }


    protected void
    removeProgeny(final String name) {
        getDomainConfig().getResourcesConfig().removeAdminObjectResourceConfig(name);
    }

    protected String
    getProgenyTestName() {
        return ("jndi/AdminObjectResourceConfigMgrTest");
    }

    protected final AMXConfig
    createProgeny(
            final String name,
            final Map<String, String> options) {
        final AdminObjectResourceConfig config = getDomainConfig().getResourcesConfig().createAdminObjectResourceConfig(
                name,
                ADM_OBJ_RES_TYPE,
                ADM_OBJ_RES_ADAPTER,
                options);

        addReference(config);

        return (config);
    }
}


