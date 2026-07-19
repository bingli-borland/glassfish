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


package com.sun.enterprise.admin.remote.sse;

import com.sun.enterprise.admin.remote.reader.ProprietaryReader;
import java.io.IOException;
import java.io.InputStream;

/**
 * Proprietary reader for SSE
 */
public class GfSseEventReceiverProprietaryReader implements ProprietaryReader<GfSseEventReceiver> {

    @Override
    public boolean isReadable(final Class<?> type, final String contentType) {
        return type ==  GfSseEventReceiver.class
                && contentType != null
                && contentType.startsWith("text/event-stream");
    }

    @Override
    public GfSseEventReceiver readFrom(final InputStream is, final String contentType) throws IOException {
        return new GfSseEventReceiver(is);
    }
}
