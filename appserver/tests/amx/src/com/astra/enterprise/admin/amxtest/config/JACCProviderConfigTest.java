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
import com.sun.appserv.management.config.JACCProviderConfig;
import com.sun.appserv.management.config.SecurityServiceConfig;

import java.util.Map;

/**
 */
public final class JACCProviderConfigTest
        extends ConfigMgrTestBase {
    static final String PROVIDER = "com.sun.enterprise.security.provider.PolicyWrapper";
    static final String PROVIDER_FACTORY = "com.sun.enterprise.security.provider.PolicyConfigurationFactoryImpl";
    static final Map<String, String> RESERVED = null;

    public JACCProviderConfigTest() {
        if (checkNotOffline("ensureDefaultInstance")) {
            ensureDefaultInstance(getConfigConfig().getSecurityServiceConfig());
        }
    }

    public static String
    getDefaultInstanceName() {
        return getDefaultInstanceName("JACCProviderConfig");
    }

    public static JACCProviderConfig
    ensureDefaultInstance(final SecurityServiceConfig ss) {
        JACCProviderConfig result = ss.getJACCProviderConfigMap().get(getDefaultInstanceName());

        if (result == null) {
            result = createInstance(ss, getDefaultInstanceName(), PROVIDER, PROVIDER_FACTORY);
        }

        return result;
    }

    public static JACCProviderConfig
    createInstance(
            final SecurityServiceConfig ss,
            final String name,
            final String policyProvider,
            final String policyConfigurationFactoryProvider) {
        return ss.createJACCProviderConfig(name,
                                           policyProvider, policyConfigurationFactoryProvider, null);
    }


    protected Container
    getProgenyContainer() {
        return getConfigConfig().getSecurityServiceConfig();
    }

    protected String
    getProgenyJ2EEType() {
        return XTypes.JACC_PROVIDER_CONFIG;
    }


    protected void
    removeProgeny(final String name) {
        getConfigConfig().getSecurityServiceConfig().removeJACCProviderConfig(name);
    }

    protected final AMXConfig
    createProgeny(
            final String name,
            final Map<String, String> options) {
        return getConfigConfig().getSecurityServiceConfig().createJACCProviderConfig(name, PROVIDER, PROVIDER_FACTORY, options);
    }
}


