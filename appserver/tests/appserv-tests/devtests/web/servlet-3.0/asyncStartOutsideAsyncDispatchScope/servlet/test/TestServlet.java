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

public class TestServlet extends HttpServlet {

    public void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        if (!req.isAsyncSupported()) {
            throw new ServletException("Async not supported when it should");
        }

        if (req.getDispatcherType() == DispatcherType.REQUEST) {
            // Initial dispatch (as opposed to ASYNC dispatch)
            final AsyncContext ac = req.startAsync();
            Timer asyncTimer = new Timer("AsyncTimer", true);
            asyncTimer.schedule(
                new TimerTask() {
                    @Override
                    public void run() {
                        // Need to getResponse before calling dispatch
                        PrintWriter writer = null;
                        try {
                            writer = ac.getResponse().getWriter();
                        } catch(IOException ioe) {
                            throw new RuntimeException(ioe);
                        }
                        ac.dispatch();
                        // Make sure IllegalStateException is thrown, since
                        // ServletRequest#startAsync is called outside the
                        // scope of the ASYNC dispatch
                        try {
                            ac.getRequest().startAsync();
                        } catch (IllegalStateException e) {
                            writer.println("Hello world");
                        }
                    }
                },
	        5000);
        } else if (req.getDispatcherType() == DispatcherType.ASYNC) {
            /*
             * Sleep during the ASYNC dispatch, which is executed on a
             * separate thread, in order to delay the closing of the
             * response, so that the thread that called AsyncContext#dispatch
             * has a chance to write "Hello world" to the response
             */
            try {
                Thread.currentThread().sleep(5000);
            } catch (Exception e) {
                // Ignore
            }
        }
    }
}
