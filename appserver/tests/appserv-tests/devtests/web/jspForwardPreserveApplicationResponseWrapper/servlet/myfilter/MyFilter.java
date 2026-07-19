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


package myfilter;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;

public class MyFilter implements Filter {

    public void doFilter (ServletRequest request,
                          ServletResponse response,
                          FilterChain chain)
            throws IOException, ServletException {

        chain.doFilter(request,
                       new MyServletResponseWrapper((HttpServletResponse)response));
    }

    public void init(FilterConfig filterConfig) throws ServletException {
        // do nothing
    }

    public void destroy() {
        // do nothing
    }
}
