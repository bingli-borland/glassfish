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

import com.astra.enterprise.contextpropagation.bootstrap.ContextAccessController;
import com.astra.enterprise.contextpropagation.internal.AccessControlledMap;
import com.astra.enterprise.contextpropagation.internal.AccessControlledMap.ContextAccessLevel;

public class MockContextAccessController extends
    ContextAccessController {

  @Override
  public boolean isAccessAllowed(String key, AccessControlledMap.ContextAccessLevel type) {
    if (type == ContextAccessLevel.READ && isEveryoneAllowedToRead(key)) {
      return true; // First do a quick check for read access
    }
    return true;
  }

  @Override
  public boolean isEveryoneAllowedToRead(String key) {
    return false;
  }

}
