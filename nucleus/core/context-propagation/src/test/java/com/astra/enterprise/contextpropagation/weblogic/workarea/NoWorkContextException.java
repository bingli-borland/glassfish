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
 * <code>NoWorkContextException</code> is thrown when
 * {@link WorkContextMap} functions that require a
 * {@link WorkContext} are invoked without an existing
 * {@link WorkContext}.
 */
@SuppressWarnings("serial")
public class NoWorkContextException extends Exception 
{
  public NoWorkContextException() 
  {
    super();
  }
  
  public NoWorkContextException(String msg) 
  {
    super(msg);
  }
}
