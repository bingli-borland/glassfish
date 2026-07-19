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


package com.astra.enterprise.tests.embedded.jsptest;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * @author bhavanishankar@java.net
 */

@WebServlet(name="JspTestServlet", urlPatterns = "/JspTestServlet")
public class JspTestServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest httpServletRequest,
                         HttpServletResponse httpServletResponse) throws ServletException, IOException {
        PrintWriter out = httpServletResponse.getWriter();

        print("\n[OUTPUT from JspTestServlet]", out);
        print("[Hi from JspTestServlet]", out);
        print("[End of OUTPUT from SecureWebAppTestServlet]", out);
        
        out.flush();
        out.close();
    }

    private void print(String msg, PrintWriter out) {
        out.println(msg);
        System.out.println(msg);
    }
}
