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

import javax.inject.Inject;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;

@javax.servlet.annotation.WebListener
public class TestHttpSessionListener implements HttpSessionListener {
    @Inject  MyBean myBean;

    public void sessionCreated(HttpSessionEvent se) {
        String value = myBean.getText();
        if (!"CDI_VALUE".equals(value)) {
            throw new RuntimeException();
        }   
        se.getSession().setAttribute("myAttr", value);
        System.out.println(">>> sessionCreated: " + value);
    }   

    public void sessionDestroyed(HttpSessionEvent se) {
        System.out.println(">>> sessionDestroyed");
    }
}
