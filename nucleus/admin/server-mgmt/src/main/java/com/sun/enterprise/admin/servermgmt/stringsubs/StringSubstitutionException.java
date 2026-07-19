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


package com.sun.enterprise.admin.servermgmt.stringsubs;

/**
 * Exception associated with string substitution.
 */
@SuppressWarnings("serial")
public class StringSubstitutionException extends Exception {

    /**
     * Constructs a new exception with the specified detail message and cause.
     *
     * @see Exception#Exception(String, Throwable)
     */
    public StringSubstitutionException(String msg, Throwable cause) {
        super(msg, cause);
    }

    /**
     * Constructs a new exception with the specified cause
     *
     * @see Exception#Exception(Throwable)
     */
    public StringSubstitutionException(Throwable cause) {
        super(cause);
    }

    /**
     * Constructs a new exception with the specified detail message.
     *
     * @see Exception#Exception(String)
     */
    public StringSubstitutionException(String msg) {
        super(msg);
    }
}
