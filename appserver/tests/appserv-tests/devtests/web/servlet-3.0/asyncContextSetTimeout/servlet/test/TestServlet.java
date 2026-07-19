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

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class TestServlet extends HttpServlet implements AsyncListener {

    public void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        if (!req.isAsyncSupported()) {
            throw new ServletException("Async not supported when it should");
        }

        AsyncContext ac = req.startAsync();
        ac.setTimeout(5000);
        ac.addListener(this);
    }

    public void onComplete(AsyncEvent event) throws IOException {
        // do nothing
    }

    public void onTimeout(AsyncEvent event) throws IOException {
        AsyncContext ac = event.getAsyncContext();
        ac.getResponse().getWriter().println("Hello world");
        ac.complete();
    }

    public void onError(AsyncEvent event) throws IOException {
        // do nothing
    }

    public void onStartAsync(AsyncEvent event) throws IOException {
        // do nothing
    }
}
