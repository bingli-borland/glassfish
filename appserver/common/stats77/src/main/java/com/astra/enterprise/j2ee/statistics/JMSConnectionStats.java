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
 * Specifies the statistics provided by a JMS connection
 *
 * @author Hans Hrasna
 */
public interface JMSConnectionStats extends Stats {
    /**
     * Returns an array of JMSSessionStats that provide statistics
     * about the sessions associated with the referencing JMSConnectionStats.
     */
    JMSSessionStats[] getSessions();

    /**
     * Returns the transactional state of this JMS connection.
     * If true, indicates that this JMS connection is transactional.
     */
    boolean isTransactional();

}
