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


import java.io.*;
import java.util.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class EmptyStringTarget extends HttpServlet {

    public void service(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {
        if (!"/".equals(req.getPathInfo())) {
            throw new ServletException("Wrong pathInfo, expected: \"/\", " +
                "received: " + req.getPathInfo());
        }
        if (!"".equals(req.getServletPath())) {
            throw new ServletException("Wrong servletPath, expected: \"\", " +
                "received: " + req.getServletPath());
        }
        res.getWriter().println("Hello World from empty string URL pattern");
    }
}
