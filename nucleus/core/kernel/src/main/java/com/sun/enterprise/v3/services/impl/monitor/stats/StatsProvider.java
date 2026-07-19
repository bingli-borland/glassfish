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


package com.sun.enterprise.v3.services.impl.monitor.stats;

/**
 * General <tt>StatsProvider</tt> interface.
 *
 * @author Alexey Stashok
 */
public interface StatsProvider {
    /**
     * Get object, from which <tt>StatsProvider</tt> can get statistics directly
     * without listening emitting events.
     *
     * @return statistics
     */
    public Object getStatsObject();
    
    /**
     * Set object, from which <tt>StatsProvider</tt> can get statistics directly
     * without listening emitting events.
     *
     * @param object statistics
     */
    public void setStatsObject(Object object);
}
