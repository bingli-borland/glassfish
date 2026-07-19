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

public class TestServlet extends HttpServlet {
    // for testing
    static StringBuffer sb = new StringBuffer();

    public void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        if (!req.isAsyncSupported()) {
            throw new ServletException("Async not supported when it should");
        }

        if ("1".equals(req.getParameter("result"))) {
            String result = sb.toString();
            sb.delete(0, sb.length());
            res.getWriter().println(result);
            return;
        }

        AsyncContext ac = req.startAsync(req, res);
        ac.addListener(ac.createListener(test.MyAsyncListener.class));
        ac.complete();
    }
}
