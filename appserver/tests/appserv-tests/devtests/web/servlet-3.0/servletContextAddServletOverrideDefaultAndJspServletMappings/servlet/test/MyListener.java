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
import java.util.*;
import javax.servlet.*;

public class MyListener implements ServletContextListener {

    /**
     * Receives notification that the web application initialization
     * process is starting.
     *
     * @param sce The servlet context event
     */
    public void contextInitialized(ServletContextEvent sce) {
        ServletContext sc = sce.getServletContext();
        ServletRegistration sr = sc.addServlet("NewServlet",
            "test.NewServlet");
        Set<String> conflicts = sr.addMapping("/");
        if (conflicts != null && !conflicts.isEmpty()) {
            throw new RuntimeException("Unable to add servlet mapping " +
                "for '/'");
        }
        conflicts = sr.addMapping("*.jsp", "*.jspx");
        if (conflicts != null && !conflicts.isEmpty()) {
            throw new RuntimeException("Unable to add servlet mapping " +
                "for '*.jsp' or '*.jspx'");
        }
    }

    /**
     * Receives notification that the servlet context is about to be shut down.
     *
     * @param sce The servlet context event
     */
    public void contextDestroyed(ServletContextEvent sce) {
        // Do nothing
    }

}
