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


package com.sun.enterprise.security.jmac.config;

/**
 * This is used to do HttpServlet security for app server
 */
public class HttpServletConstants {
    public static final String AUTH_TYPE = "javax.servlet.http.authType";
    public static final String WEB_BUNDLE = "WEB_BUNDLE";
    public static final String POLICY_CONTEXT = "javax.security.jacc.PolicyContext";
    public static final String IS_MANDATORY = "javax.security.auth.message.MessagePolicy.isMandatory";
    public static final String REGISTER_SESSION = "javax.servlet.http.registerSession";
    @Deprecated public static final String REGISTER_WITH_AUTHENTICATOR = "com.sun.web.RealmAdapter.register";

    private HttpServletConstants() {
    }
}
