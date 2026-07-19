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
import test.beans.SecureInterceptor;
import test.beans.TestBean;
import test.beans.TransactionInterceptor;

@WebServlet(name = "mytest", urlPatterns = { "/myurl" })
public class InterceptorsTestServlet extends HttpServlet {
    @Inject
    @Preferred
    TestBean tb;
    
    public void service(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        PrintWriter writer = res.getWriter();
        writer.write("Hello from Servlet 3.0.");
        String msg = "";
        
        tb.m1();
        if (!TransactionInterceptor.aroundInvokeCalled)
            msg +="TransactionInterceptor aroundInvoke method not called";
        if (!SecureInterceptor.aroundInvokeCalled)
            msg +="SecureInterceptor aroundInvoke method not called";
        if ((TransactionInterceptor.aroundInvokeInvocationCount != 1))
            msg +="TransactionInterceptor aroundInvoke invocation count is " +
                    "not expected 1 but" + 
                    TransactionInterceptor.aroundInvokeInvocationCount;
        tb.m2();
        if ((SecureInterceptor.aroundInvokeInvocationCount != 2))
            msg +="SecureInterceptor aroundInvoke invocation count is " +
                    "not expected 2 but" + 
                    SecureInterceptor.aroundInvokeInvocationCount;

        writer.write(msg + "\n");
    }

}
