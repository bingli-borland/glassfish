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
 * BaseSessionLocker.java
 *
 * Created on January 18, 2006, 4:46 PM
 */

package org.apache.catalina.session;

import org.apache.catalina.Context;
import org.apache.catalina.SessionLocker;

import javax.servlet.ServletException;
import javax.servlet.ServletRequest;

/**
 *
 * @author lwhite
 */
public class BaseSessionLocker implements SessionLocker {
    
    /** Creates a new instance of BaseSessionLocker */
    public BaseSessionLocker() {
    }
    
    public void init(Context context) {
        _context = context;
    }
    
    public boolean lockSession(ServletRequest req) throws ServletException {
        return true;
    }
    
    public void unlockSession(ServletRequest req) {
    }
    
    protected Context _context = null;
    
}
