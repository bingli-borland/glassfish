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
* $Header: /cvs/glassfish/admin/mbeanapi-impl/tests/com.astra.enterprise.admin.amxtest/monitor/BeanCacheMonitorTest.java,v 1.5 2007/05/05 05:24:05 tcfujii Exp $
* $Revision: 1.5 $
* $Date: 2007/05/05 05:24:05 $
*/
package com.astra.enterprise.admin.amxtest.monitor;

import com.sun.appserv.management.base.QueryMgr;
import com.sun.appserv.management.base.XTypes;
import com.sun.appserv.management.monitor.BeanCacheMonitor;
import com.sun.appserv.management.monitor.statistics.EJBCacheStats;

import com.astra.enterprise.j2ee.statistics.BoundedRangeStatistic;
import com.astra.enterprise.j2ee.statistics.CountStatistic;
import java.util.Iterator;
import java.util.Set;


public final class BeanCacheMonitorTest
        extends AMXMonitorTestBase {
    public BeanCacheMonitorTest() {
    }


    public void
    testStats() {
        final QueryMgr q = getQueryMgr();

        final Set beanCacheMonitors = q.queryJ2EETypeSet(XTypes.BEAN_CACHE_MONITOR);

        if (beanCacheMonitors.size() == 0) {
            warning("BeanCacheMonitorTest: no MBeans found to test.");
        } else {
            final Iterator iter = beanCacheMonitors.iterator();

            while (iter.hasNext()) {
                final BeanCacheMonitor m = (BeanCacheMonitor) iter.next();
                final EJBCacheStats s = m.getEJBCacheStats();

                // verify that we can get each Statistic; there was a problem at one time
                final BoundedRangeStatistic b1 = s.getCacheMisses();
                final BoundedRangeStatistic b2 = s.getCacheHits();
                final BoundedRangeStatistic b3 = s.getBeansInCache();

                // these were failing
                final CountStatistic c4 = s.getPassivationSuccesses();
                final CountStatistic c3 = s.getExpiredSessionsRemoved();
                final CountStatistic c2 = s.getPassivationErrors();
                final CountStatistic c1 = s.getPassivations();

            }
        }
    }

}






