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
 * represents plain text password and pre hashed(username+realmname+password) password.
 * @author K.Venuopal@sun.com
 */
public interface Password {
    public static final int PLAIN_TEXT= 0;
    public static final int HASHED = 1;
    /**
     * returns PLAIN_TEXT or HASHED.
     * @returns int
     */
    public int getType();
    /**
     * returns password.
     * @returns byte[] 
     */
    public byte[] getValue();
}
