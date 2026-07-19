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

/** Specifies the statistics provided by a JMS message producer or a JMS message consumer. */
public interface JMSEndpointStats extends Stats {
    /** Number of messages sent or received. */
    CountStatistic getMessageCount();

    /** Number of pending messages. */
    CountStatistic getPendingMessageCount();

    /** Number of messages that expired before delivery. */
    CountStatistic getExpiredMessageCount();

    /** Time spent by a message before being delivered. */
    TimeStatistic getMessageWaitTime();
}
