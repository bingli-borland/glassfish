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
import javax.servlet.*;
import javax.servlet.http.*;

public class ServletTest extends HttpServlet {

    public void doTrace(HttpServletRequest request,
                        HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
    }

    protected void doGet(int x) {
        // no op
    }

    /*
    protected void doPost(HttpServletRequest req, HttpServletResponse res) {
        // no op
    }
    */
}



