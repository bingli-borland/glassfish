/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


/*
 * SSOFactory.java
 *
 * Created on August 25, 2004, 10:13 AM
 */

package com.sun.enterprise.web;

import com.sun.enterprise.security.web.GlassFishSingleSignOn;

/**
 * @author lwhite
 */
public interface SSOFactory {
    
    /**
     * Creates a SingleSignOn valve
     * @param virtualServerName name of virtual server
     */
    public GlassFishSingleSignOn createSingleSignOnValve(
        String virtualServerName);
}
