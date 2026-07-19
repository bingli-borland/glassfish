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

public class InvalidCommandException extends CommandException {

    /**
     * Creates new <code>InvalidCommandException</code> without detail message.
     */
    public InvalidCommandException() {
        super();
    }

    /**
     * Constructs an <code>InvalidCommandException</code> with the
     * specified detail message.
     * @param msg the detail message.
     */
    public InvalidCommandException(String cmdName) {
        super(cmdName);
    }


    /**
     * Constructs a new <code>InvalidCommandException</code> exception with the
     * specified cause.
     */
    public InvalidCommandException(Throwable cause) {
        super(cause);
    }


    /**
     * Constructs a new <code>InvalidCommandException</code> exception with the
     * specified detailed message and cause.
     */
    public InvalidCommandException(String msg, Throwable cause) {
        super(msg, cause);
    }
}
