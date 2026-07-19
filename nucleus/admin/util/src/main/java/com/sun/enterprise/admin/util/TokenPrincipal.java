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

/**
 *
 * @author tjquinn
 */
public abstract class TokenPrincipal implements Principal {
    
    private final String name;
    private final String token;
    
    @Override
    public String getName() {
        return name;
    }
    
    public String getToken() {
        return token;
    }
    
    public TokenPrincipal(final String name, final String token) {
        this.name = name;
        this.token = token;
    }
}
