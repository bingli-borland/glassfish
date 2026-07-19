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


/*
* $Header: /cvs/glassfish/admin/mbeanapi-impl/tests/com.astra.enterprise.admin.amxtest/monitor/WebServiceEndpointMonitorTest.java,v 1.6 2007/05/05 05:24:05 tcfujii Exp $
* $Revision: 1.6 $
* $Date: 2007/05/05 05:24:05 $
*/
package com.astra.enterprise.admin.amxtest.monitor;

import com.sun.appserv.management.base.QueryMgr;
import com.sun.appserv.management.base.XTypes;
import com.sun.appserv.management.j2ee.statistics.NumberStatistic;
import com.sun.appserv.management.monitor.WebServiceEndpointMonitor;
import com.sun.appserv.management.monitor.statistics.WebServiceEndpointAggregateStats;

import com.astra.enterprise.j2ee.statistics.CountStatistic;
import java.util.Iterator;
import java.util.Set;


public final class WebServiceEndpointMonitorTest
        extends AMXMonitorTestBase {
    public WebServiceEndpointMonitorTest() {
    }


    public void
    testStats() {
        final QueryMgr q = getQueryMgr();

        final Set wsMonitors = q.queryJ2EETypeSet(
                XTypes.WEBSERVICE_ENDPOINT_MONITOR);

        if (wsMonitors.size() == 0) {
            warning("WebServiceEndpointMonitorTest: no MBeans found to test.");
        } else {
            Iterator itr = wsMonitors.iterator();
            while (itr.hasNext()) {
                WebServiceEndpointMonitor m = (WebServiceEndpointMonitor)
                        itr.next();

                final WebServiceEndpointAggregateStats s =
                        m.getWebServiceEndpointAggregateStats();

                // verify that we can get each Statistic;
                // there was a problem at one time

                final CountStatistic r1 = s.getTotalFaults();
                assert (r1 != null);

                final CountStatistic r2 = s.getTotalNumSuccess();
                assert (r2 != null);

                //final AverageRangeStatistic r3 = s.getResponseTime();
                //assert( r3 != null );

                final NumberStatistic c1 = s.getThroughput();
                assert (c1 != null);

                final CountStatistic c2 = s.getTotalAuthFailures();
                assert (c2 != null);

                final CountStatistic c3 = s.getTotalAuthSuccesses();
                assert (c3 != null);

            }
        }
    }

}






