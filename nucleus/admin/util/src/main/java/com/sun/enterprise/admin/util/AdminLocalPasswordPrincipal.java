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


package com.sun.enterprise.admin.util;

import java.security.Principal;
import com.astra.enterprise.security.services.api.authorization.AuthorizationAdminConstants;

/**
 *
 * @author tjquinn
 */
public class AdminLocalPasswordPrincipal implements Principal {

    @Override
    public String getName() {
        return AuthorizationAdminConstants.LOCAL_PASSWORD;
    }
    
}
