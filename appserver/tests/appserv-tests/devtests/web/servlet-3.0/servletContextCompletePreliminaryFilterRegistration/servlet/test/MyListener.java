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
        FilterRegistration frPrelim = sc.getFilterRegistration("MyFilter");
        if (frPrelim == null) {
            throw new RuntimeException("Missing FilterRegistration for " + 
                "MyFilter");
        }

        FilterRegistration frComplete = sc.addFilter(
            "MyFilter", "test.MyFilter");
        if (frPrelim != frComplete) {
            throw new RuntimeException("Preliminary and complete " +
                "FilterRegistrations for MyFilter are different: " +
                "Preliminary=" + frPrelim + ", Complete=" + frComplete);
        }

        frComplete.setInitParameter("filterInitName", "filterInitValue");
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
