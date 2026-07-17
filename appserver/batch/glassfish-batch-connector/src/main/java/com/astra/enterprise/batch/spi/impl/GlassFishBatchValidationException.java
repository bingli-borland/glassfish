/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package com.astra.enterprise.batch.spi.impl;

/**
 * @author Mahesh Kannan
 *
 */
public class GlassFishBatchValidationException
    extends RuntimeException {

    public GlassFishBatchValidationException() {
    }

    public GlassFishBatchValidationException(String message) {
        super(message);
    }

    public GlassFishBatchValidationException(String message, Throwable cause) {
        super(message, cause);
    }

    public GlassFishBatchValidationException(Throwable cause) {
        super(cause);
    }

    public GlassFishBatchValidationException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
