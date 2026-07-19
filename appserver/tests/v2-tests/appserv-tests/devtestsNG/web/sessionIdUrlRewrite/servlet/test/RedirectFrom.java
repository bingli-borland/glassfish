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

public class RedirectFrom extends HttpServlet {

    public void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(true);
        session.setAttribute("myname", new String("MY_SESSION_ATTRIBUTE"));
        res.sendRedirect(res.encodeRedirectURL("redirectTo"));
    }
}



