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
import javax.servlet.*;
import javax.servlet.http.*;

public class TestServlet extends HttpServlet {
    
    public void doGet (HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        boolean passed = false;

        req.setCharacterEncoding("Shift_JIS");

        String name = req.getParameter("japaneseName");
        if ("\u3068\u4eba\u6587".equals(name)){
            passed = true;
        }

        res.getWriter().print(passed);
    }
}
