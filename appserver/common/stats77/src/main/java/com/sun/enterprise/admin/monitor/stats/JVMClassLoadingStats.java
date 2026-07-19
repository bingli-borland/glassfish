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
 * about the JVM Classloading subsystem
 * @since 8.1
 */
public interface JVMClassLoadingStats extends Stats {
    
    /**
     * Returns the number of classes that are currently loaded 
     * in the JVM
     * @return CountStatistic   The total number of classes currently loaded
     */
    public CountStatistic getLoadedClassCount();
    
    /**
     * Returns the total number of classes that have been loaded, 
     * since the JVM began execution
     * @return CountStatistic   The total number of classes loaded
     */
    public CountStatistic getTotalLoadedClassCount();
    
    /**
     * Returns the number of classes that have been unloaded from the JVM
     * @return CountStatistic   number of unloaded classes
     */
    public CountStatistic getUnloadedClassCount();
    
}
