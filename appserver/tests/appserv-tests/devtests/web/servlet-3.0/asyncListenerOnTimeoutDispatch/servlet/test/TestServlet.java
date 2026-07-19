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


import java.io.IOException;
import java.io.PrintWriter;
import java.util.Enumeration;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/output")
public class TestServlet extends HttpServlet {
    public void service(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        try {
            Thread.currentThread().sleep(1000);
        } catch(InterruptedException ex) {
            ex.printStackTrace();
        }
        PrintWriter writer = res.getWriter();
        String attrA = (String)req.getAttribute("A");
        String attrB = (String)req.getAttribute("C");
        StringBuilder sb = new StringBuilder("Hello world: ");
        if (attrA != null) {
            sb.append(attrA);
        }
        if (attrB != null) {
            sb.append(", ");
            sb.append(attrB);
        }
        String output = sb.toString(); 
        writer.write(output);
        System.out.println(output);
    }
}
