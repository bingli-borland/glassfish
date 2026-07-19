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
import java.net.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class TestServlet extends HttpServlet {

    public void service(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {
        URL u = getServletContext().getResource("/abc.txt");
        if (u == null) {
            throw new ServletException("Resource not found");
        }

        BufferedReader in = null;
        try {
            in = new BufferedReader(new InputStreamReader(u.openStream()));
            if (!"Hello World".equals(in.readLine())) {
                throw new ServletException("Missing content");
            }
        } finally {
            if (in != null) {
                in.close();
            }
        }
    }
}
