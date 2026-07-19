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


package com.sun.s1asdev.ejb.ejb30.interceptors.session;

public class MyBadException
    extends Exception {

    MyBadException() {
        super();
    }

    MyBadException(String str) {
        super(str);
    }

    MyBadException(String msg, Throwable th) {
        super(msg, th);
    }
}
