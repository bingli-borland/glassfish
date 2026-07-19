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


package com.astra.enterprise.admin.rest.readers;

/**
 * The InputException is thrown on errors in input parsing code.
 *
 * @author Rajeshwar Patil
 */
public class InputException extends Exception {

    public InputException(String message) {
        super(message);
    }


    public InputException(Throwable t) {
        super(t.getMessage());
        this.cause = t;
    }


    @Override
    public Throwable getCause() {
        return this.cause;
    }


    private Throwable cause;
}
