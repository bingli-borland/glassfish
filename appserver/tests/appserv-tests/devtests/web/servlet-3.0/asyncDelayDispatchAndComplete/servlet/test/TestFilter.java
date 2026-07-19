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
import java.util.*;
import javax.servlet.*;
import javax.servlet.annotation.*;
import javax.servlet.http.*;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.annotation.WebInitParam;

@WebFilter(urlPatterns={"/*"}, asyncSupported=true)
public class TestFilter implements Filter {

    public void init(FilterConfig filterConfig) throws ServletException {
        System.out.println(">>> filter.init");
    }   

    public void doFilter(ServletRequest req, ServletResponse res,
            FilterChain chain) throws IOException, ServletException {

        boolean notResult = !"1".equals(req.getParameter("result"));
        if (notResult) {
            TestServlet2.addInfo("Fi");
        }
        chain.doFilter(req, res);
        if (notResult) {
            TestServlet2.addInfo("Fo");
        }
    }

    public void destroy() {
        System.out.println(">>> filter.destroy");
    }
}
