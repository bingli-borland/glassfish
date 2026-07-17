/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package com.astra.enterprise.j2ee.statistics;

/**
 * Specifies statistics provided by all EJB component types. 
 */
public interface EJBStats extends Stats {
    /**
     * Number of times create was called. 
     */
    CountStatistic getCreateCount();

    /**
     * Number of times remove was called. 
     */
    CountStatistic getRemoveCount();
}
