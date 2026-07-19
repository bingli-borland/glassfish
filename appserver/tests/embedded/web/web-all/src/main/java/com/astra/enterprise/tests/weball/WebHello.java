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


package com.astra.enterprise.tests.weball;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.annotation.WebServlet;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.annotation.Resource;

/**
 * @author Vivek Pandey
 */
@WebServlet(urlPatterns={"/hello"})
public class WebHello extends HttpServlet {

    public WebHello() {
        System.out.println("Servlet WEB-HELLO initialized");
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
}
