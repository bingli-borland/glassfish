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

/**
 * <code>PropertyReadOnlyException</code> is thrown when a user tries
 * to modify {@link WorkContextMap} properties that are read-only.
 */
@SuppressWarnings("serial")
public class PropertyReadOnlyException extends Exception {

  public PropertyReadOnlyException() {
    super();
  }

  public PropertyReadOnlyException(String msg) {
    super(msg);
  }
}
