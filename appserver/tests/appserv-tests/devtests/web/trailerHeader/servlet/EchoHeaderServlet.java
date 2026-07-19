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
import java.io.InputStream;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class EchoHeaderServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.setContentType("text/plain");
        PrintWriter pw = resp.getWriter();
        // Header not visible yet, body not processed
        String value = req.getHeader("x-trailer");
        if (value == null) {
            value = "null";
        }
        pw.write(value);

        // Read the body - quick and dirty
        InputStream is = req.getInputStream();
        int count = 0;
        while (is.read() > -1) {
            count++;
        }

        pw.write(Integer.valueOf(count).toString());

        // Header should be visible now
        value = req.getHeader("x-trailer");
        if (value == null) {
            value = "null";
        }
        pw.write(value);
    }
}
