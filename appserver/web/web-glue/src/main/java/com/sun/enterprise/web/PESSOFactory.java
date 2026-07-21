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
 * PESSOFactory.java
 *
 * Created on August 24, 2004, 5:11 PM
 */

package com.sun.enterprise.web;

import com.sun.enterprise.security.web.AstraSingleSignOn;

/**
 * @author lwhite
 */
public class PESSOFactory implements SSOFactory {
    
    /** Creates a new instance of PESSOFactory */
    public PESSOFactory() {
    }
    
    /**
     * Creates a SingleSignOn valve
     * @param virtualServerName
     */
    public AstraSingleSignOn createSingleSignOnValve(
            String virtualServerName) {
        return new AstraSingleSignOn();
    }
    
}
