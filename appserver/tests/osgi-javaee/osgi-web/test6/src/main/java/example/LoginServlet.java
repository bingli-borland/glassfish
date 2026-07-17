/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package example;

import javax.servlet.http.*;
import javax.servlet.*;

public class LoginServlet extends HttpServlet {
  public void service(HttpServletRequest req, HttpServletResponse res) 
    throws ServletException, java.io.IOException {
    System.out.println(this);
  }
}
