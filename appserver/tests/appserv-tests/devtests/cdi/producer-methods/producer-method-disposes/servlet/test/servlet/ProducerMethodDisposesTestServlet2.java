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

import test.beans.BeanSetup;
import test.beans.TestRequestScopedBean;

@WebServlet(name = "mytest2", urlPatterns = { "/myurl2" })
public class ProducerMethodDisposesTestServlet2 extends HttpServlet {

    public void service(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        PrintWriter writer = res.getWriter();
        writer.write("Hello from Servlet 3.0.");
        String msg = "";

        if (!BeanSetup.disposeCalledForPreferred)
            msg += "Disposer method for preferred not called";
        if (!(BeanSetup.disposeCalledForTestQualifierError.trim().length() == 0))
            msg += BeanSetup.disposeCalledForTestQualifierError;
        
        writer.write(msg + "\n");
    }


}
