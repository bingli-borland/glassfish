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


package com.sun.gjc.util;

import com.sun.logging.LogDomains;
import java.util.logging.Level;
import java.util.logging.Logger;
import com.astra.enterprise.api.jdbc.SQLTraceListener;
import com.astra.enterprise.api.jdbc.SQLTraceRecord;

/**
 * Implementation of SQLTraceListener to listen to events related to a 
 * sql record tracing. 
 * 
 * @author Shalini M
 */
public class SQLTraceLogger implements SQLTraceListener {
    
    private static Logger _logger = initLogger();

    private static Logger initLogger() {
        _logger = LogDomains.getLogger(SQLTraceLogger.class, LogDomains.SQL_TRACE_LOGGER);
        return _logger;
    }
    
    public SQLTraceLogger() {
        
    }
    
    public void sqlTrace(SQLTraceRecord record) {
        _logger.log(Level.FINE, record.toString());
    }

}
