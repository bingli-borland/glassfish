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

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.annotation.WebInitParam;

@WebFilter(servletNames={"testServ"}, initParams={ @WebInitParam(name="mesg", value="my filter2") })
public class TestFilter2 implements Filter {
    String mesg = null;

    public void init(FilterConfig filterConfig) throws ServletException {
        System.out.println(">>> filter2.init");
        mesg = filterConfig.getInitParameter("mesg");
    }   

    public void doFilter(ServletRequest req, ServletResponse res,
            FilterChain chain) throws IOException, ServletException {

        System.out.println(">>> filter2.doFilter");
        req.setAttribute("filterMessage2", mesg);
        chain.doFilter(req, res);
    }

    public void destroy() {
        System.out.println(">>> filter2.destroy");
    }
}
