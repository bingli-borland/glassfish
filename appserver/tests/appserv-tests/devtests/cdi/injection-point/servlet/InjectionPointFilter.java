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

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;

import test.artifacts.HttpParams;


//A web filter to set ServletRequest in the thread local context.
@WebFilter(urlPatterns="/*")
public class InjectionPointFilter implements Filter{
    
    @Override
    public void destroy() {
        System.out.println("InjectionPointFilter::destroy");
        
    }

    public void doFilter(ServletRequest req, ServletResponse res,
            FilterChain arg2) throws IOException, ServletException {
        System.out.println("InjectionPointFilter::doFilter");
        //setting the ServletRequest in the thread-local 
        //variable so that it could be used in HttpParams
        HttpParams.sr.set(req); 
        arg2.doFilter(req, res);
    }

    @Override
    public void init(FilterConfig arg0) throws ServletException {
        System.out.println("InjectionPointFilter::init");
    }

}
