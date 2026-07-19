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
 * Specifies statistics provided by a JCA resource
 */
public interface JCAStats extends Stats {
    /**
     * Returns an array of JCAConnectionStats that provide statistics about
     * the non-pooled connections associated with the referencing JCA resource statistics
     * @return JCAConnectionStats []
     */
    JCAConnectionStats[] getConnections();

    /**
     * Returns an array of JCAConnectionPool Stats that provide statistics about
     * the connection pools associated with the referencing JCA resource statistics
     * @return JCAConnectionPoolStats []
     */
    JCAConnectionPoolStats[] getConnectionPools();
}
