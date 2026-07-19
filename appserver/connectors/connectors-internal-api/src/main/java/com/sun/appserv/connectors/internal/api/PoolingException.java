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


package com.sun.appserv.connectors.internal.api;

/**
 * Generic exception class to indicate exceptions pertaining to pooling infrastructure
 */
public class PoolingException extends Exception {

    public PoolingException() {
    }

    public PoolingException(String s) {
        super(s);
    }

    public PoolingException(Exception ex) {
        super(ex.getMessage(), ex);
    }

    public PoolingException(String s, Exception ex) {
        super(s, ex);
    }

}
