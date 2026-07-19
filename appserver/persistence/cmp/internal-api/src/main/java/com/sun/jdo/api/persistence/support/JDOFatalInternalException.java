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


/*
 * JDOFatalInternalException.java
 *
 * Created on March 8, 2000, 8:35 AM
 */

package com.sun.jdo.api.persistence.support;

/** 
 *
 * @author  Craig Russell
 * @version 0.1
 */
public class JDOFatalInternalException extends JDOFatalException {

  /**
   * Creates a new <code>JDOFatalInternalException</code> without detail message.
   */
  public JDOFatalInternalException() {
  }
  

  /**
   * Constructs a new <code>JDOFatalInternalException</code> with the specified detail message.
   * @param msg the detail message.
   */
  public JDOFatalInternalException(String msg) {
    super(msg);
  }

  /**
   * Constructs a new <code>JDOFatalInternalException</code> with the specified detail message and nested Exception.
   * @param msg the detail message.
   * @param nested the nested <code>Exception</code>.
   */
  public JDOFatalInternalException(String msg, Exception nested) {
    super(msg, nested);
  }
}

