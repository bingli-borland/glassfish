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


package jaxwsfromwsdl.client;
import org.testng.annotations.*;
import org.testng.Assert;
import java.lang.reflect.*;
import java.io.*;

public class JaxwsFromWsdlTestNG {


    private Class cls = null;
    private Constructor  ct = null;
    private Object  obj = null;
    private Method meth = null;

    @BeforeTest
    public void loadClass() throws Exception {
      try {
	cls = Class.forName ("jaxwsfromwsdl.client.AddNumbersClient");
        ct = cls.getConstructor();
        obj = ct.newInstance();
	// System.out.println ("class is loaded");
      } catch (Exception ex) {
	System.out.println ("Got ex, class is not loaded.");
        throw new Exception(ex);
      }
        System.out.println("done for init");
    }

    @Test(groups ={"functional"})
    public void testAddNumbers_JaxwsFromWsdl() throws Exception{
      boolean result = false; 
      try {
        meth = cls.getMethod("testAddNumbers");
        // System.out.println("meth="+ meth.toString());
        // System.out.println("cls="+ cls);
        // System.out.println("ct="+ ct);
        // System.out.println("obj="+ obj);
	result = (Boolean) meth.invoke(obj, (Object[])null);     
      } catch (Exception ex) {
	System.out.println ("got unexpected exception.");
        throw new Exception(ex);
      }
      Assert.assertTrue(result);
    }


    @Test(dependsOnMethods = { "testAddNumbers_JaxwsFromWsdl" })
    public void testAddNumbersException_JaxwsFromWsdl() throws Exception{
      boolean result = false; 
      try {
        meth = cls.getMethod("testAddNumbersException");
	result = (Boolean) meth.invoke(obj, (Object[])null);     
      } catch (Exception ex) {
	System.out.println ("got unexpected exception");
        throw new Exception(ex);
      }
      Assert.assertTrue(result);
    }

}
