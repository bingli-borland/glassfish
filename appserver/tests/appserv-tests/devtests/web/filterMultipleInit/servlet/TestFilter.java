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


import java.io.IOException;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;

@WebFilter(filterName="testFilter", urlPatterns="/*")
public class TestFilter implements Filter {
    private static boolean init = false;

    public void init(FilterConfig config) throws ServletException {
        System.out.println("Calling TestFilter.init()");
        synchronized(TestFilter.class) {
            if (init) {
                throw new IllegalStateException("TestFilter already init");
            }

            init = true;
        }

        try {
            Thread.sleep(4000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void destroy() {
    }

    public void doFilter(ServletRequest req, ServletResponse res,
            FilterChain chain) throws IOException, ServletException {
    }
}
