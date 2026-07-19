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

import com.sun.appserv.management.DomainRoot;
import com.sun.appserv.management.base.SystemInfo;
import com.sun.appserv.management.base.Util;
import com.sun.appserv.management.config.ConfigConfig;
import com.sun.appserv.management.config.DomainConfig;
import com.sun.appserv.management.util.misc.StringUtil;
import com.astra.enterprise.admin.amxtest.AMXTestBase;
import com.astra.enterprise.admin.amxtest.MultipleServerSupportRequired;

import java.util.Map;


/**
 */
public final class ConfigConfigTest
        extends AMXTestBase
        implements MultipleServerSupportRequired {
    public ConfigConfigTest() {
        if (checkNotOffline("ensureDefaultInstance")) {
            ensureDefaultInstance(getDomainRoot());
        }

    }

    public static ConfigConfig
    ensureDefaultInstance(final DomainRoot domainRoot) {
        ConfigConfig config = null;

        final DomainConfig domainConfig = domainRoot.getDomainConfig();
        final Map<String, ConfigConfig> existing = domainConfig.getConfigsConfig().getConfigConfigMap();

        if (supportsMultipleServers(domainRoot)) {
            config = existing.get(getDefaultInstanceName(domainRoot));
            if (config == null) {
                final ConfigSetup setup = new ConfigSetup(domainRoot);
                config = setup.createConfig(getDefaultInstanceName(domainRoot));
            }
        } else {
            config = existing.get(PE_CONFIG_NAME);
            assert (config != null) : "No config named " + StringUtil.quote(PE_CONFIG_NAME);
        }
        return config;
    }

    public static String
    getDefaultInstanceName(final DomainRoot domainRoot) {
        String name = null;

        if (domainRoot.getSystemInfo().supportsFeature(SystemInfo.MULTIPLE_SERVERS_FEATURE)) {
            name = getDefaultInstanceName("ConfigConfigTest");
        } else {
            name = PE_CONFIG_NAME;
        }
        return name;
    }


    private ConfigConfig
    create(final String name)
            throws Throwable {
        final ConfigSetup setup = new ConfigSetup(getDomainRoot());

        setup.removeConfig(name);

        final ConfigConfig config = setup.createConfig(name);
        assert (name.equals(config.getName()));

        // see that it responds to a request
        final Map<String, Object> attrs = Util.getExtra(config).getAllAttributes();
        //printVerbose( "Attributes for config " + config.getName() + ":" );
        //printVerbose( MapUtil.toString( attrs, NEWLINE ) );

        return config;
    }

    public void
    testCreateRemove()
            throws Throwable {
        if (!checkNotOffline("testCreateRemove")) {
            return;
        }

        final String NAME = "ConfigConfigTest.testCreateRemove";

        final Map<String, ConfigConfig> before = getDomainConfig().getConfigsConfig().getConfigConfigMap();

        final int NUM = 2;
        final ConfigConfig[] configs = new ConfigConfig[NUM];

        for (int i = 0; i < NUM; ++i) {
            configs[i] = create(NAME + i);
        }

        final ConfigSetup setup = new ConfigSetup(getDomainRoot());
        for (final ConfigConfig config : configs) {
            setup.removeConfig(config.getName());

            // verify that the config is gone
            try {
                Util.getExtra(config).getAllAttributes();
                fail("Config " + config.getName() + " should no longer exist");
            }
            catch (Exception e) {
                // good, we expected to be here
            }
        }

        final Map<String, ConfigConfig> after = getDomainConfig().getConfigsConfig().getConfigConfigMap();
        assert (before.keySet().equals(after.keySet()));
    }
}



























