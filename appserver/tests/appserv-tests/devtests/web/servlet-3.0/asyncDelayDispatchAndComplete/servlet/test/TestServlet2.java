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
import javax.servlet.annotation.*;
import javax.servlet.http.*;

@WebServlet(urlPatterns={"/test2"}, asyncSupported=true)
public class TestServlet2 extends HttpServlet implements AsyncListener {
    private static StringBuffer sb = new StringBuffer();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        addInfo("S2i");
        final AsyncContext asyncContext = req.startAsync();
        asyncContext.addListener(this);

        new Thread() {
            @Override
            public void run() {
                asyncContext.complete();
            }
        }.start();

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            //
        }
        addInfo("S2o");
    }

    public void onComplete(AsyncEvent event) throws IOException {
        addInfo("AC");
    }

    public void onTimeout(AsyncEvent event) throws IOException {
        // do nothing
    }

    public void onError(AsyncEvent event) throws IOException {
        // do nothing
    }

    public void onStartAsync(AsyncEvent event) throws IOException {
        // do nothing
    }

    static void addInfo(String text) {
        sb.append(text);
    }

    static void clearInfo() {
        sb.delete(0, sb.length());
    }

    static String getInfo() {
        return sb.toString();
    }
}
