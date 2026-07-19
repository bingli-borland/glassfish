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
 * JDODataStoreException.java
 *
 * Created on March 8, 2000, 8:37 AM
 */

package com.sun.jdo.api.persistence.support;

/** 
 *
 * @author  Craig Russell
 * @version 0.1
 */
public class JDODataStoreException extends JDOCanRetryException {

  /**
   * Creates a new <code>JDODataStoreException</code> without detail message.
   */
  public JDODataStoreException() {
  }
  

  /**
   * Constructs a new <code>JDODataStoreException</code> with the specified detail message.
   * @param msg the detail message.
   */
  public JDODataStoreException(String msg) {
    super(msg);
  }

  /**
   * Constructs a new <code>JDODataStoreException</code> with the specified detail message and nested Exception.
   * @param msg the detail message.
   * @param nested the nested <code>Exception</code>.
   */
  public JDODataStoreException(String msg, Exception nested) {
    super(msg, nested);
  }
  
  /** Constructs a new <code>JDODataStoreException</code> with the specified detail message
   * and failed object array.
   * @param msg the detail message.
   * @param failed the failed object array.
   */
  public JDODataStoreException(String msg, Object[] failed) {
    super(msg, failed);
  }
  
  /** Constructs a new <code>JDODataStoreException</code> with the specified detail message,
   * nested exception, and failed object array.
   * @param msg the detail message.
   * @param nested the nested <code>Exception</code>.
   * @param failed the failed object array.
   */
  public JDODataStoreException(String msg, Exception nested, Object[] failed) {
    super(msg, nested, failed);
  }
}

