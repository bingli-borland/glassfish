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
* $Header: /cvs/glassfish/admin/mbeanapi-impl/tests/com.astra.enterprise.admin.amxtest/client/ProxyFactoryTest.java,v 1.5 2007/05/05 05:23:54 tcfujii Exp $
* $Revision: 1.5 $
* $Date: 2007/05/05 05:23:54 $
*/
package com.astra.enterprise.admin.amxtest.client;

import com.sun.appserv.management.base.NotificationService;
import com.sun.appserv.management.base.NotificationServiceMgr;
import com.sun.appserv.management.base.Util;
import com.sun.appserv.management.client.ProxyFactory;
import com.astra.enterprise.admin.amxtest.AMXTestBase;
import com.astra.enterprise.admin.amxtest.Capabilities;

import javax.management.InstanceNotFoundException;
import javax.management.ObjectName;


/**
 */
public final class ProxyFactoryTest
        extends AMXTestBase {
    public ProxyFactoryTest() {
    }

    public static Capabilities
    getCapabilities() {
        return getOfflineCapableCapabilities(false);
    }


    /**
     Verify that when an MBean is removed, the ProxyFactory
     detects this, and removes any proxy from its cache.
     */
    public void
    testProxyFactoryDetectsMBeanRemoved()
            throws InstanceNotFoundException {
        // use the NotificationServiceMgr as a convenient way of making
        // an MBean (a NotificationService) come and go.
        final NotificationServiceMgr mgr = getDomainRoot().getNotificationServiceMgr();
        final NotificationService ns = mgr.createNotificationService("UserData", 10);
        final ObjectName nsObjectName = Util.getObjectName(ns);
        assert (ns.getUserData().equals("UserData"));

        final ProxyFactory factory = getProxyFactory();
        final NotificationService proxy =
                factory.getProxy(nsObjectName, NotificationService.class, false);
        assert (proxy == ns) : "proxies differ: " + ns + "\n" + proxy;

        mgr.removeNotificationService(ns.getName());

        int iterations = 0;
        long sleepMillis = 10;
        while (factory.getProxy(nsObjectName, NotificationService.class, false) != null) {
            mySleep(sleepMillis);
            if (sleepMillis >= 400) {
                trace("testProxyFactoryDetectsMBeanRemoved: waiting for proxy to be removed");
            }
            sleepMillis *= 2;
        }
    }
}









