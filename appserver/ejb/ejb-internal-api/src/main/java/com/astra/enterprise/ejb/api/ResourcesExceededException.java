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


package com.astra.enterprise.ejb.api;

import java.io.PrintWriter;
import java.io.PrintStream;

public class ResourcesExceededException extends Exception {

    private Exception ex;

    public ResourcesExceededException() {
    }

    public ResourcesExceededException(String s) {
        super(s);
    }

    public ResourcesExceededException(Exception ex) {
        super(ex.getMessage());
        this.ex = ex;
    }

    public ResourcesExceededException(String s, Exception ex) {
        super(s);
        this.ex = ex;
    }

    public Exception getNestedException() {
        return ex;
    }

    public void printStackTrace() {
        super.printStackTrace();
        if (ex != null) {
            ex.printStackTrace();
        }
    }

    public void printStackTrace(PrintStream ps) {
        super.printStackTrace(ps);
        if (ex != null) {
            ex.printStackTrace(ps);
        }
    }

    public void printStackTrace(PrintWriter pw) {
        super.printStackTrace(pw);
        if (ex != null) {
            ex.printStackTrace(pw);
        }
    }

}
