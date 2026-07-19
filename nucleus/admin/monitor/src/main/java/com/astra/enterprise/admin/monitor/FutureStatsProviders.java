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

import java.util.*;
import java.util.concurrent.*;
import org.glassfish.external.probe.provider.StatsProviderInfo;

/**
 * Note that this class is not public...
 * THREAD SAFE CLASS!
 * @author bnevins
 */
class FutureStatsProviders {
    static void add(StatsProviderInfo spInfo){
        if(spInfo != null)
            data.add(spInfo);
    }
    
    static void remove(StatsProviderInfo spInfo){
        if(spInfo != null)
            data.remove(spInfo);
    }

    // does NOT support the remove operation
    static Iterator<StatsProviderInfo> iterator() {
        return data.iterator();
    }

    static boolean isEmpty() {
        return data.isEmpty();
    }
    private FutureStatsProviders() {
    }


    private final static Set data = new CopyOnWriteArraySet<StatsProviderInfo>();
}
