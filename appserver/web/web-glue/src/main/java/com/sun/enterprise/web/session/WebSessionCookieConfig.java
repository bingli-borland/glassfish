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


package com.sun.enterprise.web.session;

import org.apache.catalina.core.SessionCookieConfigImpl;
import org.apache.catalina.core.StandardContext;

/**
 * This class extends SessionCookieConfigImpl to handle additional
 * secure cookie functionality from glassfish-web.xml
 *
 * @author  Shing Wai Chan
 */
public final class WebSessionCookieConfig extends SessionCookieConfigImpl {

    // the following enum match cookieSecure property value in glassfish-web.xml
    public enum CookieSecureType {
        TRUE, FALSE, DYNAMIC
    };

    // default web.xml(secure=false) = glassfish-web.xml(cookieSecure=dynamic)
    private CookieSecureType secureCookieType = CookieSecureType.DYNAMIC;

    public WebSessionCookieConfig(StandardContext context) {
        super(context);
    }

    @Override
    public void setSecure(boolean secure) {
        super.setSecure(secure);

        secureCookieType = ((secure)? CookieSecureType.TRUE : CookieSecureType.DYNAMIC);
    }

    public void setSecure(String secure) {
        boolean isTrue = Boolean.parseBoolean(secure);

        super.setSecure(isTrue);

        if (isTrue) {
            secureCookieType = CookieSecureType.TRUE;
        } else if ("false".equalsIgnoreCase(secure)) {
            secureCookieType = CookieSecureType.FALSE;
        } else {
            secureCookieType = CookieSecureType.DYNAMIC;
        }
    }

    public CookieSecureType getSecure() {
        return secureCookieType;
    }
}
