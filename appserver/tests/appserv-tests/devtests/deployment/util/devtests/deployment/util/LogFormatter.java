/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


/*
 * LogFormatter.java
 *
 * Created on January 28, 2005, 1:58 PM
 */

package devtests.deployment.util;

import java.util.logging.Formatter;
import java.util.logging.LogRecord;

/**
 * I just hate the jdk formatters
 *
 * @author dochez
 */
public class LogFormatter extends Formatter {
    
    /** Creates a new instance of LogFormatter */
    public LogFormatter() {
    }
   
    public String format(LogRecord record) {
        return record.getMessage()+"\n";
    }
}
