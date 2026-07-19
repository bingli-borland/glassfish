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
import java.util.Enumeration;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebInitParam;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import test.beans.TestManagedBean;
import test.interceptors.TestAroundInvokeInterceptor;

@WebServlet(name="mytest",
        urlPatterns={"/myurl"},
        initParams={ @WebInitParam(name="n1", value="v1"), @WebInitParam(name="n2", value="v2") } )
public class TestServlet extends HttpServlet {
    @javax.inject.Inject TestManagedBean tb1;
    @javax.annotation.Resource TestManagedBean tb;

    public void service(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        PrintWriter writer = res.getWriter();
        writer.write("Hello from Servlet 3.0. ");
        String msg = "n1=" + getInitParameter("n1") +
            ", n2=" + getInitParameter("n2");

        //ManagedBean testing .. add additional messages in the "msg" string, so that the test will FAIL in the client
        msg += testManagedBean(tb, " | TestManagedBean injected via @Resource");
        msg += testManagedBean(tb1, " | TestManagedBean injected via @Inject");
        msg += testInterceptors();

        writer.write("initParams: " + msg + "\n");
    }

    private String testManagedBean(TestManagedBean tb, String info) {
        String msg = "";
        if (tb == null) msg += info + " is null!";
        if (tb != null && !tb.testPostConstructCalled()) msg += info + " postConstruct not called";
        if (tb != null && !tb.testInjection()) msg += info + "Bean Injection into ManagedBean failed";
        return msg;
    }

    private String testInterceptors(){
        System.out.println("calling foo on an @Resource injected Managed Bean");
        tb.foo();
        System.out.println("calling foo on an @Inject Managed Bean");
        tb1.foo(); //TestAroundInvokeInterceptor is not called in this case

        int count = TestAroundInvokeInterceptor.aroundInvokeCount;
        System.out.println("TestAroundInvokeInterceptor called " + count + " times");
        TestAroundInvokeInterceptor.reset();
        if (count == 1) return ""; 
            else return "Interceptor invocation count" + count + " invalid";
   }

 
}
