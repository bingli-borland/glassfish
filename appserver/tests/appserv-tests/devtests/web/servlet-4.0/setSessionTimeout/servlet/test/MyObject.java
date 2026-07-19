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

import javax.servlet.ServletContext;
import javax.servlet.http.HttpSession;
import javax.servlet.http.HttpSessionBindingListener;
import javax.servlet.http.HttpSessionBindingEvent;

public class MyObject implements HttpSessionBindingListener {
    /*
     * Notifies the object that it is being bound to a session, and
     * identifies the session.
     *
     * @param event The event that identifies the session 
     */
    @Override
    public void valueBound(HttpSessionBindingEvent event) {
        // do nothing
    }
    
    /*
     * Notifies the object that it is being unbound from a session, and
     * identifies the session.
     *
     * @param event The event that identifies the session 
     */
    @Override
    public void valueUnbound(HttpSessionBindingEvent event) {
        HttpSession session = event.getSession();
        ServletContext sc = session.getServletContext();
        sc.setAttribute("successHttpSessionBindingListener", new Object());
    }
}
