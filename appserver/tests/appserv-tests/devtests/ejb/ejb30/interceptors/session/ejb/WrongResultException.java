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

public class WrongResultException
    extends Exception {

    WrongResultException() {
        super();
    }

    WrongResultException(String str) {
        super(str);
    }

    WrongResultException(String msg, Throwable th) {
        super(msg, th);
    }
}
