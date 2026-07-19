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
import test.beans.SecondTransactionInterceptor;
import test.beans.TestBean;
import test.beans.TestRequestScopedBean;
import test.beans.ThirdTransactionInterceptor;
import test.beans.TransactionInterceptor;

@WebServlet(name = "mytest", urlPatterns = { "/myurl" })
public class MultipleInterceptorImplementationsTestServlet extends HttpServlet {
    @Inject
    @Preferred
    TestBean tb;

    @Inject 
    TestRequestScopedBean trsb;
    public void service(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        PrintWriter writer = res.getWriter();
        writer.write("Hello from Servlet 3.0.");
        String msg = "";

        if (tb == null)
            msg += "Injection of bean (that is being intercepted) failed";

        tb.m1();
        if (!TransactionInterceptor.aroundInvokeCalled)
            msg += "Business method interceptor aroundInvoke not called";
        tb.m2();
        if (TransactionInterceptor.aroundInvokeInvocationCount != 2)
            msg += "Business method interceptor invocation on method-level "
                    + "interceptor annotation count not expected. "
                    + "expected =2, actual="
                    + TransactionInterceptor.aroundInvokeInvocationCount;
        if (!TransactionInterceptor.errorMessage.trim().equals(""))
            msg += TransactionInterceptor.errorMessage;

        
        if (!SecondTransactionInterceptor.aroundInvokeCalled)
            msg += "Business method interceptor aroundInvoke in the second " +
            		"transaction interceptor not called";
        tb.m2(); //calling m2 again
        if (SecondTransactionInterceptor.aroundInvokeInvocationCount != 3)
            msg += "Business method second interceptor invocation on method-level "
                    + "interceptor annotation count not expected. "
                    + "expected =3, actual="
                    + SecondTransactionInterceptor.aroundInvokeInvocationCount;
        
        //test ordering of interceptors in the system
        boolean expectedOrdering = 
            ((trsb.interceptorInvocationOrder.get(0).
                    equals(SecondTransactionInterceptor.class.getCanonicalName()))
                && (trsb.interceptorInvocationOrder.get(1).
                        equals(TransactionInterceptor.class.getCanonicalName())));
        if (!expectedOrdering) 
            msg += "Interceptor invocation order does not match with the expected order";
        
        //test disabling of interceptors via beans.xml 
        if (ThirdTransactionInterceptor.aroundInvokeCalled) 
            msg += "Disabled interceptor called";
        
        writer.write(msg + "\n");
    }

}
