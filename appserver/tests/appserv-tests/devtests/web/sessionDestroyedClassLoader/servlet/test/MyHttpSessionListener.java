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
import javax.servlet.http.HttpSessionListener;
import javax.servlet.http.HttpSessionEvent;

public class MyHttpSessionListener implements HttpSessionListener {

    static final String KEY = "successHttpSessionListener";

    /**
     * Receives notification that a session has been created.
     *
     * @param hse The HttpSessionEvent
     */
    public void sessionCreated(HttpSessionEvent hse) {
        // Do nothing
    }

    /**
     * Receives notification that a session is about to be invalidated.
     *
     * @param hse The HttpSessionEvent
     */
    public void sessionDestroyed(HttpSessionEvent hse) {


        HttpSession session = hse.getSession();
        ServletContext sc = session.getServletContext();
        try {
            System.out.println("HSL.sessionDestroyed: " + Thread.currentThread().getContextClassLoader());
            Class clazz = Thread.currentThread().getContextClassLoader().loadClass("test.MyObject");
            System.out.println("HSL.sessionDestroyed clazz: " + clazz);
            sc.setAttribute(KEY, clazz);
        } catch(Exception ex) {
            throw new RuntimeException(ex);
        }
    }

}
