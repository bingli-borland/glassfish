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


package com.astra.enterprise.j2ee.statistics;

/**
 * Specifies the statistics provided by a stateful session bean. 
 */
public interface StatefulSessionBeanStats extends SessionBeanStats {
    /**
     * Number of beans that are in the passive state. 
     */
    RangeStatistic getPassiveCount();
}
