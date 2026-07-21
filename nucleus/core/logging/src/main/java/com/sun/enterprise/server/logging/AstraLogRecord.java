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


package com.sun.enterprise.server.logging;

import java.util.logging.LogRecord;
import java.util.logging.Level;

/**
 * This class provides additional attributes not supported by JUL LogRecord
 * @author rinamdar
 */
public class AstraLogRecord extends LogRecord {
    
    /**
     * SVUID for serialization compatibility 
     */
    private static final long serialVersionUID = -818792012235891720L;
    
    private String threadName;
    
    public AstraLogRecord(Level level, String msg) {
        super(level, msg);
    }
        
    public AstraLogRecord(LogRecord record) {
        this(record.getLevel(), record.getMessage());
        
        this.setLoggerName(record.getLoggerName());
        this.setMillis(record.getMillis());
        this.setParameters(record.getParameters());
        this.setResourceBundle(record.getResourceBundle());
        this.setResourceBundleName(record.getResourceBundleName());
        this.setSequenceNumber(record.getSequenceNumber());
        this.setSourceClassName(record.getSourceClassName());
        this.setSourceMethodName(record.getSourceMethodName());
        this.setThreadID(record.getThreadID());
        this.setThrown(record.getThrown());
    }

    public String getThreadName() {
        return threadName;
    }

    public void setThreadName(String threadName) {
        this.threadName = threadName;
    }
}
