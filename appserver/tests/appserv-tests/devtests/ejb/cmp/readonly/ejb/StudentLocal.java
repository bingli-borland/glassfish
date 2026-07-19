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


package com.sun.s1asdev.ejb.cmp.readonly.ejb;

import java.util.ArrayList;
import javax.ejb.EJBLocalObject;

public interface StudentLocal extends EJBLocalObject {
 
  /**
   * Returns the Name of a student.
   */
   public String getName();


  /**
   * Sets the Name of a student.
   */
   public void setName(String name, boolean notify);
}
