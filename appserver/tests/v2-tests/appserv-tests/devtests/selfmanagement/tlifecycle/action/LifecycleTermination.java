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
                                                                                                                                               
public class LifecycleTermination 
    implements NotificationListener, 
    com.sun.s1peqe.selfmanagement.tlifecycle.action.LifecycleTerminationMBean {
    
    private final String JMX_LIFECYCLE_TERMINATION = "lifecycle.termination";
    public LifecycleTermination() {
    }
                                                                                                                                               
    public synchronized void handleNotification(Notification notification,
        Object handback) {
        try {
            FileWriter out = new FileWriter(new File("/space/selfmanagementResult.txt"),true);
            if(notification != null) {
                if(notification.getType().equals(JMX_LIFECYCLE_TERMINATION)) {
                    out.write("Lifecycle Termination Event - Test PASSED\n");
                }
            } else {
                out.write("Lifecycle Event - Test FAILED\n");
            }
            out.flush();
            out.close();
        } catch (Exception ex) { }
    }
}

