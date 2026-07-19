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
import com.astra.enterprise.j2ee.statistics.Stats;
import com.sun.enterprise.admin.monitor.stats.StringStatistic;

/** 
 * Statistical information relevant to a virtual server 
 */
public interface PWCVirtualServerStats extends Stats {
    
    /** 
     * Returns the virtual server ID
     * @return virtual server ID
     */    
    public StringStatistic getId();

    /** 
     * Returns the current virtual server mode:
     * unknown/active
     * @return virtual server mode
     */    
    public StringStatistic getMode();
    
    /** 
     * Returns the hosts related to this virtual server
     * @return hosts
     */    
    public StringStatistic getHosts();
    
    /** 
     * Returns the interfaces related to this virtual server
     * @return interfaces
     */    
    public StringStatistic getInterfaces();
    
}
