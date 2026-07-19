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
 * ShutdownCleanupCapable.java
 *
 * Created on February 28, 2003, 9:24 AM
 */

package com.sun.enterprise.web;

import java.sql.Connection;

/**
 *
 * @author  lwhite
 */
public interface ShutdownCleanupCapable {
    
    public int doShutdownCleanup();
    
    public void doCloseCachedConnection();
    
    public void putConnection(Connection conn);    
    
}
