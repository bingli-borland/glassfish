/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package test;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class RedirectTo extends HttpServlet {

    public void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null) {
            throw new ServletException("Missing session");
        }
        if (session.getAttribute("myname") == null) {
            throw new ServletException("Missing session attribute");
        }
    }
}
