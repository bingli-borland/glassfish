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


package com.sun.appserv.server;

/**
 * Exception thrown by application server lifecycle modules and subsystems. These exceptions
 * are generally considered fatal to the operation of application server.
 */
public final class ServerLifecycleException extends Exception {

    /**
     * Construct a new LifecycleException with no other information.
     */
    public ServerLifecycleException() {
        super();
    }

    /**
     * Construct a new LifecycleException for the specified message.
     *
     * @param message Message describing this exception
     */
    public ServerLifecycleException(String message) {
        super(message);
    }

    /**
     * Construct a new LifecycleException for the specified throwable.
     *
     * @param rootCause Throwable that caused this exception
     */
    public ServerLifecycleException(Throwable rootCause) {
        super(rootCause);
    }

    /**
     * Construct a new LifecycleException for the specified message
     * and throwable.
     *
     * @param message Message describing this exception
     * @param rootCause Throwable that caused this exception
     */
    public ServerLifecycleException(String message, Throwable rootCause) {
        super(message, rootCause);
    }
}
