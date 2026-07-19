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


package com.tests;

import java.io.IOException;
import java.io.PrintWriter;

import javax.annotation.Generated;
import javax.annotation.Resource;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebInitParam;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@SuppressWarnings("serial")
@WebServlet(name="mytest",
        urlPatterns={"/myurl"},
        initParams={ @WebInitParam(name="n1", value="v1"), @WebInitParam(name="n2", value="v2") } )
public class TestServlet extends HttpServlet {

    @javax.inject.Inject
    TestManagedBean testResource;

    public void service(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        PrintWriter writer = res.getWriter();
        writer.write("Hello from Servlet 3.0. ");
        String msg = "n1=" + getInitParameter("n1") +
            ", n2=" + getInitParameter("n2");

        msg += testManagedBean(testResource, " | TestManagedBean injected via @Inject");
        msg += testOverriddenMethods();

        writer.write("initParams: " + msg + "\n");
    }

    private String testOverriddenMethods() {
        return " | pc count = " + String.valueOf(testResource.getPostConstructCount());
    }

    private String testManagedBean(TestManagedBean tb, String info) {
        String msg = info;
        if (tb == null) {
            msg += " is null!";
        } else {
            if (!tb.testPostConstructCalled()) {
                msg += " postConstruct not called";
            } else {
                msg += " : " + tb.getPostConstructMessage();
            }
        }
        return msg;
    }

}
