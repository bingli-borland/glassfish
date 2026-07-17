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


package com.astra.enterprise.soteria.test;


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

