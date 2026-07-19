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
 * Specifies the statistics provided by a Java VM. 
 */
public interface JVMStats extends Stats {
    /**
     * Amount of time the JVM has been running. 
     */
    CountStatistic getUpTime();

    /**
     * Size of the JVM's heap. 
     */
    BoundedRangeStatistic getHeapSize();
}
