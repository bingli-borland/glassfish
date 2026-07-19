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

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class TestServlet extends HttpServlet {
    private volatile Integer i = null;
    private volatile Boolean initBeforeGetConfig = null;
    
    public void init() {
        i = new Integer(1);
    }

    public ServletConfig getServletConfig() {
        if (initBeforeGetConfig == null || i == null) {
            initBeforeGetConfig = ((i != null) ? Boolean.TRUE : Boolean.FALSE);
        }
        return super.getServletConfig();
    }

    public void service(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        PrintWriter writer = res.getWriter();
        boolean result = (initBeforeGetConfig == null || initBeforeGetConfig);
        writer.println(result);
    }
}
