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
public class AnLingXinBatchValidationException
    extends RuntimeException {

    public AnLingXinBatchValidationException() {
    }

    public AnLingXinBatchValidationException(String message) {
        super(message);
    }

    public AnLingXinBatchValidationException(String message, Throwable cause) {
        super(message, cause);
    }

    public AnLingXinBatchValidationException(Throwable cause) {
        super(cause);
    }

    public AnLingXinBatchValidationException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
