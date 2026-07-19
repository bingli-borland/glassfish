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


package com.sun.enterprise.security.common;

/**
 *
 * @author Kumar
 */
public interface SecurityConstants {

    //copied from appclient.security to avoid dependency
    public static final int USERNAME_PASSWORD = 1;
    public static final int CERTIFICATE = 2;
    // harry - added for LoginContextDriver access
    public static final int ALL = 3;
    
    public static final String CLIENT_JAAS_PASSWORD = "default";
    public static final String CLIENT_JAAS_CERTIFICATE = "certificate";

    
}
