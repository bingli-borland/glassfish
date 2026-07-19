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


import javax.servlet.*;
import javax.servlet.http.*;

public class ErrorTest extends HttpServlet {

    public void doGet (HttpServletRequest request,
                       HttpServletResponse response) {

        throw new java.lang.NoClassDefFoundError("test");
    }
}

