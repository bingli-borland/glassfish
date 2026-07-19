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
import java.util.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.naming.*;

public class ResumeSession extends HttpServlet {

    public void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        boolean resume = false; 
        HttpSession session = req.getSession(false);
        if (session != null) {
            HashMap map = (HashMap) session.getAttribute("map");
            InitialContext ic = (InitialContext)
                session.getAttribute("JNDIInitialContext");

            if (map != null && "value1".equals(map.get("name1"))
                    && "value2".equals(map.get("name2"))
                    && (ic != null)) {
                resume = true;
            }
        }

        if (resume) {
            res.getWriter().print("Resume!");
        } else {
            res.getWriter().print("Not Resume!");
        }
    }
}
