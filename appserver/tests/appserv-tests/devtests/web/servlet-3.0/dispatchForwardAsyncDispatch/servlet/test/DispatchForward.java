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

import java.io.IOException;
import java.io.PrintWriter;
            
import javax.servlet.DispatcherType;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
                
@WebServlet(urlPatterns={"/dispatchforward"}, asyncSupported=true)
public class DispatchForward extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {
                    
        String forwardUrl = "/asyncdispatch";
        String withargs = req.getParameter("withargs");
        if (withargs != null) {
            forwardUrl = forwardUrl + "?withargs=" + withargs;
        }

        if (!req.getDispatcherType().equals(DispatcherType.ASYNC)) {
            System.out.println("DF: forwarding " + forwardUrl);
            req.getRequestDispatcher(forwardUrl).forward(req, res);
        } else {        
            System.out.println("DF: async dispatch type ...");
            PrintWriter writer = res.getWriter();
            writer.write("Hello from DispatchForward\n");
        } 
    }       
}
