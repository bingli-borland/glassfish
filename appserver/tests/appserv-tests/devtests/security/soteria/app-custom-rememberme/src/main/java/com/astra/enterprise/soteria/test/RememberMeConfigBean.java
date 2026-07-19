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


package org.glassfish.soteria.test;


import javax.enterprise.context.RequestScoped;
import javax.inject.Named;

@RequestScoped
@Named
public class RememberMeConfigBean {

    private int maxAgeSeconds = 500;
    private String cookieName = "GLASSFISHCOOKIE";
    private boolean secureOnly = false;
    private boolean httpOnly = true;

    public int getMaxAgeSeconds() {
        return maxAgeSeconds;
    }

    public String getCookieName() {
        return cookieName;
    }

    public boolean isSecureOnly() {
        return secureOnly;
    }

    public boolean isHttpOnly() {
        return httpOnly;
    }
}

