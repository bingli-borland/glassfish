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

import java.io.BufferedReader;

/**
 * @author sanshriv
 *
 */
public interface LogParser {

    /**
     * @param input
     * @param query
     * @param listener
     * @throws LogParserException
     */
    public void parseLog(BufferedReader reader, 
            LogParserListener listener) throws LogParserException;
    
}
