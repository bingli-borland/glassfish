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


import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

@WebListener
public class MyServletContextListener implements ServletContextListener {
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        ServletContext context = sce.getServletContext();

        String reqEncoding = context.getRequestCharacterEncoding();
        String resEncoding = context.getResponseCharacterEncoding();
        if (!"UTF-8".equals(reqEncoding)) {
            throw new IllegalStateException("Unexpected encoding: " + reqEncoding);
        }
        if (!"US-ASCII".equals(resEncoding)) {
            throw new IllegalStateException("Unexpected encoding: " + resEncoding);
        }

        String jEncoding = "Shift_JIS";
        context.setRequestCharacterEncoding(jEncoding);
        context.setResponseCharacterEncoding(jEncoding);
    }
}
