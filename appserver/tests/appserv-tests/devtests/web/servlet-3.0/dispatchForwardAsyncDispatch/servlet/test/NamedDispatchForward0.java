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
                
@WebServlet(urlPatterns={"/nameddispatchforward0"}, asyncSupported=true)
public class NamedDispatchForward0 extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {
                    
        String servletName = "test.DispatchForward";
        if (!req.getDispatcherType().equals(DispatcherType.ASYNC)) {
            System.out.println("DF0: named forwarding " + servletName);
            getServletContext().getNamedDispatcher(servletName).forward(req, res);
        } else {        
            System.out.println("DF0: async dispatch type ...");
            PrintWriter writer = res.getWriter();
            writer.write("Hello from DispatchForward0\n");
        } 
    }       
}
