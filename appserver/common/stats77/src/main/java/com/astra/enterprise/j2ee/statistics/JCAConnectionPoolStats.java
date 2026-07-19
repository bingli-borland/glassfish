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
 * Specifies the statistics provided by a JCA Connection Pool
 *
 */
public interface JCAConnectionPoolStats extends JCAConnectionStats {
    /**
     * The number of connections closed
     * @return CountStatistic
     */
    CountStatistic getCloseCount();

    /**
     * The number of connections created
     * @return CountStatistic
     */
    CountStatistic getCreateCount();

    /**
     * The number of free connections in the pool
     * @return BoundedRangeStatistic
     */
    BoundedRangeStatistic getFreePoolSize();

    /**
     * The size of the connection pool
     * @return BoundedRangeStatistic
     */
    BoundedRangeStatistic getPoolSize();

    /**
     * The number of threads waiting for a connection
     * @return BoundedRangeStatistic
     */
    RangeStatistic getWaitingThreadCount();
}
