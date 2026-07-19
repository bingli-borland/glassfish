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


package com.sun.enterprise.server.logging.parser;

/**
 * @author sanshriv
 *
 */
public class LogParserException extends Exception {

    /**
     * Initial SVUID
     */
    private static final long serialVersionUID = -4460439362153793202L;

    /**
     * @param message
     */
    public LogParserException(String message) {
        super(message);
    }

    /**
     * @param message
     * @param cause
     */
    public LogParserException(Throwable cause) {
        super(cause);
    }

}
