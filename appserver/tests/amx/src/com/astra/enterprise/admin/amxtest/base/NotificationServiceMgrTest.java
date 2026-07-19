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
* $Header: /cvs/glassfish/admin/mbeanapi-impl/tests/com.astra.enterprise.admin.amxtest/base/NotificationServiceMgrTest.java,v 1.4 2007/05/05 05:23:53 tcfujii Exp $
* $Revision: 1.4 $
* $Date: 2007/05/05 05:23:53 $
*/
package com.astra.enterprise.admin.amxtest.base;

import com.sun.appserv.management.base.NotificationService;
import com.sun.appserv.management.base.NotificationServiceMgr;
import com.sun.appserv.management.base.Util;
import com.astra.enterprise.admin.amxtest.AMXTestBase;
import com.astra.enterprise.admin.amxtest.Capabilities;

import javax.management.ObjectName;

/**
 */
public final class NotificationServiceMgrTest
        extends AMXTestBase {
    public NotificationServiceMgrTest() {
    }

    public static Capabilities
    getCapabilities() {
        return getOfflineCapableCapabilities(true);
    }

    public void
    testGet() {
        assert (getNotificationServiceMgr() != null);
    }

    public void
    testCreateRemove()
            throws Exception {
        final NotificationServiceMgr proxy = getNotificationServiceMgr();

        final NotificationService service = proxy.createNotificationService("test1", 512);

        final ObjectName objectName = Util.getObjectName(service);

        proxy.removeNotificationService(service.getName());
        assert (!getConnection().isRegistered(objectName));
    }


}


