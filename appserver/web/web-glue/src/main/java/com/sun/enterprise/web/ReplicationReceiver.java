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
 * ReplicationReceiver.java
 *
 * Created on January 30, 2006, 11:27 AM
 *
 */

package com.sun.enterprise.web;

import org.apache.catalina.LifecycleException;

/**
 *
 * @author Larry White
 */
public interface ReplicationReceiver { 
    
    public void init();

    public void stop() throws LifecycleException;
    
}
