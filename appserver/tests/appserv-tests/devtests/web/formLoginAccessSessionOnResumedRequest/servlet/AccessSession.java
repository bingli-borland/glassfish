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

public class AccessSession extends HttpServlet {

    public void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        Cookie[] cookies = req.getCookies();
        if (cookies != null) {
            for (int i=0; i<cookies.length; i++) {
                System.out.println("COOKIE=" + cookies[i].getValue());
            }
        }

        HttpSession session = req.getSession(false);
	if (session == null) {
            throw new ServletException("Unable to access login session");
        }

        res.getWriter().println("JSESSIONID=" + session.getId());
    }
}
