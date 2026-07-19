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


package com.astra.enterprise.api.invocation;

import org.jvnet.hk2.annotations.Contract;
import org.jvnet.hk2.annotations.Service;

@Service
@Contract
public class InvocationException extends RuntimeException {

    private Exception ex;

    public InvocationException() {
        super();
    }

    public InvocationException(String s) {
        super(s);
    }

    public InvocationException(Exception ex) {
        this.ex = ex;
    }

    public Exception getNestedException() {
        return ex;
    }

}
