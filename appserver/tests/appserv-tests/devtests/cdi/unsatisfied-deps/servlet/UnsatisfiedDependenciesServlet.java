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


import java.io.IOException;
import java.io.PrintWriter;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebInitParam;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import test.artifacts.MockPaymentProcessor;
import test.artifacts.PaymentProcessor;
import test.beans.BeanToTestUnsatisfiedDependencies;

@WebServlet(name = "mytest", urlPatterns = { "/myurl" }, initParams = {
        @WebInitParam(name = "n1", value = "v1"),
        @WebInitParam(name = "n2", value = "v2") })
public class UnsatisfiedDependenciesServlet extends HttpServlet {

    @Inject
    BeanToTestUnsatisfiedDependencies tb;

    @Inject
    PaymentProcessor paymentProcessor;

    public void service(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {
        PrintWriter writer = res.getWriter();
        writer.write("Hello from Servlet 3.0. ");
        String msg = "n1=" + getInitParameter("n1") + ", n2="
                + getInitParameter("n2");

        if (!tb.testInjection())
            msg += "Injection of Mock dependency Failed";

        //In the case of ambiguous dependencies such as synchronous and asynchronous payment processors
        //the enabled alternative wins
        boolean qualifierTestSuccess = paymentProcessor instanceof MockPaymentProcessor;
        if (!qualifierTestSuccess)
            msg += "Mock dependency injection into Servlet Failed";

        writer.write("initParams: " + msg + "\n");
    }
}
