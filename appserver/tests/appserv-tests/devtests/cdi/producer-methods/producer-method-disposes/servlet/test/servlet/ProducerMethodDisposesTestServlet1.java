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


package test.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import test.beans.Preferred;
import test.beans.TestQualifier;
import test.beans.TestRequestScopedBean;

@WebServlet(name = "mytest1", urlPatterns = { "/myurl1" })
public class ProducerMethodDisposesTestServlet1 extends HttpServlet {

    @Inject @Preferred
    TestRequestScopedBean trs;
    
    @Inject @TestQualifier
    TestRequestScopedBean trs2;

    public void service(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        PrintWriter writer = res.getWriter();
        writer.write("Hello from Servlet 3.0.");
        System.out.println("trs: " + trs);
        String msg = "";

        if (trs == null)
            msg += "RequestScoped Bean injection into Servlet of Bean created through "
                    + "programmatic instantiation in producer method (Preferred) failed";
        if (trs2 == null)
            msg += "RequestScoped Bean injection into Servlet of Bean created through "
                    + "programmatic instantiation in producer method (TestQualifier) failed";
        
        writer.write(msg + "\n");
    }


}
