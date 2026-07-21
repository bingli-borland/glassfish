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


package com.astra.enterprise.batch.spi.impl;

/**
 * @author Mahesh Kannan
 *
 */
public class AstraBatchValidationException
    extends RuntimeException {

    public AstraBatchValidationException() {
    }

    public AstraBatchValidationException(String message) {
        super(message);
    }

    public AstraBatchValidationException(String message, Throwable cause) {
        super(message, cause);
    }

    public AstraBatchValidationException(Throwable cause) {
        super(cause);
    }

    public AstraBatchValidationException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
