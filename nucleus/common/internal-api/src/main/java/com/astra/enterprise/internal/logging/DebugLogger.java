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


package com.astra.enterprise.internal.logging;

import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

/**
 * 
 * Helper class for logging FINE level messages.
 */
public class DebugLogger {
    
    public static DebugLogger getDebugLogger(String name) {
      return new DebugLogger(name);
    }
        
    // Delegate logger instance.
    private Logger logger;

    private DebugLogger(String name) {
      logger = Logger.getLogger(name);
    }
    
    public boolean isDebugEnabled() {
      return logger.isLoggable(Level.FINE);
    }
    
    public void debug(String msg) {
      logger.fine(msg);
    }
    
    public void debug(String msg, Throwable thrown) {
      LogRecord rec = new LogRecord(Level.FINE, msg);
      rec.setThrown(thrown);
      logger.log(rec);
    }

}
