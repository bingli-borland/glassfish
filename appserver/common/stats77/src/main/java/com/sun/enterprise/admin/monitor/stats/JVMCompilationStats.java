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


package com.sun.enterprise.admin.monitor.stats;
import com.astra.enterprise.j2ee.statistics.Stats;
import com.astra.enterprise.j2ee.statistics.CountStatistic;
import com.sun.enterprise.admin.monitor.stats.StringStatistic;

/**
 * A Stats interface, to expose the monitoring information 
 * about the JVM Compilation subsystem
 * @since 8.1
 */
public interface JVMCompilationStats extends Stats {
    
    /**
     * Returns the name of the JIT Compiler
     * @return StringStatistic  The name of the JIT compiler
     */
    public StringStatistic getName();
    
    /**
     * Returns the accumulated time in milliseconds, that was spent
     * in compilation
     * @return CountStatistic   Compilation time in milliseconds
     */
    public CountStatistic getTotalCompilationTime();
    
}
