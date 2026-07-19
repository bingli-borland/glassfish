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
    private static StringBuffer sb = new StringBuffer();

    public void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        if ("1".equals(req.getParameter("result"))) {
            res.getWriter().println(sb.toString());
            sb.delete(0, sb.length());
            return;
        }

        if (!req.isAsyncSupported()) {
            throw new ServletException("Async not supported when it should");
        }
   
        if (req.getDispatcherType() == DispatcherType.REQUEST) {
            // Container-initiated dispatch
            req.setAttribute("ABC", "DEF");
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
        } else if (req.getDispatcherType() == DispatcherType.ASYNC) {
            if ("DEF".equals(req.getAttribute("ABC"))) {
                // First async dispatch
                req.removeAttribute("ABC");
                req.startAsync().dispatch();
            } else {
                // Second async dispatch
                req.startAsync().complete();
            }
        }
    }

    public void onComplete(AsyncEvent event) throws IOException {
        sb.append("onComplete");
    }

    public void onTimeout(AsyncEvent event) throws IOException {
        // do nothing
    }

    public void onError(AsyncEvent event) throws IOException {
        // do nothing
    }

    public void onStartAsync(AsyncEvent event) throws IOException {
        sb.append("onStartAsync,");
        /*
         * ServletRequest#startAsync clears the list of AsyncListener
         * instances registered with the AsyncContext - after calling
         * each AsyncListener at its onStartAsync method, which is the 
         * method we're in.
         * Register ourselves again, so we continue to get notified
         */
        event.getAsyncContext().addListener(this);
    }

}
