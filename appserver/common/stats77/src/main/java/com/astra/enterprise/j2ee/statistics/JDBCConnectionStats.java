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
 * Specifies the statistics provided by all (pooled and non-pooled) JDBC connections.
 */
public interface JDBCConnectionStats extends Stats {
     /**
     * Identifies the JDBC driver for the corresponding JDBCConnection.
     */
    String getJdbcDataSource();

    /**
     * Time spent waiting for a connection to be available. 
     */
    TimeStatistic getWaitTime();

    /**
     * Time spent using a connection. 
     */
    TimeStatistic getUseTime();
}
