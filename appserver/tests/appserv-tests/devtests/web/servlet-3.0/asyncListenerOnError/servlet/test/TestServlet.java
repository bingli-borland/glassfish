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
import java.util.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class TestServlet extends HttpServlet implements AsyncListener {

    public void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        if (!req.isAsyncSupported()) {
            throw new ServletException("Async not supported when it should");
        }
 
        if (!req.getDispatcherType().equals(DispatcherType.ASYNC)) {
            // Container-initiated dispatch
            final AsyncContext ac = req.startAsync();
            ac.addListener(this);
            Timer asyncTimer = new Timer("AsyncTimer", true);
            asyncTimer.schedule(
                new TimerTask() {
                    @Override
                    public void run() {
                        ac.dispatch();
                    }
                },
                5000);
        } else {
            // Async dispatch
            throw new ServletException("Error during dispatch");
        }
    }

    public void onComplete(AsyncEvent event) throws IOException {
        // do nothing
    }

    public void onTimeout(AsyncEvent event) throws IOException {
        // do nothing
    }

    public void onError(AsyncEvent event) throws IOException {
        if (event.getThrowable() != null) {
            AsyncContext ac = event.getAsyncContext();
            ServletResponse sr = ac.getResponse();
            ((HttpServletResponse)sr).setStatus(HttpServletResponse.SC_OK);
            sr.getWriter().println("Hello world");
            ac.complete();
        }
    }

    public void onStartAsync(AsyncEvent event) throws IOException {
        // do nothing
    }
}
