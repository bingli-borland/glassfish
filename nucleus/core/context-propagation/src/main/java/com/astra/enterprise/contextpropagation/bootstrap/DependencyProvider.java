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


package com.astra.enterprise.contextpropagation.bootstrap;

import com.astra.enterprise.contextpropagation.wireadapters.WireAdapter;
import org.jvnet.hk2.annotations.Contract;

/**
 * A DependencyProvider knows where all the adaptors required by context 
 * propagation are.
 */
@Contract
public interface DependencyProvider {
  public LoggerAdapter getLoggerAdapter();
  public ThreadLocalAccessor getThreadLocalAccessor();
  public ContextAccessController getContextAccessController();
  public WireAdapter getDefaultWireAdapter();
  public String getGuid();
}
