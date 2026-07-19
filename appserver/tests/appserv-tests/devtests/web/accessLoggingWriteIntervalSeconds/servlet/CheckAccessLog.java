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

public class CheckAccessLog extends HttpServlet {

    public void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {

        String location = req.getParameter("location");
        String[] files = new File(location + "/domains/domain1/logs/access").list();
        if (files != null && files.length == 2) {
            for (int i=0; i<files.length; i++) {
                resp.getWriter().println("File "+files[i]);
                if (files[i].startsWith("server")) {
                    File file = new File(location + "/domains/domain1/logs/access/"+files[i]);
                    resp.getWriter().println("file length "+file.exists()+" "+file.length());
                    if (file.length() > 0) {
                        resp.getWriter().println("SUCCESS!");
                    }
                }
            }
        }    
    }
}
