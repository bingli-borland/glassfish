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


package com.sun.s1asdev.ejb.bmp.readonly.ejb;

import java.util.ArrayList;
import javax.ejb.EJBLocalObject;

public interface StudentLocal extends EJBLocalObject {
 
  /**
   * Returns the CourseIds that a student is enrolled in. 
   * @param studentId primary key of the student object
   * @param courseId primary key of the course object
   * 
   */
   public ArrayList getCourseIds();

  /**
   * Returns the Name of a student.
   */
   public String getName();


  /**
   * Sets the Name of a student.
   */
   public void setName(String name, boolean notify);
}
