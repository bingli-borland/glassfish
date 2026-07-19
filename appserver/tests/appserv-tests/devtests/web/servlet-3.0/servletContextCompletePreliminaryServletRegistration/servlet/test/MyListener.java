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

        // Complete preliminary servlet registration
        ServletContext sc = sce.getServletContext();
        ServletRegistration srPrelim = sc.getServletRegistration("MyServlet");
        if (srPrelim == null) {
            throw new RuntimeException("Missing ServletRegistration for " + 
                "MyServlet");
        }

        ServletRegistration srComplete = sc.addServlet(
            "MyServlet", "test.MyServlet");
        if (srPrelim != srComplete) {
            throw new RuntimeException("Preliminary and complete " +
                "ServletRegistrations for MyServlet are different: " +
                "Preliminary=" + srPrelim + ", Complete=" + srComplete);
        }

        srComplete.setInitParameter("servletInitName", "servletInitValue");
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
