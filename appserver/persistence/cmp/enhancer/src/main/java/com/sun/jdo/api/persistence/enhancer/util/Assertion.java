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


package com.sun.jdo.api.persistence.enhancer.util;

/**
 * Support for signalling internal implementation errors.
 */
//@olsen: added class
public class Assertion {
    static protected final void affirm(boolean condition) {
        if (!condition)
            throw new InternalError("assertion failed.");//NOI18N
    }

    static protected final void affirm(boolean condition, String msg) {
        if (!condition)
            throw new InternalError("assertion failed: " + msg);//NOI18N
    }

    static protected final void affirm(Object object) {
        if (object == null)
            throw new InternalError("assertion failed.");//NOI18N
    }

    static protected final void affirm(Object object, String msg) {
        if (object == null)
            throw new InternalError("assertion failed: " + msg);//NOI18N
    }
}
