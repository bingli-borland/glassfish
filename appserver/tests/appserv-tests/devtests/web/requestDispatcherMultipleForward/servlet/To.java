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

public class To extends HttpServlet {

    public void service(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {
        if (req.getAttribute("javax.servlet.forward.request_uri") == null) {
            throw new ServletException("Missing request attribute in " +
                                       "first forward target");
        }
        getServletContext().getRequestDispatcher("/ToTo").forward(req, res);
    }
}
