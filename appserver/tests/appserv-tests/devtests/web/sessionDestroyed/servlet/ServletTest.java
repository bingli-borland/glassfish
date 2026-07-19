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
import java.net.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class ServletTest extends HttpServlet implements HttpSessionListener {
    
    public void doGet(HttpServletRequest request,
                      HttpServletResponse response)
            throws ServletException, IOException {        
        request.getSession().setAttribute("response", response);
        request.getSession().invalidate();
    }

    public void sessionCreated(HttpSessionEvent httpSessionEvent) {
        // Do nothing
    }
    
    public void sessionDestroyed(HttpSessionEvent httpSessionEvent) {
        // Make sure IllegalStateException is not thrown
        try {
            HttpServletResponse response = (HttpServletResponse)
                httpSessionEvent.getSession().getAttribute("response");
            response.getWriter().println("SUCCESS");
        } catch (IOException ioe) {
            throw new RuntimeException(ioe);
        }
    }
}



