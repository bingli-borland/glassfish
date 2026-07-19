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
import javax.servlet.AsyncContext;
import javax.servlet.RequestDispatcher;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletMapping;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(asyncSupported = true, name="fa5raP", value = "/DispatchServlet", loadOnStartup = 1)
public class DispatchServlet extends HttpServlet {

  public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException{
          request.getServletContext().log(this.getClass().getSimpleName() + " " 
                                          + request.getHttpServletMapping());
          HttpServletMapping forwardMapping = (HttpServletMapping) request.getAttribute(RequestDispatcher.FORWARD_MAPPING);
          request.getServletContext().log(this.getClass().getSimpleName() + " FORWARD_MAPPING attribute: " 
                                          + forwardMapping);
          HttpServletMapping includeMapping = (HttpServletMapping) request.getAttribute(RequestDispatcher.INCLUDE_MAPPING);
          request.getServletContext().log(this.getClass().getSimpleName() + " INCLUDE_MAPPING attribute: " 
                                          + includeMapping);
          HttpServletMapping asyncMapping = (HttpServletMapping) request.getAttribute(AsyncContext.ASYNC_MAPPING);
          request.getServletContext().log(this.getClass().getSimpleName() + " ASYNC_MAPPING attribute: " 
                                          + asyncMapping);
          
    AsyncContext asyncContext = request.startAsync();
    asyncContext.setTimeout(0);
    asyncContext.dispatch("/ServletC");
  }
}
