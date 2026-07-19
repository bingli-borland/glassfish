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
 * Authentication failed.
 *
 * <p> This exception is thrown by an AuthModule when authentication failed.
 * This exception is only thrown when the module has updated
 * the response message in the AuthParam.
 *
 * @version %I%, %G%
 */
public class FailureException extends AuthException {

    private static final long serialVersionUID = -6634814390418917726L;

    /**
     * Constructs a FailureException with no detail message. A detail
     * message is a String that describes this particular exception.
     */
    public FailureException() {
	super();
    }

    /**
     * Constructs a FailureException with the specified detail message.
     * A detail message is a String that describes this particular
     * exception.
     *
     * @param msg the detail message.
     */
    public FailureException(String msg) {
	super(msg);
    }
}

