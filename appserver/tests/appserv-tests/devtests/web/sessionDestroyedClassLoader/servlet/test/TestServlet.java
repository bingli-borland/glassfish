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

    ServletContext sc;

    public void init(ServletConfig config) throws ServletException {
        sc = config.getServletContext();
    }

    public void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        PrintWriter writer = res.getWriter();
        String result = null;
        String timeout = req.getParameter("timeout");
        if (timeout != null) {
            req.getSession(true).setMaxInactiveInterval(Integer.parseInt(timeout));
        } else {
            Class clazz = (Class)sc.getAttribute(MyHttpSessionListener.KEY);
System.out.println("XXX KEY = " + clazz);
            if (clazz != null) {
                sc.setAttribute(MyHttpSessionListener.KEY, null);
                result = clazz.getName();
            }
        }

        writer.println(result);
    }
}
