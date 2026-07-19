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


package com.sun.s1peqe.selfmanagement.tlifecycle.action;

import javax.management.*;
import java.io.*;
                                                                                                                                               
public class LifecycleReady implements NotificationListener, 
    com.sun.s1peqe.selfmanagement.tlifecycle.action.LifecycleReadyMBean {
    
    private final String JMX_LIFECYCLE_READY = "lifecycle.ready";
    public LifecycleReady() {
    }
                                                                                                                                              
    public synchronized void handleNotification(Notification notification,
        Object handback) {
        try {
            FileWriter out = new FileWriter(new File("/space/selfmanagementResult.txt"),true);
            if(notification != null) {
                if(notification.getType().equals(JMX_LIFECYCLE_READY)) {
                    out.write("Lifecycle Ready Event - Test PASSED\n");
                }
            } else {
                out.write("Lifecycle Ready Event - Test FAILED\n");
            }
            out.flush();
            out.close();
        } catch (Exception ex) { }
    }
}

