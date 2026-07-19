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
 * SessionFactory.java
 *
 * Created on October 3, 2002, 2:55 PM
 */

package com.astra.enterprise.web.ha.session.management;

import org.apache.catalina.Manager;
import org.apache.catalina.Session;

/**
 *
 * @author  lwhite
 */
public interface SessionFactory {
    
    public Session createSession(Manager mgr);
    
}
