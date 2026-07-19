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


package com.astra.enterprise.admin.amxtest.monitor;

import com.sun.appserv.management.base.XTypes;
import com.sun.appserv.management.monitor.JDBCConnectionPoolMonitor;
import com.sun.appserv.management.monitor.MonitoringStats;
import com.sun.appserv.management.monitor.statistics.AltJDBCConnectionPoolStats;


public final class JDBCConnectionPoolStatsTest
        extends ConnectionPoolStatsTest {
    public JDBCConnectionPoolStatsTest() {
    }


    public void
    nextMonitor(final MonitoringStats ms) {
        final JDBCConnectionPoolMonitor m = (JDBCConnectionPoolMonitor) ms;
        final AltJDBCConnectionPoolStats s = m.getAltJDBCConnectionPoolStats();

        accessAllStatistics(s);
    }


    public void
    testJDBCConnectionPoolStats() {
        final long start = now();

        final int numMonitors = iterateAllMonitors(XTypes.JDBC_CONNECTION_POOL_MONITOR);

        printElapsed("testConnectorConnectionPoolStats", numMonitors, start);
    }

}






