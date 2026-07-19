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


package myfilter;

import javax.servlet.*;
import javax.servlet.http.*;

public class MyServletResponseWrapper extends HttpServletResponseWrapper {

    public MyServletResponseWrapper(HttpServletResponse response) {
        super(response);
    }

    // Leverage all superclass methods
}
