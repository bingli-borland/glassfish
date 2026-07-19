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
import java.util.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

public class MyServlet extends HttpServlet {

    public MyServlet() {
        System.out.println("Servlet MyServlet initialized");
    }

    public void service(ServletRequest req, ServletResponse res)
            throws IOException, ServletException {
        if (!"def".equals(req.getAttribute("abc"))) {
            throw new ServletException("Missing ServletRequest parameter");
        } else {
            PrintWriter pw = res.getWriter();
            try {
                pw.println("Hello World!");
            } catch(Exception e) {
                e.printStackTrace();
            }
        }
    }
}
