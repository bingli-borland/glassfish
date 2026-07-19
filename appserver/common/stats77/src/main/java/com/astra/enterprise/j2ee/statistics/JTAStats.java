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
 * Specifies the statistics provided by a JTA resource. 
 */
public interface JTAStats extends Stats {
    /**
     * Number of active transactions. 
     */
    CountStatistic getActiveCount();

    /**
     * Number of committed transactions. 
     */
    CountStatistic getCommittedCount();

    /**
     * Number of rolled-back transactions. 
     */
    CountStatistic getRolledbackCount();
}
