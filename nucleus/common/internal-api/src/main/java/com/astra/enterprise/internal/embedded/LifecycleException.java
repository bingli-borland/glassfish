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


package com.astra.enterprise.internal.embedded;

/**
 * Exception thrown when a web container component fails to start or
 * stop.
 */
public class LifecycleException extends Exception {

    /**
     * Constructs a <tt>LifecycleException</tt> with no detail message.
     * The cause is not initialized, and may subsequently be
     * initialized by a call to {@link #initCause(Throwable) initCause}.
     */
    protected LifecycleException() { }

    /**
     * Constructs a <tt>LifecycleException</tt> with the specified detail
     * message. The cause is not initialized, and may subsequently be
     * initialized by a call to {@link #initCause(Throwable) initCause}.
     *
     * @param message the detail message
     */
    protected LifecycleException(String message) {
        super(message);
    }

    /**
     * Constructs a <tt>LifecycleException</tt> with the specified detail
     * message and cause.
     *
     * @param  message the detail message
     * @param  cause the cause (which is saved for later retrieval by the
     *         {@link #getCause()} method)
     */
    public LifecycleException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Constructs a <tt>LifecycleException</tt> with the specified cause.
     * The detail message is set to:
     * <pre>
     *  (cause == null ? null : cause.toString())</pre>
     * (which typically contains the class and detail message of
     * <tt>cause</tt>).
     *
     * @param  cause the cause (which is saved for later retrieval by the
     *         {@link #getCause()} method)
     */
    public LifecycleException(Throwable cause) {
        super(cause);
    }

}
