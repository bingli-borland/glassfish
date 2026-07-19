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
import java.net.*;
import java.util.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.MultipartConfig;

@MultipartConfig(maxFileSize=20480)
public class ServletTest extends HttpServlet {

    private ServletContext context;
    
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
    }

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {        

        PrintWriter out = response.getWriter();
        response.setContentType("text/html");

        // Do getParameter first, to test if it works if getParts not called.
        out.write("getParameter(\"xyz\"): " + request.getParameter("xyz"));
        out.write("\n\n");
        for (Part p: request.getParts()) {

            out.write("Part name: " + p.getName()+ "\n");
            out.write("Size: " + p.getSize() + "\n");
            out.write("Content Type: " + p.getContentType() + "\n");
            out.write("Header Names:");
            for (String name: p.getHeaderNames()) {
                out.write(" " + name);
            }
            out.write("\n");
        }
        out.flush();
    }

}



