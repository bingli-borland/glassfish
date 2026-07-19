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

/**
 * A Stats interface, to expose the monitoring information 
 * about the JVM Garbage Collection subsystem
 * @since 8.1
 */
public interface JVMGarbageCollectorStats extends Stats {
    
    /**
     * Returns the total number of collections that have occurred
     * @return CountStatistic   total number of collections that occurred
     */
    public CountStatistic getCollectionCount();
    
    /**
     * Returns the accumulated collection time in milliseconds
     * @return CountStatistic collection time in milliseconds
     */
    public CountStatistic getCollectionTime();
    
}
