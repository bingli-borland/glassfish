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

public class CheckSession extends HttpServlet {

    public void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null) {
            throw new ServletException("Missing session");
        }
        if (!"MYVALUE".equals(session.getAttribute("MYNAME"))) {
            throw new ServletException("Missing session attribute MYNAME");
        }
        if (session.getId() == null ||
                !session.getId().equals(session.getAttribute("ID"))) {
            throw new ServletException("Missing session attribute ID");
        }
    }
}
