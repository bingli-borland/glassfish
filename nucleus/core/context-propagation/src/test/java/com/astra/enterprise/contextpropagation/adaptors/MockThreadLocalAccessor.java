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


package com.astra.enterprise.contextpropagation.adaptors;

import com.astra.enterprise.contextpropagation.bootstrap.ThreadLocalAccessor;
import com.astra.enterprise.contextpropagation.internal.AccessControlledMap;

public class MockThreadLocalAccessor implements ThreadLocalAccessor {
  private ThreadLocal<AccessControlledMap> mapThreadLocal = new ThreadLocal<AccessControlledMap>();

  @Override
  public void set(AccessControlledMap contextMap) {
    mapThreadLocal.set(contextMap);    
  }

  @Override
  public AccessControlledMap get() {
    //MockLoggerAdapter.debug("Thread: " + Thread.currentThread().getId() + " map: " + mapThreadLocal.get());
    return mapThreadLocal.get();
  }

}
