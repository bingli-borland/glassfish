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


package test;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class MyServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {
        ServletContext ctx = getServletContext();
        Object attrValue = ctx.getAttribute("testname");
        if (attrValue == null || !"testvalue".equals(attrValue)) {
            throw new ServletException("Missing ServletContext attribute");
        }

        // Check for ServletContext instance equality (see IT 10736)
        if (ctx != ctx.getAttribute("servletContextInstance")) {
            throw new ServletException("Different ServletContext instances");
        }
    }
}
