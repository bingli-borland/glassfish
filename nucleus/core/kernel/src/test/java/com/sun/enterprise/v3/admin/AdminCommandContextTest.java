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


package com.sun.enterprise.v3.admin;

import static org.junit.Assert.assertEquals;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

import com.astra.enterprise.api.ActionReport;
import com.astra.enterprise.api.admin.AdminCommandContext;
import com.astra.enterprise.api.admin.AdminCommandContextImpl;
import org.junit.Test;

import com.sun.enterprise.v3.common.DoNothingActionReporter;
import com.sun.enterprise.v3.common.PlainTextActionReporter;

public class AdminCommandContextTest {

    @Test
    public void testSerialization() throws IOException, ClassNotFoundException {
        ByteArrayOutputStream os = new ByteArrayOutputStream();
        ObjectOutputStream oos = new ObjectOutputStream(os);
        ActionReport report = new PlainTextActionReporter();
        AdminCommandContext context = new AdminCommandContextImpl(null /* logger */, report);
        report.setFailureCause(new RuntimeException("Test"));
        oos.writeObject(context);
        ByteArrayInputStream is = new ByteArrayInputStream(os.toByteArray());
        ObjectInputStream ois = new ObjectInputStream(is);
        AdminCommandContext restored = (AdminCommandContextImpl) ois.readObject();
        assertEquals("failureCause", "Test", restored.getActionReport().getFailureCause().getMessage());
        // context.setPayload
    }

}
