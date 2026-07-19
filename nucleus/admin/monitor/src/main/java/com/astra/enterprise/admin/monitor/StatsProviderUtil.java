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


package com.astra.enterprise.admin.monitor;

import com.astra.enterprise.api.monitoring.ContainerMonitoring;
import com.astra.enterprise.flashlight.client.ProbeClientMethodHandle;

import java.util.Collection;
import java.util.logging.Level;

public class StatsProviderUtil {

    private static StatsProviderManagerDelegateImpl spmd; // populate this during our initilaization process

    public static void setStatsProviderManagerDelegate(StatsProviderManagerDelegateImpl lspmd) {
        spmd = lspmd;
    }

    public static void setHandlesForStatsProviders(Object statsProvider, Collection<ProbeClientMethodHandle> handles) {
        if (spmd == null) {
            return;
        }
        // save the handles also against statsProvider so you can unregister when statsProvider is unregistered
        if (handles != null) {
            spmd.setHandlesForStatsProviders(statsProvider, handles);
        }
    }

    public static Boolean isMonitoringEnabled(String configElement) {
        return spmd == null ? Boolean.FALSE : spmd.getEnabledValue(configElement);
    }
}
