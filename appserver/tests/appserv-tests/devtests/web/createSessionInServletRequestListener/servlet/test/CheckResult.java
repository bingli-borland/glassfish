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

public class CheckResult extends HttpServlet {

    public void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        boolean result = false;
        PrintWriter out = res.getWriter();
        HttpSession session = req.getSession(false);
        if (session != null) {
            long currentTime = System.currentTimeMillis();
            long creationTime = session.getCreationTime();
            long lastAccessedTime = session.getLastAccessedTime();
            long maxIdleTime = (long) session.getMaxInactiveInterval() * 1000;
            System.out.println("CR --> " + currentTime + ", " + creationTime + ", " + lastAccessedTime + ", " + maxIdleTime);
            result = ((currentTime - creationTime <= 60 * 1000) &&
                    (currentTime - lastAccessedTime <= maxIdleTime));
        }
        out.println(result);
        
    }
}
