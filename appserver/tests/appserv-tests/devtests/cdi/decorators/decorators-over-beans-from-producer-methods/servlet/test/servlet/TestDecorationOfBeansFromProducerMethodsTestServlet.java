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

import test.beans.ProducedAtRuntime;
import test.beans.TestBeanDecorator;
import test.beans.TestBeanInterface;

@WebServlet(name = "mytest", urlPatterns = { "/myurl" })
public class TestDecorationOfBeansFromProducerMethodsTestServlet extends HttpServlet {
    @Inject
    @ProducedAtRuntime
    TestBeanInterface tb;
    
    public void service(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        PrintWriter writer = res.getWriter();
        writer.write("Hello from Servlet 3.0.");
        String msg = "";

        if (tb == null)
            msg += "Injection of request scoped bean failed";

        tb.m1();
        if (!TestBeanDecorator.decoratorCalled)
            msg += "decorator for beans from producer methods not called";
        
        writer.write(msg + "\n");
    }

}
