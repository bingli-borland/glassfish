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
 * JDOFatalDataStoreException.java
 *
 * Created on March 8, 2000, 8:36 AM
 */

package com.sun.jdo.api.persistence.support;

/** 
 *
 * @author  clr
 * @version 0.1
 */
public class JDOFatalDataStoreException extends JDOFatalException {

  /**
   * Creates a new <code>JDOFatalDataStoreException</code> without detail message.
   */
  public JDOFatalDataStoreException() {
  }
  

  /**
   * Constructs a new <code>JDOFatalDataStoreException</code> with the specified detail message.
   * @param msg the detail message.
   */
  public JDOFatalDataStoreException(String msg) {
    super(msg);
  }

  /**
   * Constructs a new <code>JDOFatalDataStoreException</code> with the specified detail message and nested Exception.
   * @param msg the detail message.
   * @param nested the nested <code>Exception</code>.
   */
  public JDOFatalDataStoreException(String msg, Exception nested) {
    super(msg, nested);
  }
}

