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
import java.util.Locale;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/TestServlet")
public class TestServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        boolean passed = false;

        //req.setCharacterEncoding("Shift_JIS");

        boolean setLocale = Boolean.parseBoolean(req.getParameter("setLocale"));
        String name = req.getParameter("japaneseName");
        if ("\u3068\u4eba\u6587".equals(name)){
            passed = true;
        }

        //res.setCharacterEncoding("Shift_JIS");
        res.setContentType("text/html;charset=" + res.getCharacterEncoding());

        res.getWriter().print(passed + ":" + name);
    }
}
