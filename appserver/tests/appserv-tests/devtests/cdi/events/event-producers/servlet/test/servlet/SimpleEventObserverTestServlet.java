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
public class SimpleEventObserverTestServlet extends HttpServlet {

    @Inject
    TestEventProducer trsb;


    public void service(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        PrintWriter writer = res.getWriter();
        writer.write("Hello from Servlet 3.0.");
        String msg = "";

        trsb.fireEvents();
        if (TestEventObserver.documentCreatedEvent != 1){
            msg += "Document created event not received by observer";
        }
        
        if (TestEventObserver.documentUpdatedEvent != 2){
            msg += "Document updated event not received by observer";
        }
        
        if (TestEventObserver.documentApprovedEvents != 1){
            msg += "Document updated and approved event not " +
            		"received by observer";
        }
        
        
        if (TestEventObserver.documentAnyEvents != 4){
            msg += "# of Document event received by observer does not " +
            		"match expected values. expected = 2. observed="+ TestEventObserver.documentAnyEvents;
        }

        writer.write(msg + "\n");
    }

}
