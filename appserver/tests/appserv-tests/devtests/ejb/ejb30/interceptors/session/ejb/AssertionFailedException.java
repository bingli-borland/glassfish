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


package com.sun.s1asdev.ejb.ejb30.interceptors.session;

public class AssertionFailedException
    extends Exception {

    AssertionFailedException() {
        super();
    }

    AssertionFailedException(String str) {
        super(str);
    }

    AssertionFailedException(String msg, Throwable th) {
        super(msg, th);
    }
}
