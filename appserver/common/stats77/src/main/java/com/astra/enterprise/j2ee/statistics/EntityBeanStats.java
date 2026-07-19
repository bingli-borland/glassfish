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
 * Specifies statistics provided by entity beans. 
 */
public interface EntityBeanStats extends EJBStats {
    /**
     * Number of beans in the ready state.
     */
    RangeStatistic getReadyCount();

    /**
     * Number of beans in the pooled state.
     */
    RangeStatistic getPooledCount();
}
