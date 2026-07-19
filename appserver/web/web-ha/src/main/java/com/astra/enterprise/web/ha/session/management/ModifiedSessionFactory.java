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
 * FullSessionFactory.java
 *
 * Created on October 3, 2002, 3:12 PM
 */

package com.astra.enterprise.web.ha.session.management;

import org.apache.catalina.Manager;
import org.apache.catalina.Session;

/**
 *
 * @author lwhite
 */
public class ModifiedSessionFactory implements SessionFactory {
    
    /** Creates a new instance of ModifiedSessionFactory */
    public ModifiedSessionFactory() {
    }
    
    /** 
     * create a new session 
     * @param mgr
     */     
    public Session createSession(Manager mgr) {
        return new ModifiedHASession(mgr);
    }
    
}



