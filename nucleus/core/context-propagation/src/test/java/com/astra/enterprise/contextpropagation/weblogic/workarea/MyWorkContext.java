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

import java.io.IOException;


public class MyWorkContext implements WorkContext {
  long l;

  @Override
  public void writeContext(WorkContextOutput out) throws IOException {
    out.writeLong(100L);
  }

  @Override
  public void readContext(WorkContextInput in) throws IOException {
    l = in.readLong();
  }

}
