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
 * Specifies the statistics provided by a JMS Resource
 *
 * @author Hans Hrasna
 */
public interface JMSStats extends Stats {
    /**
     * Returns an array of JMSConnectionStats that provide statistics about the connections associated with the referencing JMS resource.
     */
    JMSConnectionStats[] getConnections();
}
