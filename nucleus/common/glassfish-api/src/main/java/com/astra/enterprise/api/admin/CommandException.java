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

public class CommandException extends Exception {

    /**
     * Creates new <code>CommandException</code> without detail message.
     */
    public CommandException() {
    }


    /**
     * Constructs a <code>CommandException</code> with the specified
     * detail message.
     * @param msg the detail message.
     */
    public CommandException(String msg) {
        super(msg);
    }


    /**
     * Constructs a new <code>CommandException</code> exception with the
     * specified cause.
     */
    public CommandException(Throwable cause) {
	super(cause);
    }


    /**
     * Constructs a new <code>CommandException</code> exception with the
     * specified detailed message and cause.
     */
    public CommandException(String msg, Throwable cause) {
	super(msg, cause);
    }
}
