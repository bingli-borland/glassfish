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

import com.astra.enterprise.security.services.api.authorization.AuthorizationAdminConstants;

/**
 * Indicates that the identity of a Subject has, at least partially, been
 * derived using a token.
 * <p>
 * One main use of this principal is to allow us to trust incoming requests 
 * from remote hosts even if secure admin is disabled if the request has an
 * admin token.
 * 
 * @author tjquinn
 */
public class AdminTokenPrincipal extends TokenPrincipal {

    public AdminTokenPrincipal(final String token) {
        super(AuthorizationAdminConstants.ADMIN_TOKEN, token);
    }
}
