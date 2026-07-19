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

import static org.junit.Assert.assertEquals;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

import org.junit.Test;

public class LogParserTest {

    public static final String UNIFORM_SERVER_LOG_FILE = "uniform-server.log";

    public static final String ODL_SERVER_LOG_FILE = "odl-server.log";

    public static final int ULF_EXPECTED_REC_COUNT = 138;

    public static final int ODL_EXPECTED_REC_COUNT = 45;

    @Test
    public void testUniformLogFormatParser() throws Exception {
        System.out.println("Starting test testUniformLogFormatParser");
        InputStream in = LogParserTest.class.getResourceAsStream(UNIFORM_SERVER_LOG_FILE);        
        LogParser parser = new UniformLogParser(UNIFORM_SERVER_LOG_FILE);
        LogParserListenerImpl listener = new LogParserListenerImpl();
        parser.parseLog(new BufferedReader(new InputStreamReader(in)), listener); 
        System.out.println("Found " + listener.count + " records in log file.");
        assertEquals(ULF_EXPECTED_REC_COUNT,listener.count);
        System.out.println("Test passed, found " + listener.count + " records as expected.");
    }

    @Test
    public void testODLLogFormatParser() throws Exception {
        System.out.println("Starting test testODLLogFormatParser");
        InputStream in = LogParserTest.class.getResourceAsStream(ODL_SERVER_LOG_FILE);        
        LogParser parser = new ODLLogParser(ODL_SERVER_LOG_FILE);
        LogParserListenerImpl listener = new LogParserListenerImpl();
        parser.parseLog(new BufferedReader(new InputStreamReader(in)), listener); 
        System.out.println("Found " + listener.count + " records in log file.");
        assertEquals(ODL_EXPECTED_REC_COUNT,listener.count);
        System.out.println("Test passed, found " + listener.count + " records as expected.");
    }

    private static final class LogParserListenerImpl implements LogParserListener {

        int count = 0;
        
        @Override
        public void foundLogRecord(long pos, ParsedLogRecord object) {
            count++;    
        }

        @Override
        public void outputSummary(BufferedWriter writer, Object... objects)
                throws IOException {            
        }
        
        @Override
        public void close() throws IOException {            
        }
        
    }
}
