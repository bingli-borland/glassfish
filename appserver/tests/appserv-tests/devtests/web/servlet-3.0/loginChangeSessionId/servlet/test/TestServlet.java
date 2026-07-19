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

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpSession;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/test")
public class TestServlet extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        String attrName = "A";
        Object param = req.getParameter("run");
        if ("first".equals(param)) {
            req.getSession(true).setAttribute(attrName, "one");
        } else {
            req.login("javaee", "javaee");
        }
        Object a = req.getSession(false).getAttribute(attrName);
        res.getWriter().println("A=" + a);
        System.out.println("A=" + a);
    }
}
