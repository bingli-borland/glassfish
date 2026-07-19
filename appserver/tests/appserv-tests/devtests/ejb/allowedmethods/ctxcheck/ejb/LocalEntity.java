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


package com.sun.s1asdev.ejb.allowedmethods.ctxcheck;

import java.util.ArrayList;
import javax.ejb.EJBLocalObject;
import java.rmi.RemoteException;


public interface LocalEntity
    extends EJBLocalObject
{
 
  /**
   * Returns the Name of a student.
   * exception RemoteException
   */
   public String getName();


  /**
   * Sets the Name of a student.
   * exception RemoteException
   */
   public void setName(String name);

   public void localEntityGetEJBObject();
          
   public void localEntityGetEJBLocalObject();

   public void localEntityGetEJBHome();

   public void localEntityGetEJBLocalHome();

}
