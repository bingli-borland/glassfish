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
 * Specifies the statistics provided by session beans of both stateful and stateless types. 
 */
public interface SessionBeanStats extends EJBStats {
    /**
     * Number of beans in the method-ready state. 
     */
    RangeStatistic getMethodReadyCount();
}
