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


package org.jvnet.hk2.config.provider.internal;

import java.security.AccessControlContext;
import java.security.AccessController;

/**
 * @author jwells
 *
 */
public class ConfigThreadContext {
    private static final ThreadLocal<ConfigThreadContext> tlc = new ThreadLocal<ConfigThreadContext>();

    private AccessControlContext acc;
    
    /**
     * Performs a runnable action while managing the callers AccessControlContext in thread local storage
     */
    public static void captureACCandRun(Runnable runnable) {
      ConfigThreadContext ts = tlc.get();
      if (null != ts && null != ts.acc) {
        // caller's original context already set
        runnable.run();
        return;
      }
      
      boolean created = (null == ts);
      if (created) {
        ts = new ConfigThreadContext();
        tlc.set(ts);
      }
      
      ts.acc = AccessController.getContext();
      
      try {
        runnable.run();
      } finally {
        ts.acc = null;
        if (created) {
          tlc.set(null);
        }
      }
    }
}
