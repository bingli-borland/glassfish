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
 * HealthChecker.java
 *
 * Created on May 9, 2004, 12:31 PM
 */

package com.sun.enterprise.web;

import org.apache.catalina.LifecycleException;

/**
 *
 * @author  lwhite
 */
public interface HealthChecker {
    
    public void start() throws LifecycleException;
    public void stop() throws LifecycleException;
}
