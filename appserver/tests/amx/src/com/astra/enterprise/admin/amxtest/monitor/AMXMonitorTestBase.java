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
* $Header: /cvs/glassfish/admin/mbeanapi-impl/tests/com.astra.enterprise.admin.amxtest/monitor/AMXMonitorTestBase.java,v 1.6 2007/05/05 05:24:05 tcfujii Exp $
* $Revision: 1.6 $
* $Date: 2007/05/05 05:24:05 $
*/
package com.astra.enterprise.admin.amxtest.monitor;

import com.sun.appserv.management.monitor.MonitoringRoot;
import com.sun.appserv.management.monitor.ServerRootMonitor;
import com.astra.enterprise.admin.amxtest.AMXTestBase;

/**
 */
public abstract class AMXMonitorTestBase
        extends AMXTestBase {
    public AMXMonitorTestBase() {
    }

    protected final MonitoringRoot
    getMonitoringRoot() {
        return getDomainRoot().getMonitoringRoot();
    }

    protected final ServerRootMonitor
    getServerRootMonitor(final String name) {
        return
                getMonitoringRoot().getServerRootMonitorMap().get(name);
    }
}


