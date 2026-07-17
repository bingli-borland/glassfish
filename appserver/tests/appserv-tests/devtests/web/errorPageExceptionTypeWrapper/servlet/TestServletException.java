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


import javax.servlet.ServletException;

public class TestServletException extends ServletException {

    public TestServletException(String message) {
        super(message);
    }

    public TestServletException(String message, Throwable rootCause) {
        super(message, rootCause);
    }

    public TestServletException(Throwable rootCause) {
        super(rootCause);
    }
}
