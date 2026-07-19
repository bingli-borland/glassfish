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

import java.io.DataInput;
import java.io.IOException;



/**
 * <code>WorkContextInput</code> is a primitive stream used for
 * unmarshaling {@link WorkContext} implementations.
 *
 * @see weblogic.workarea.WorkContextOuput
 */
public interface WorkContextInput extends DataInput {
  /**
   * Reads an 8-bit, variable-length, ASCII string from the underlying
   * data stream.
   */
  public String readASCII() throws IOException;

  /**
   * Reads a {@link WorkContext} from the underlying
   * stream. The class is encoded as part of the marshaled form in a
   * protocol-dependent fashion to allow remote java implementations
   * to decode it.
   */
  public WorkContext readContext() throws IOException, ClassNotFoundException;
}
