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


package com.astra.enterprise.admin.amx.impl.util;

import javax.management.*;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

import com.astra.enterprise.admin.amx.util.jmx.JMXUtil;

/**
Blocks until an MBean is UNregistered using a CountdownLatch (highly efficient).

 */
public final class UnregistrationListener implements NotificationListener {

    final MBeanServerConnection mMBeanServer;
    final ObjectName mObjectName;
    final CountDownLatch mLatch;

    public UnregistrationListener(final MBeanServerConnection conn, final ObjectName objectName) {
        mMBeanServer = conn;
        mObjectName = objectName;
        mLatch = new CountDownLatch(1);
        // DO NOT listen here; thread-safety problem
    }

    public void handleNotification(final Notification notifIn, final Object handback) {
        if (notifIn instanceof MBeanServerNotification) {
            final MBeanServerNotification notif = (MBeanServerNotification) notifIn;

            if (notif.getType().equals(MBeanServerNotification.UNREGISTRATION_NOTIFICATION) &&
                    mObjectName.equals(notif.getMBeanName())) {
                mLatch.countDown();
            }
        }
    }

    private static void cdebug(final String s) {
        System.out.println(s);
    }

    /**
    Wait (block) until the MBean is unregistered.
    @return true if unregistered, false if an error
     */
    public boolean waitForUnregister(final long timeoutMillis) {
        boolean unregisteredOK = false;

        try {
            // could have already been unregistered
            if (mMBeanServer.isRegistered(mObjectName)) {
                try {
                    // CAUTION: we must register first to avoid a race condition
                    JMXUtil.listenToMBeanServerDelegate(mMBeanServer, this, null, mObjectName);

                    if (mMBeanServer.isRegistered(mObjectName)) {
                        // block
                        final boolean unlatched = mLatch.await(timeoutMillis, TimeUnit.MILLISECONDS);
                        unregisteredOK = unlatched; // otherwise it timed-out
                    } else {
                        unregisteredOK = true;
                    }
                } catch (final java.lang.InterruptedException e) {
                    throw new RuntimeException(e);
                } catch (final InstanceNotFoundException e) {
                    // fine, we're expecting it to be unregistered anyway
                } finally {
                    mMBeanServer.removeNotificationListener(JMXUtil.getMBeanServerDelegateObjectName(), this);
                }
            } else {
                unregisteredOK = true;
            }
        } catch (final Exception e) {
            throw new RuntimeException(e);
        }
        return unregisteredOK;
    }
}































