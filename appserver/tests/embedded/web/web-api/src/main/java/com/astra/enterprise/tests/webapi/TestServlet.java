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


package com.astra.enterprise.tests.webapi;

import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class TestServlet
  extends HttpServlet
{
  public String msg_listener = null;
  
  public void init(ServletConfig config)
    throws ServletException
  {
    super.init(config);
    
    this.msg_listener = TestListener.msg;
  }
  
  protected void doGet(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse)
    throws ServletException, IOException
  {
    System.out.println("Servlet TestServlet doGet called");
    
    String msg_servlet = null;
    try
    {
      Class c = Class.forName("TestCacaoList");
      msg_servlet = "Class TestCacaoList loaded successfully from servlet";
      System.out.println(msg_servlet);
    }
    catch (Exception ex)
    {
      msg_servlet = "Exception while loading class TestCacaoList from servlet : " + ex.toString();
      System.out.println(msg_servlet);
    }
    PrintWriter out = httpServletResponse.getWriter();
    out.println("CACAO Glash Fish Test Servlet with logs !!");
    out.println("Context Init Msg = " + this.msg_listener);
    out.println("Servlet Msg = " + msg_servlet);
    out.flush();
    out.close();
    
    System.out.println("Servlet TestServlet doGet DONE");
  }
}
