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

import javax.ejb.EJB;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.astra.enterprise.cditest.security.interceptor.SecurityInterceptor;
import com.astra.enterprise.cditest.user.api.UserService;

@WebServlet(name = "mytest", urlPatterns = { "/myurl" })
public class InterceptorsTestServlet extends HttpServlet {
    @EJB UserService svc;

    public void service(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        PrintWriter writer = res.getWriter();
        writer.write("Hello from Servlet 3.0.");
        String msg = "";

        svc.findById(0);
        if (!SecurityInterceptor.aroundInvokeCalled)
            msg += "SecurityInterceptor aroundInvoke method not called when using"
                    + "@Interceptors to specify CDI interceptors";

        SecurityInterceptor.reset();

        writer.write(msg + "\n");
    }

}
