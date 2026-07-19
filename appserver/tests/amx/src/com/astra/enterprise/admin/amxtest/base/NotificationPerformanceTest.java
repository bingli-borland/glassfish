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


package com.astra.enterprise.admin.amxtest.base;

import com.sun.appserv.management.base.Util;
import com.astra.enterprise.admin.amx.mbean.TestDummy;
import com.astra.enterprise.admin.amx.mbean.TestDummyMBean;
import com.astra.enterprise.admin.amxtest.JMXTestBase;

import javax.management.JMException;
import javax.management.MBeanServerConnection;
import javax.management.ObjectName;
import java.io.IOException;

import com.astra.enterprise.admin.amxtest.JMXTestBase;

/**
 */
public final class NotificationPerformanceTest
        extends JMXTestBase {
    // built-into server already
    private static final String IMPL_CLASSNAME = TestDummy.class.getName();

    public NotificationPerformanceTest() {
    }

    private ObjectName
    createTestDummy(final String name)
            throws JMException, IOException {
        ObjectName objectName =
                Util.newObjectName("NotificationPerformanceTest:name=" + name);

        final MBeanServerConnection conn = getMBeanServerConnection();

        if (!conn.isRegistered(objectName)) {
            objectName =
                    conn.createMBean(IMPL_CLASSNAME, objectName).getObjectName();
        }

        return objectName;
    }

    public void
    testNotificationPerformance()
            throws JMException, IOException {
        final ObjectName objectName = createTestDummy("testNotificationPerformance");

        final TestDummyMBean test = newProxy(objectName, TestDummyMBean.class);

        final int ITER = 10;
        final int COUNT = 1024 * 1024;

        for (int iter = 0; iter < ITER; ++iter) {
            final long elapsed =
                    test.emitNotifications("NotificationPerformanceTest.test", COUNT);

            final float rate = (elapsed == 0) ? (float) 0.0 : (1000 * ((float) COUNT / (float) elapsed));
            final String rateString = (elapsed == 0) ? "N/A" : "" + (int) rate;

            System.out.println("Millis to emit " + COUNT + " Notifications: " + elapsed +
                    " = " + rateString + " notifications/sec");
        }
    }
}


























