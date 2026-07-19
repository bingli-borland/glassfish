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


package com.astra.enterprise.weld.services;

import com.sun.enterprise.security.SecurityContext;
import java.security.Principal;
import org.jboss.weld.security.spi.SecurityServices;

public class SecurityServicesImpl implements SecurityServices {

    public Principal getPrincipal() {
        return SecurityContext.getCurrent().getCallerPrincipal();
    }

    public void cleanup() {}
}

