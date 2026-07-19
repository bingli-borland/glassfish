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


package com.sun.enterprise.deployment.web;

/**
    * @author Danny Coward
     */

public interface LoginConfiguration {
    public static String BASIC_AUTHENTICATION = "BASIC";
    public static String FORM_AUTHENTICATION = "FORM";
    public static String DIGEST_AUTHENTICATION = "DIGEST";
    public static String CLIENT_CERTIFICATION_AUTHENTICATION = "CLIENT-CERT";


    public String getAuthenticationMethod();
    public void setAuthenticationMethod(String authorizationMethod);
    public String getRealmName();
    public void setRealmName(String relamName);
    public String getFormLoginPage();
    public void setFormLoginPage(String formLoginPage);
    public String getFormErrorPage();
    public void setFormErrorPage(String formErrorPage);

}


