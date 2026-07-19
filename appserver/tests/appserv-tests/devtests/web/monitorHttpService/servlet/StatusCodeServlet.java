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


import java.io.*;
import java.util.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class StatusCodeServlet extends HttpServlet {

    public void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {
        String codeStr = req.getParameter("code");
        int code = HttpServletResponse.SC_OK;
        if (codeStr != null) {
            code = Integer.parseInt(codeStr);
        }
        res.getWriter().write("DONE");
        if (0 <= code && code <= 399) {
            res.setStatus(code);
        } else {
            res.sendError(code);
        }
    }
}


