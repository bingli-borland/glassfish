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
import com.sun.appserv.management.config.ClusterConfig;
import com.sun.appserv.management.config.DomainConfig;
import com.astra.enterprise.admin.amxtest.ClusterSupportRequired;

import java.util.Map;

/**
 Test the creation/removal of ClusterConfig
 */
public final class ClusterConfigTest
        extends ConfigMgrTestBase
        implements ClusterSupportRequired {
    public ClusterConfigTest() {
        if (checkNotOffline("ensureDefaultInstance")) {
            ensureDefaultInstance(getDomainConfig());
        }
    }

    public static String
    getDefaultInstanceName() {
        return getDefaultInstanceName("test-cluster");
    }

    public static ClusterConfig
    ensureDefaultInstance(final DomainConfig domainConfig) {
        ClusterConfig result =
                domainConfig.getClustersConfig().getClusterConfigMap().get(getDefaultInstanceName());

        if (result == null) {
            result = domainConfig.getClustersConfig().createClusterConfig(
                    getDefaultInstanceName(), null, null);
        }

        return result;
    }

    protected Container
    getProgenyContainer() {
        return getDomainConfig();
    }

    protected String
    getProgenyJ2EEType() {
        return XTypes.CLUSTER_CONFIG;
    }


    protected void
    removeProgeny(final String name) {
        getDomainConfig().getClustersConfig().removeClusterConfig(name);
    }


    protected final AMXConfig
    createProgeny(
            final String name,
            final Map<String, String> options) {
        assert (name != null && name.length() >= 1);
        return getDomainConfig().getClustersConfig().createClusterConfig(name, null, options);
    }

    public void
    testCreateWithIllegalConfig() {
        try {
            getDomainConfig().getClustersConfig().createClusterConfig("dummy-cluster-1", "no such config", null);
            failure("expecting failure creating cluster with illegal config name");

            getDomainConfig().getClustersConfig().createClusterConfig("dummy-cluster-2", "server-config", null);
            failure("expecting failure creating cluster with name 'server-config'");

            getDomainConfig().getClustersConfig().createClusterConfig("dummy-cluster-2", "default-config", null);
            failure("expecting failure creating name 'default-config'");
        }
        catch (Exception e) {
            // good
        }
    }
}








