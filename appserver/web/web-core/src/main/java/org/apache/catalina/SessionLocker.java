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
 * SessionLocker.java
 *
 * Created on January 18, 2006, 4:39 PM
 */

package org.apache.catalina;

import javax.servlet.ServletException;
import javax.servlet.ServletRequest;

/**
 *
 * @author  Administrator
 */
public interface SessionLocker {
    
    public void init(Context context);
    
    public boolean lockSession(ServletRequest req) throws ServletException;
    
    public void unlockSession(ServletRequest req);
    
}
