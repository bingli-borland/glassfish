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


package com.astra.enterprise.admin.rest.utils.xml;

import com.sun.enterprise.v3.common.ActionReporter;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Properties;

/**
 *
 * @author jasonlee
 */
public class RestActionReporter extends ActionReporter {
    public RestActionReporter() {
        super();
        setExtraProperties(new Properties());
    }

    @Override
    public void writeReport(OutputStream os) throws IOException {
        // no-op
    }

    public String getCombinedMessage() {
        StringBuilder sb = new StringBuilder();
        getCombinedMessages(this, sb);
        return sb.toString().replaceAll(EOL_MARKER, "\n");
    }
}
