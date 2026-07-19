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


package com.astra.enterprise.loadbalancer.admin.cli.reader.api;

/**
 * An exception that provides information on reader error.
 *
 * @author Satish Viswanatham
 * @since  JDK1.4
 */
public class LbReaderException extends Exception {

    /**
     * Constructs a reader exception with the specified message
     * and cause.
     *
     * @param   msg    the detail message for this exception
     * @param   cause  the cause of this error
     */
    public LbReaderException(String msg, Throwable cause) {
        super(msg, cause);
    }

    /**
     * Constructs a reader exception with the cause.
     *
     * @param   cause  the cause of this error
     */
    public LbReaderException(Throwable cause) {
        super(cause);
    }

    /**
     * Constructs a reader exception with the specified message.
     *
     * @param   msg    the detail message for this exception
     */
    public LbReaderException(String msg) {
        super(msg);
    }

    /**
     * Constructs a reader exception.
     */
    public LbReaderException() {
        super();
    }
}
