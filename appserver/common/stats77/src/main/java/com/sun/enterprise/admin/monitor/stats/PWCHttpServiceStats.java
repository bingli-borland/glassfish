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

/**
 *
 * @author  nsegura
 */

import com.astra.enterprise.j2ee.statistics.CountStatistic;
import com.astra.enterprise.j2ee.statistics.Stats;
import com.sun.enterprise.admin.monitor.stats.StringStatistic;
/**
 * Contains Statistical Information for the HttpService
 */
public interface PWCHttpServiceStats extends Stats {
    
    /** 
     * Returns HttpService Id
     * @return HttpService Id
     */
    public StringStatistic getID();
    
    /** 
     * Returns the HttpService Version
     * @return HttpService Version
     */
    public StringStatistic getVersionServer();
    
    /** 
     * Returns the Time the HttpService Was Started
     * @return Time HttpService Started
     */
    public StringStatistic getTimeStarted();
    
    /** Returns the amount of seconds the HttpService has been running
     * @return seconds HttpService has been running
     */
    public CountStatistic getSecondsRunning();
       
    /** Returns the max amount of threads
     * @return the max amount of threads
     */
    public CountStatistic getMaxThreads();
    
    /** 
     * The Max amount of virtual servers
     * @return Max amount of virtual servers
     */
    public CountStatistic getMaxVirtualServers();
    
    /** 
     * Returns 1 if profiling is enabled, otherwise 0
     * @return profile enabled?
     */
    public CountStatistic getFlagProfilingEnabled();
    
    /** 
     * Returns 1 if virtual server overflow is enable, otherwise 0
     * @return virtual sever overflow enabled?
     */
    public CountStatistic getFlagVirtualServerOverflow();
    
    /** 
     * Returns the average load in the last minute
     * @return average 1 minute load
     */
    public CountStatistic getLoad1MinuteAverage();
    
    /** 
     * Returns the average load for the last 5 minutes
     * @return average 5 minute load
     */
    public CountStatistic getLoad5MinuteAverage();
    
    /** 
     * Returns the average load for the last 15 minutes
     * @return average 15 minute load
     */
    public CountStatistic getLoad15MinuteAverage();
    
    /**
     * Returns the rate of bytes transmitted
     * @return byte trasmission rate
     */    
    public CountStatistic getRateBytesTransmitted();
    
    /** 
     * Returns the rate of bytes received
     * @return byte receive rate
     */    
    public CountStatistic getRateBytesReceived();
    
}
