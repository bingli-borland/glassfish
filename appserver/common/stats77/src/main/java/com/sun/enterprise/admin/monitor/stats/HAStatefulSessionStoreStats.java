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
import com.astra.enterprise.j2ee.statistics.CountStatistic;
import com.astra.enterprise.j2ee.statistics.TimeStatistic;
import com.sun.enterprise.admin.monitor.stats.AverageRangeStatistic;

/**
 *
 * @since 8.1
 */
public interface HAStatefulSessionStoreStats extends StatefulSessionStoreStats {
    
    /**
     * Returns the total number of sessions checkpointed using this store
     * @return CountStatistic
     */
    public CountStatistic getCheckpointCount();
    
    /**
     * Returns the total number of sessions successfully checkpointed using
     * this store
     * @return CountStatistic
     */
    public CountStatistic getCheckpointSuccessCount();
    
    /**
     * Returns the total number of sessions that could not be checkpointed
     * using this store
     * @return CountStatistic
     */
    public CountStatistic getCheckpointErrorCount();
    
    /**
     * Returns the total number of bytes checkpointed by the store
     * @return AverageRangeStatistic
     */
    public AverageRangeStatistic getCheckpointedBeanSize();
    
    /**
     * Returns the time spent on checkpointing beans to the store
     * @return AverageRangeStatistic
     */
    public AverageRangeStatistic getCheckpointTime();
    
}
