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

import test.beans.SecondTestEventConditionalObserver;
import test.beans.TestEventConditionalObserver;
import test.beans.TestEventProducer;

@WebServlet(name = "mytest", urlPatterns = { "/myurl" })
public class ConditionalObserverTestServlet extends HttpServlet {

    @Inject
    TestEventProducer trsb;


    public void service(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        PrintWriter writer = res.getWriter();
        writer.write("Hello from Servlet 3.0.");
        String msg = "";

        trsb.fireEvents();
        if (TestEventConditionalObserver.documentCreatedEvent != 1){
            msg += "Document created event not received by observer";
        }
        
        if (TestEventConditionalObserver.documentUpdatedEvent != 2){
            msg += "Document updated event not received by observer";
        }
        
        if (TestEventConditionalObserver.documentApprovedEvents != 1){
            msg += "Document updated and approved event not " +
            		"received by observer";
        }
        
        if (TestEventConditionalObserver.documentAnyEvents != 4){
            msg += "# of Document event received by observer does not " +
            		"match expected values. expected = 2. observed="+ TestEventConditionalObserver.documentAnyEvents;
        }
        
        if (SecondTestEventConditionalObserver.documentCreatedEvent > 0) 
            msg += "A conditional observer was notified when it did not exist";
        
        

        writer.write(msg + "\n");
    }

}
