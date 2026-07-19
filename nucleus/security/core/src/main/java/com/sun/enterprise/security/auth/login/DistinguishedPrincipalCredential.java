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


package com.sun.enterprise.security.auth.login;

import java.security.Principal;

public class DistinguishedPrincipalCredential {
    private Principal prin = null;

    public DistinguishedPrincipalCredential(Principal prin) {
        this.prin = prin;
    }

    public Principal getPrincipal() {
        return prin;
    }

    public String toString() {
        return "DistingushedPrincipal: " + prin;
    }
}
