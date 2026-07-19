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


package com.sun.enterprise.security.auth.digest.api;

/**
 * Represents the Key(username+realmname+passwd) to be used in the Digest calculation.
 * Password is to be obtained from the store using the Key to complete the digest
 * calculation.
 *
 * @author K.Venugopal@sun.com
 */
public interface Key {

    
    public java.lang.String getRealmName();

    public java.lang.String getUsername();

}
