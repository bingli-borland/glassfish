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


package com.astra.enterprise.tests.embedded.cdi_basic;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * @author bhavanishankar@dev.java.net
 */
@WebServlet(name = "BasicCDITestServlet",
        urlPatterns = "/BasicCDITestServlet")
public class BasicCDITestServlet extends HttpServlet {

    @javax.inject.Inject TestBean tb;
    @javax.inject.Inject TestRequestScopedBean trsb;

    @Override
    protected void doGet(HttpServletRequest httpServletRequest,
                         HttpServletResponse httpServletResponse) throws ServletException, IOException {
        PrintWriter out = httpServletResponse.getWriter();
        out.println("Hi from BasicCDITestServlet");
	if(tb == null) {
	  out.println("TestBean not injected.");
	} else if(trsb == null) {
	  out.println("TestRequestScopeBean not injected.");
	} else {
	  out.println("TestBean injected. [" + tb + "]");
	  out.println("TestRequestScopeBean injected. [ " + trsb + "]");
	  out.println("All CDI beans have been injected.");
	}
        out.flush();
        out.close();
    }
}

