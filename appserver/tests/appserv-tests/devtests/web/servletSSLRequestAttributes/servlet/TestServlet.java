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

public class TestServlet extends HttpServlet {

    public void service(ServletRequest req, ServletResponse res)
            throws IOException, ServletException {

        StringBuffer attrs = new StringBuffer("");
        Enumeration<String> e = req.getAttributeNames();
        while (e.hasMoreElements()) {
           attrs.append(e.nextElement() + ";");
        }        

        res.getWriter().print(attrs);
    }
}
