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
import javax.servlet.*;
import javax.servlet.http.*;

public class DispatchTo extends HttpServlet {

    public void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        String run = req.getParameter("run");
        String expectedCtxtRoot = null;
        if ("first".equals(run)) {
            expectedCtxtRoot = "";
        } else if ("second".equals(run)) {
            expectedCtxtRoot =
                "/web-virtual-server-default-web-module-request-path";
        } else {
            throw new ServletException("Unknown run number");
        }

        if (!expectedCtxtRoot.equals(req.getContextPath())) {
            throw new ServletException("Wrong context path");
        }
    }
}



