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
import java.util.logging.Logger;

import javax.enterprise.inject.Instance;
import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import test.artifacts.HttpParam;
import test.artifacts.HttpParams;

@WebServlet(name = "mytest", urlPatterns = { "/myurl" })
public class InjectionPointServlet extends HttpServlet {

    @Inject
    Logger log;

    // Another workaround. The servletrequest is not available in HttpParams
    // unless the request comes in and so we use programmatic lookup of the
    // http parameters
    @Inject
    @HttpParam()
    Instance<String> username;
    @Inject
    @HttpParam()
    Instance<String> password;

    public void service(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {
        PrintWriter writer = res.getWriter();
        writer.write("Hello from Servlet 3.0.");
        String msg = "";

        System.out.println("Injected logger into servlet:" + log);
        boolean loggerAvailable = (log != null);
        if (!loggerAvailable)
            msg += " Logger unavailable:" + "injection into Servlet Failed ";

        System.out.println("Injected username:" + username.get()
                + " password:" + password.get());
        boolean httpParamInjectionSuccess = username.get().equals("scott")
                && password.get().equals("tiger");
        if (!httpParamInjectionSuccess)
            msg += " HTTP Parameter injection through InjectionPoint capabilities failed ";

        writer.write(msg + "\n");
    }

}
