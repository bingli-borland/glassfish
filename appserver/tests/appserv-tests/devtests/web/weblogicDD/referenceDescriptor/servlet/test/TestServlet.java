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

import javax.annotation.Resource;
import javax.ejb.EJB;
import javax.jms.Queue;
import javax.naming.InitialContext;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import javax.sql.DataSource;

@WebServlet("/mytest")
public class TestServlet extends HttpServlet {
    private @Resource(name="myds") DataSource ds;
    private Queue queue;
    private @EJB Sless sless;

    public void init() throws ServletException {
        try {
            InitialContext ic = new InitialContext();
            queue = (Queue)ic.lookup("java:comp/env/jms/QueueName");   
        } catch(Exception ex) {
            throw new ServletException(ex);
        }
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {
        String queueName = null;
        try {
            int loginTimeout = ds.getLoginTimeout();
            queueName = queue.getQueueName();
        } catch(Exception ex) {
            throw new RuntimeException(ex);
        }
        res.getWriter().println(sless.hello() + ":" + queueName);
    }
}
