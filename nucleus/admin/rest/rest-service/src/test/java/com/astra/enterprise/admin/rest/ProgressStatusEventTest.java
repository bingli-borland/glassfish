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


package com.astra.enterprise.admin.rest;

import com.sun.enterprise.admin.remote.reader.ProgressStatusEventJsonProprietaryReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import javax.ws.rs.core.MediaType;
import com.astra.enterprise.admin.rest.provider.ProgressStatusEventJsonProvider;
import com.astra.enterprise.api.admin.progress.ProgressStatusEvent;
import com.astra.enterprise.api.admin.progress.ProgressStatusEventComplete;
import com.astra.enterprise.api.admin.progress.ProgressStatusEventCreateChild;
import com.astra.enterprise.api.admin.progress.ProgressStatusEventProgress;
import com.astra.enterprise.api.admin.progress.ProgressStatusEventSet;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author martinmares
 */
public class ProgressStatusEventTest {
    
    private static ProgressStatusEventSet EVENT_SET = new ProgressStatusEventSet("a", 1, null);
    private static ProgressStatusEventProgress EVENT_PROGRESS = new ProgressStatusEventProgress("a", 3, "some message", true);
    private static ProgressStatusEventComplete EVENT_COMPLETE = new ProgressStatusEventComplete("a", "some message");
    private static ProgressStatusEventCreateChild EVENT_CREATE_CHILD = new ProgressStatusEventCreateChild("a", "child", "a.b", 10, 5);
    
    private static ProgressStatusEventJsonProvider writer = new ProgressStatusEventJsonProvider();
    private static ProgressStatusEventJsonProprietaryReader reader = new ProgressStatusEventJsonProprietaryReader();
    
    @Test
    public void testEventSet() throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        writer.writeTo(EVENT_SET, null, null, null, MediaType.APPLICATION_JSON_TYPE, null, baos);
        baos.close();
        ByteArrayInputStream bais = new ByteArrayInputStream(baos.toByteArray());
        ProgressStatusEvent event = reader.readFrom(bais, MediaType.APPLICATION_JSON);
        assertEquals(event, EVENT_SET);
    }
    
    @Test
    public void testEventProgress() throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        writer.writeTo(EVENT_PROGRESS, null, null, null, MediaType.APPLICATION_JSON_TYPE, null, baos);
        baos.close();
        ByteArrayInputStream bais = new ByteArrayInputStream(baos.toByteArray());
        ProgressStatusEvent event = reader.readFrom(bais, MediaType.APPLICATION_JSON);
        assertEquals(event, EVENT_PROGRESS);
    }
    
    @Test
    public void testEventComplete() throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        writer.writeTo(EVENT_COMPLETE, null, null, null, MediaType.APPLICATION_JSON_TYPE, null, baos);
        baos.close();
        ByteArrayInputStream bais = new ByteArrayInputStream(baos.toByteArray());
        ProgressStatusEvent event = reader.readFrom(bais, MediaType.APPLICATION_JSON);
        assertEquals(event, EVENT_COMPLETE);
    }
    
    @Test
    public void testEventCreateChild() throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        writer.writeTo(EVENT_CREATE_CHILD, null, null, null, MediaType.APPLICATION_JSON_TYPE, null, baos);
        baos.close();
        ByteArrayInputStream bais = new ByteArrayInputStream(baos.toByteArray());
        ProgressStatusEvent event = reader.readFrom(bais, MediaType.APPLICATION_JSON);
        assertEquals(event, EVENT_CREATE_CHILD);
    }
    
}
