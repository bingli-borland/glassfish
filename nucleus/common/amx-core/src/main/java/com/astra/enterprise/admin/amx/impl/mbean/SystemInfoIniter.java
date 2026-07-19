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


package com.astra.enterprise.admin.amx.impl.mbean;

import static com.astra.enterprise.admin.amx.base.SystemInfo.*;

import javax.management.MBeanServer;

import com.astra.enterprise.admin.amx.impl.util.Issues;

/**
Single-use utility class to contain the  details of initializing various
SystemInfo data.  Appropriate code can be added here, but can be implemented just as
well elsewhere, most properly within the module that wishes to advertised presence of
a feature.
 */
final class SystemInfoIniter {

    private final SystemInfoImpl mSystemInfo;

    SystemInfoIniter(final MBeanServer mbeanServer, final SystemInfoImpl systemInfo) {
        mSystemInfo = systemInfo;
        Issues.getAMXIssues().notDone("How to implement supportsClusters()");
        Issues.getAMXIssues().notDone("How to implement isRunningInDomainAdminServer()");
    }

    public void init() {
        final boolean supportsClusters = supportsClusters();
        mSystemInfo.addFeature(CLUSTERS_FEATURE, supportsClusters);
        mSystemInfo.addFeature(MULTIPLE_SERVERS_FEATURE, supportsClusters);
        mSystemInfo.addFeature(RUNNING_IN_DAS_FEATURE, isRunningInDomainAdminServer());
    }

    private boolean supportsClusters() {
        return false;
    }

    private boolean isRunningInDomainAdminServer() {
        return true;
    }
}








