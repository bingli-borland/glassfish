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

    public void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {
        System.out.println(req.getAttribute("ATTR_1"));
        System.out.println(req.getAttribute("ATTR_2"));
        System.out.println(req.getAttribute("ATTR_3"));
/*
        if (!"VALUE_1".equals(req.getAttribute("ATTR_1")) ||
                !"VALUE_2".equals(req.getAttribute("ATTR_2")) ||
                !"VALUE_3".equals(req.getAttribute("ATTR_3"))) {
            throw new ServletException("Missing request attributes");
*/
        if (!"VALUE_1".equals(req.getAttribute("ATTR_1"))) { 
            throw new ServletException("Missing request attributes");
        } else {
            res.getWriter().print(true);
        }
    }
}

