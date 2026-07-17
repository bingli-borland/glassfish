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


package com.astra.enterprise.admin.rest.utils;

/**
 * @author tmoreau
 */
public class PropertyException extends Exception {

    private String field = null;

    public PropertyException(String field, Throwable cause) {
        super(cause);
        this.field = field;
    }

    public PropertyException(String field, String message) {
        super(message);
        this.field = field;
    }

    public PropertyException(String field, String message, Throwable cause) {
        super(message, cause);
        this.field = field;
    }

    public String getField() { return this.field; }
}

