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
 * Specifies the statistics provided by a JDBC connection pool. 
 */
public interface JDBCConnectionPoolStats extends JDBCConnectionStats {
    /**
     * Number of connections created. 
     */
    CountStatistic getCreateCount();

    /**
     * Number of connections closed. 
     */
    CountStatistic getCloseCount();

    /**
     * Size of the connection pool. 
     */
    BoundedRangeStatistic getPoolSize();

    /**
     * Number of free connections in the pool. 
     */
    BoundedRangeStatistic getFreePoolSize();

    /**
     * Number of threads waiting for a connection. 
     */
    RangeStatistic getWaitingThreadCount();
}
