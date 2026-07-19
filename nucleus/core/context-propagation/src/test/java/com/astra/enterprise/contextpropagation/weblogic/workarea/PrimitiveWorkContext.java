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


package com.astra.enterprise.contextpropagation.weblogic.workarea;

public interface PrimitiveWorkContext extends WorkContext {
  /**
   * Returns the data associated with this <code>PrimitiveWorkContext</code>.
   */
  public Object get();
}
