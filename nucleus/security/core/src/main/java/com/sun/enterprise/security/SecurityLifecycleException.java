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


package com.sun.enterprise.security;

/**
 *
 * 
 */
class SecurityLifecycleException extends RuntimeException {

    public SecurityLifecycleException(Exception ex) {
        this.initCause(ex);
    }
}
