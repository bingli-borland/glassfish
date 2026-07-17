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


package com.sun.jdo.api.persistence.enhancer.util;

/**
 * Support for signalling internal implementation errors.
 */
//@olsen: added class
public class InternalError
    extends RuntimeException {
    public InternalError() {
    }
    
    public InternalError(String message) {
        super(message);
    }
}
