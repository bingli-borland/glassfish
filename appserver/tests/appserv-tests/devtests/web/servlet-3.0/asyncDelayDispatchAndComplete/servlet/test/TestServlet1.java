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

@WebServlet(urlPatterns={"/test"}, asyncSupported=true)
public class TestServlet1 extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        if ("1".equals(req.getParameter("result"))) {
            String info = TestServlet2.getInfo();
            TestServlet2.clearInfo();
            System.out.println(info);
            res.getWriter().println(info);
            return;
        }
        TestServlet2.addInfo("S1i");
        final AsyncContext asyncContext = req.startAsync();
        asyncContext.dispatch("/test2");

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            //
        }
        TestServlet2.addInfo("S1o");
    }
}
