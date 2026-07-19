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
 * Specifies the statistics provided by a JCA connection
 */
public interface JCAConnectionStats extends Stats {
    /** 
     * Returns the associated JCAConnectionFactory OBJECT_NAME
     * @return String the OBJECT_NAME of the managed object that identifies
     * the connection factory for this connection
     */
    String getConnectionFactory();

    /**
     * Returns the associated JCAManagedConnectionFactory OBJECT_NAME
     * @return String the OBJECT_NAME of the managed object that identifies
     * the managed connection factory for this connection
     */
    String getManagedConnectionFactory();

    /**
     * Returns the time spent waiting for a connection to be available
     * @return TimeStatistic
     */
    TimeStatistic getWaitTime();

    /**
     * Returns the time spent using a connection
     * @return TimeStatistic
     */
    TimeStatistic getUseTime();
}
