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


package com.sun.enterprise.admin.util;

import java.security.Principal;
import com.astra.enterprise.security.services.api.authorization.AuthorizationAdminConstants;

/**
 * A simple Principal that indicates that the Subject has been authenticated
 * as another server in the domain.
 * 
 * @author tjquinn
 */
public class AdminIndicatorPrincipal implements Principal {

    private final String adminIndicator;
    
    public AdminIndicatorPrincipal(final String adminIndicator) {
        this.adminIndicator = adminIndicator;
    }
    @Override
    public String getName() {
        return AuthorizationAdminConstants.SERVER;
    }
    
    public String getIndicator() {
        return adminIndicator;
    }
    
}
