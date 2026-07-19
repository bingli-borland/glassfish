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


package com.sun.enterprise.server.logging.parser;

import java.io.BufferedWriter;
import java.io.IOException;

/**
 * @author sanshriv
 *
 */
public interface LogParserListener {
    
    /**
     * Invoked when the parser parses a log record from an input stream.
     * @param object
     */
    public void foundLogRecord(long position, ParsedLogRecord object);

    /**
     * Invoked to output the summary after all the records have been parsed.
     * @param writer
     * @param objects
     */
    public void outputSummary(BufferedWriter writer, Object ... objects) throws IOException;
    
    /**
     * Release any resources that were acquired during the initialization. 
     */
    public void close() throws IOException;
    
}
