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
 * A Stats interface to represent the  statistical data exposed by the
 * Ejb Timer Service.
 * @author  Murali Vempaty
 * @since   SJSAS8.1
 */
public interface TimerServiceStats extends Stats {
    
    // Statistics for all the timers in the system
    
    /**
     * Total number of timers created in the system
     * @return CountStatistic
     */
    public CountStatistic getNumTimersCreated();
    
    /**
     * Total number of timers delivered by the system
     * @return CountStatistic
     */
    public CountStatistic getNumTimersDelivered();
    
    /**
     * Total number of timers removed from the system
     * @return CountStatistic
     */
    public CountStatistic getNumTimersRemoved();    
}
