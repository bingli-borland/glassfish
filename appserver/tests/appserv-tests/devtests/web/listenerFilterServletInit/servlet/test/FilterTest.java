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

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebFilter;

@WebFilter(urlPatterns={"/test"})
public class FilterTest implements Filter {
    public FilterTest() {
        Record.addData("F");
    }

    public void init(FilterConfig filterConfig) throws ServletException {
        System.out.println("[Filter.init]");
        Record.addData("Fi");
    }
    
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain filterChain) throws IOException, ServletException {
        System.out.println("[Filter.doFilter]");
        filterChain.doFilter(request, response);
        
    }    
    
    public void destroy() {
        System.out.println("[Filter.destroy]");
    }    
}
