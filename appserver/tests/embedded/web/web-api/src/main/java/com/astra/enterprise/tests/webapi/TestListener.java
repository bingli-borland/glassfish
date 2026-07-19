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

import java.io.PrintStream;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;

public final class TestListener
  implements ServletContextListener
{
  public static String msg = "Context not YET initialized";
  
  public void contextInitialized(ServletContextEvent event)
  {
    System.out.println("TestListener : contextInitialized called");
    try
    {
      System.out.println("TestListener : Trying to load TestCacaoList");
      
      Class c = Class.forName("TestCacaoList");
      
      msg = "Class TestCacaoList loaded successfully from listener";
      System.out.println(msg);
    }
    catch (Exception ex)
    {
      msg = "Exception while loading class TestCacaoList from listener : " + ex.toString();
      System.out.println(msg);
    }
    System.out.println("TestListener : contextInitialized DONE");
  }
  
  public void contextDestroyed(ServletContextEvent event) {}
}
