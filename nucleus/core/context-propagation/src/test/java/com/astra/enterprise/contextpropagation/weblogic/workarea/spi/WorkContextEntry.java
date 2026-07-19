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


package com.astra.enterprise.contextpropagation.weblogic.workarea.spi;

import java.io.IOException;

import com.astra.enterprise.contextpropagation.weblogic.workarea.WorkContext;
import com.astra.enterprise.contextpropagation.weblogic.workarea.WorkContextOutput;



/**
 * <code>WorkContextEntry</code> encapsulates the runtime state of a
 * WorkArea property so that it can be marshaled transparently by an
 * underlying protocol.
 * @exclude
 */
public interface WorkContextEntry 
{
  public static final WorkContextEntry
    NULL_CONTEXT = new WorkContextEntryImpl(null, null, 1);
  
  public WorkContext getWorkContext();
  public String getName();
  public int getPropagationMode();
  public boolean isOriginator();

  /**
   * Writes the implementation of {@link com.astra.enterprise.contextpropagation.weblogic.workarea.WorkContext} to the
   * {@link com.astra.enterprise.contextpropagation.weblogic.workarea.WorkContextOutput} data stream.
   */
  public void write(WorkContextOutput out) throws IOException;
}
