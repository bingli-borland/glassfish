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

import javax.servlet.*;

public class MyServletContextListener
        implements ServletContextListener {

    public void contextInitialized(ServletContextEvent sce) {
        ServletContext ctx = sce.getServletContext();
        ctx.setAttribute("testname", "testvalue");

        ctx.setAttribute("servletContextInstance", ctx);

        // Make sure that this ServletContextListener is restricted, because
        // it was registered programmatically by MyServletContainerInitializer
        try {
            ctx.addServlet("abc", "def");
            throw new RuntimeException(
                "Required UnsupportedOperationException not thrown");
        } catch (UnsupportedOperationException e) {
            // Do nothing
        }
    }

    public void contextDestroyed(ServletContextEvent sce) {
        // Do nothing
    }

}
