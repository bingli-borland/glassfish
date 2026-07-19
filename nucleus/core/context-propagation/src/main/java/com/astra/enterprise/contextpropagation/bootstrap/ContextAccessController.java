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

import com.astra.enterprise.contextpropagation.InsufficientCredentialException;
import com.astra.enterprise.contextpropagation.internal.AccessControlledMap;

public abstract class ContextAccessController {
  /**
   * Checks whether access of type <code>type</code> is allowed
   * on <code>key</code> based on the user associated to the
   * current thread.
   *
   * @param key the key to check access for
   * @param type the type of access required
   * @return true if access is allowed, false otherwise
   */
  public abstract boolean isAccessAllowed(String key, 
      AccessControlledMap.ContextAccessLevel type);
  
  /**
   * Checks if access is allowed and throws an InsufficientCredentialException
   * if access is not allowed.
   * @throws InsufficientCredentialException if access could not be granted
   */
  public void checkAccessAllowed(String key, 
      AccessControlledMap.ContextAccessLevel type) 
          throws InsufficientCredentialException {
    if (!isAccessAllowed(key, type)) {
      throw new InsufficientCredentialException();
    }
  }
  
  /**
   * @param key The name of a context
   * @return true if everyone can read the context named by key
   */
  public abstract boolean isEveryoneAllowedToRead(String key);
}
