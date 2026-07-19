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


package com.astra.enterprise.api.admin;

public class CommandValidationException extends CommandException {

    /**
     * Creates a new <code>CommandValidationException</code> without
     * detail message.
     */
    public CommandValidationException() {
        super();
    }


    /**
     * Constructs a <code>CommandValidationException</code> with the specified
     * detail message.
     * @param msg the detail message.
     */
    public CommandValidationException(String msg) {
        super(msg);
    }


    /**
     * Constructs a new <code>CommandValidationException</code> exception with
     * the specified cause.
     */
    public CommandValidationException(Throwable cause) {
	super(cause);
    }


    /**
     * Constructs a new <code>CommandValidationException</code> exception with
     * the specified detailed message and cause.
     */
    public CommandValidationException(String msg, Throwable cause) {
	super(msg, cause);
    }
}
