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


package com.astra.enterprise.tests.embedded.web;

import java.io.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

//@WebServlet(urlPatterns={"/new"})
public class NewServlet extends HttpServlet {

    private String initParamValue;
    private String myParamValue;


    public NewServlet() {
        System.out.println("Servlet NewServlet initialized");
    }

    public void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        PrintWriter pw = res.getWriter();
        try {
            pw.println("Hello World!");
        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    /*public void setMyParameter(String value) {
        myParamValue = value;
    }

    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        initParamValue = config.getInitParameter("servletInitParamName");
    }

        public void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        PrintWriter pw = res.getWriter();
        try {
            pw.println("Hello World!");
        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    public void service(ServletRequest req, ServletResponse res)
            throws IOException, ServletException {
        if (!"myServletParamValue".equals(myParamValue)) {
            throw new ServletException("Wrong servlet instance");
        }

        if (!"servletInitParamValue".equals(initParamValue)) {
            throw new ServletException("Missing servlet init param");
        }

        if (!"myFilterParamValue".equals(
                req.getAttribute("myFilterParamName"))) {
            throw new ServletException("Wrong filter instance");
        }

        if (!"filterInitParamValue".equals(
                req.getAttribute("filterInitParamName"))) {
            throw new ServletException("Missing filter init param");
        }
    }*/
}
