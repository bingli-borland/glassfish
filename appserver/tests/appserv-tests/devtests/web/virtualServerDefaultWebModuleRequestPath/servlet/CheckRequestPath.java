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


import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class CheckRequestPath extends HttpServlet {

    public void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        int port = req.getLocalPort();
        String servletPath = req.getServletPath();
        String host = req.getLocalName();

        String expectedCtxtRoot = null;
        String expectedRequestURL = null;
        String expectedRequestURI = null;
        
        String run = req.getParameter("run");
        if ("first".equals(run)) {
            expectedCtxtRoot = "";
            expectedRequestURI = servletPath;
            expectedRequestURL = "http://" + host + ":" + port +
                    expectedRequestURI;
        } else if ("second".equals(run)) {
            expectedCtxtRoot =
                "/web-virtual-server-default-web-module-request-path";
            expectedRequestURI = expectedCtxtRoot + servletPath;
            expectedRequestURL = "http://" + host + ":" + port + 
                    expectedRequestURI;
        } else {
            throw new ServletException();
        }

        System.out.println("CheckRequestPath: "
            + String.format("host=%s, port=%d, expectedRequestURI=%s, expectedRequestURL=%s, expectedCtxtRoot=%s, req.getContextPath=%s, req.getRequestURL=%s, req.getRequestURI=%s",
                host, port, expectedRequestURI, expectedRequestURL, expectedCtxtRoot, req.getContextPath(), req.getRequestURL().toString(), req.getRequestURI()));

        if (!expectedCtxtRoot.equals(req.getContextPath()) ||
                !expectedRequestURL.equals(req.getRequestURL().toString()) ||
                !expectedRequestURI.equals(req.getRequestURI())) {
            throw new ServletException();
        }
    }
}



