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
 * JDOObjectNotFoundException.java
 *
 * Created on May 06, 2002
 */

package com.sun.jdo.api.persistence.support;

/** 
 * JDOObjectNotFoundException is thrown instead of a more generic JDODataStoreException
 * in case an internal or an external query returned 0 rows.
 *
 * @author  Marina Vatkina
 * @version 0.1
 */
public class JDOObjectNotFoundException extends JDODataStoreException {

  /**
   * Creates a new <code>JDOObjectNotFoundException</code> without detail message.
   */
  public JDOObjectNotFoundException() {
  }
  

  /**
   * Constructs a new <code>JDOObjectNotFoundException</code> with the specified 
   * detail message.
   * @param msg the detail message.
   */
  public JDOObjectNotFoundException(String msg) {
    super(msg);
  }

  /**
   * Constructs a new <code>JDOObjectNotFoundException</code> with the specified 
   * detail message and nested Exception.
   * @param msg the detail message.
   * @param nested the nested <code>Exception</code>.
   */
  public JDOObjectNotFoundException(String msg, Exception nested) {
    super(msg, nested);
  }
  
  /** Constructs a new <code>JDOObjectNotFoundException</code> with the specified 
   * detail message and failed object array.
   * @param msg the detail message.
   * @param failed the failed object array.
   */
  public JDOObjectNotFoundException(String msg, Object[] failed) {
    super(msg, failed);
  }
  
  /** Constructs a new <code>JDOObjectNotFoundException</code> with the specified 
   * detail message, nested exception, and failed object array.
   * @param msg the detail message.
   * @param nested the nested <code>Exception</code>.
   * @param failed the failed object array.
   */
  public JDOObjectNotFoundException(String msg, Exception nested, Object[] failed) {
    super(msg, nested, failed);
  }
}

