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


package example;

import javax.servlet.http.*;
import javax.servlet.*;

public class RegistrationServlet extends HttpServlet {
  public void service(HttpServletRequest req, HttpServletResponse res) 
    throws ServletException, java.io.IOException {
    System.out.println(this);
  }
}
