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


package com.sun.enterprise.container.common.spi.util;

/**
 * Checked Exception from InjectionManager 
 *
 * @author Kenneth Saks
 */
public class InjectionException extends Exception {


    public InjectionException() {
        super();
    }

    public InjectionException(String s) {
        super(s);
    }

    public InjectionException(String s, Throwable t) {
        super(s, t);
    }

}
