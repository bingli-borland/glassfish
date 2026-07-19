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
import javax.servlet.annotation.WebListener;

@WebListener
public class ListenerTest implements ServletContextListener {
    public ListenerTest() {
        Record.addData("L");
    }

    public void contextInitialized(ServletContextEvent sce) {
        System.out.println("[Listener.contextInitialized]");        
        Record.addData("Li");
    }

    public void contextDestroyed(ServletContextEvent sce) {
        System.out.println("[Listener.contextDestroyed]");
    }
}
