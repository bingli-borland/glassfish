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


package com.sun.enterprise.server.logging.logviewer.backend;

import java.io.IOException;
import java.io.ObjectInputStream;

import org.junit.Test;

import com.sun.enterprise.server.logging.logviewer.backend.LogFile.LogEntry;

/**
 * 
 * @author sanshriv
 *
 */
public class LogFileTest {

    @Test
    public void testLogEntryDeserialization() throws IOException, ClassNotFoundException {   
        ObjectInputStream objectInput = new ObjectInputStream(
                LogFileTest.class.getResource("logentry.bin").openStream());
        // Create and initialize a LogEntry from binary file
        LogFile.LogEntry entry = (LogEntry) objectInput.readObject(); 
        
        System.out.println("DateTime=" + entry.getLoggedDateTime());
        System.out.println("Level=" + entry.getLoggedLevel());
        System.out.println("Logger=" + entry.getLoggedLoggerName());
        System.out.println("Message=" + entry.getLoggedMessage());
        System.out.println("NameValuePairs=" + entry.getLoggedNameValuePairs());
        System.out.println("Product=" + entry.getLoggedProduct());
        System.out.println("MessageId=" + entry.getMessageId());
        System.out.println("RecordNumber=" + entry.getRecordNumber());
        
        objectInput.close();
    }

}
