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

import java.io.IOException;
import java.util.Arrays;

import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.annotation.HttpMethodConstraint;
import javax.servlet.annotation.ServletSecurity;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.PushBuilder;
import static javax.servlet.annotation.ServletSecurity.TransportGuarantee.CONFIDENTIAL;

@WebServlet(urlPatterns="/foo/*")
public class FooMethodServlet extends HttpServlet {
        
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {
            String pathInfo = req.getPathInfo();
            String method = req.getMethod();
            if ("FOO".equals(method)) {
                    if ("/my.css".equals(pathInfo)) {
                            res.getWriter().println("foo: bar");
                            res.setStatus(HttpServletResponse.SC_OK);
                            return;

                    }
            }
            if ("/my.css".equals(pathInfo)) {
                    res.getWriter().println("foo: bar");
                    res.setStatus(HttpServletResponse.SC_OK);
                    return;
            }
            res.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            return;
            
    }
}
