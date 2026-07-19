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
import java.util.concurrent.atomic.AtomicInteger;
import javax.servlet.*;
import javax.naming.*;

public class TestFilter implements Filter {

    private AtomicInteger count;

    public void init(FilterConfig filterConfig) throws ServletException {
        count = new AtomicInteger();    
    }

    public void doFilter (ServletRequest request,
                          ServletResponse response,
                          FilterChain chain)
            throws IOException, ServletException {

        count.getAndIncrement();
        request.setAttribute("filterCount", count);
        chain.doFilter(request, response);
    }

    public void destroy() {
        // do nothing
    }
}
