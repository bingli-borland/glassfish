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


package com.astra.enterprise.admin.monitor.jvm.statistics;

import java.lang.management.ManagementFactory;

/**
 * Provides V2 compatible JVM stats
 *
 * This is a temporary solution until we decide on the usage
 * JSR77 stats interfaces
 *
 * @author Sreenivas Munnangi
 */

public class V2JVMStats {

    private final long DEFAULT_VALUE = java.math.BigInteger.ZERO.longValue();

    public long getUptime() {
        return ManagementFactory.getRuntimeMXBean().getUptime();
    }

    public long getMin() {
        return DEFAULT_VALUE;
    }

    public long getMax() {
        return Runtime.getRuntime().maxMemory();
    }

    public long getLow() {
        return DEFAULT_VALUE;
    }

    public long getHigh() {
        return Runtime.getRuntime().totalMemory();
    }

    public long getCount() {
        return Runtime.getRuntime().totalMemory();
    }

}
