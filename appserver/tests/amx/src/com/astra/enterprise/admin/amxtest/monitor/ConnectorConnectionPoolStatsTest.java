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
import com.sun.appserv.management.monitor.ConnectorConnectionPoolMonitor;
import com.sun.appserv.management.monitor.MonitoringStats;
import com.sun.appserv.management.monitor.statistics.ConnectorConnectionPoolStats;


public final class ConnectorConnectionPoolStatsTest
        extends ConnectionPoolStatsTest {
    public ConnectorConnectionPoolStatsTest() {
    }

    public void
    testConnectorConnectionPoolStats() {
        final long start = now();

        final int numMonitors = iterateAllMonitors(XTypes.CONNECTOR_CONNECTION_POOL_MONITOR);

        printElapsed("testConnectorConnectionPoolStats", numMonitors, start);
    }

    public void
    nextMonitor(final MonitoringStats ms) {
        final ConnectorConnectionPoolMonitor m = (ConnectorConnectionPoolMonitor) ms;
        final ConnectorConnectionPoolStats s = m.getConnectorConnectionPoolStats();

        accessAllStatistics(s);
    }

}






