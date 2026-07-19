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

import test.beans.TestEventObserver;
import test.beans.TestEventProducer;

@WebServlet(name = "mytest", urlPatterns = { "/myurl" })
public class MultipleEventQualifierTestServlet extends HttpServlet {

    @Inject
    TestEventProducer trsb;

    public void service(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        PrintWriter writer = res.getWriter();
        writer.write("Hello from Servlet 3.0.");
        String msg = "";

        trsb.fireEvents();
        if (TestEventObserver.documentAfterBlogUpdate != 1) {
            msg += "Blog updated event not received by observer";
        }

        if (TestEventObserver.documentAfterDocumentUpdate != 1) {
            msg += "Document updated event not received by observer";
        }
        
        if (TestEventObserver.documentOnAnyBlogEvent != 1) {
            msg += "On Any Blog event not received by observer";
        }
        
        if (TestEventObserver.documentOnAnyDocumentEvent != 3) {
            msg += "On any document event not received by observer";
        }
        


        writer.write(msg + "\n");
    }

}
