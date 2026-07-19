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

import com.astra.enterprise.contextpropagation.internal.AccessControlledMap;

/**
 * Used to integrate with the thread management system to safely save to
 * and retrieve the ContextMap associated to the current thread.
 */
public interface ThreadLocalAccessor {
  /**
   * Saves the ContextMap on the current thread.
   * @param contextMap
   */
  public void set(AccessControlledMap contextMap);

  /**
   * @return the ContextMap saved on the current thread.
   */
  public AccessControlledMap get();
}
