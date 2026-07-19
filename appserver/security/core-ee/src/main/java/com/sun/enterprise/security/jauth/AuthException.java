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


package com.sun.enterprise.security.jauth;

/**
 * A generic authentication exception.
 *
 * @version %I%, %G%
 */
public class AuthException extends javax.security.auth.message.AuthException {

    private static final long serialVersionUID = -1156951780670243758L;

    /**
     * Constructs a AuthException with no detail message. A detail
     * message is a String that describes this particular exception.
     */
    public AuthException() {
	super();
    }

    /**
     * Constructs a AuthException with the specified detail message.
     * A detail message is a String that describes this particular
     * exception.
     *
     * <p>
     *
     * @param msg the detail message.
     */
    public AuthException(String msg) {
	super(msg);
    }
}

