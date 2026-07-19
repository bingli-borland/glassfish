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
* $Header: /cvs/glassfish/admin/mbeanapi-impl/tests/com.astra.enterprise.admin.amxtest/monitor/JMXMonitorMgrTest.java,v 1.5 2007/05/05 05:24:05 tcfujii Exp $
* $Revision: 1.5 $
* $Date: 2007/05/05 05:24:05 $
*/
package com.astra.enterprise.admin.amxtest.monitor;

import com.sun.appserv.management.base.Util;
import com.sun.appserv.management.monitor.AMXStringMonitor;
import com.sun.appserv.management.monitor.JMXMonitorMgr;
import com.astra.enterprise.admin.amxtest.AMXTestBase;

import javax.management.ObjectName;
import java.io.IOException;

/**
 */
public final class JMXMonitorMgrTest
        extends AMXTestBase {
    public JMXMonitorMgrTest() {
    }

    public JMXMonitorMgr
    getMgr() {
        return (getDomainRoot().getJMXMonitorMgr());
    }

    public void
    testGetMgr() {
        final JMXMonitorMgr mgr = getMgr();
        assert (mgr != null);
    }

    public void
    testCreateRemoveStringMonitor()
            throws IOException {
        final JMXMonitorMgr mgr = getMgr();

        final AMXStringMonitor mon = mgr.createStringMonitor(getClass().getName() + "Test");
        final ObjectName objectName = Util.getObjectName(mon);

        mon.setObservedAttribute("Group");
        final ObjectName observee = Util.getObjectName(mgr);
        assert (observee != null);
        mon.addObservedObject(observee);
        assert mon.containsObservedObject(observee);
        mon.removeObservedObject(observee);

        assert (getConnection().isRegistered(objectName));
        mgr.remove(mon.getName());
        assert (!getConnection().isRegistered(objectName));
    }
}


