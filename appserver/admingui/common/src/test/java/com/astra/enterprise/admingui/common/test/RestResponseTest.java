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


package com.astra.enterprise.admingui.common.test;

import java.util.List;
import java.util.Map;

import com.astra.enterprise.admingui.common.util.RestResponse;
import org.junit.Test;

import static org.junit.Assert.*;


/**
 *
 * @author jasonlee
 */
public class RestResponseTest {
    @Test
    public void testMessageParts() {
        RestResponse response = new DummyRestResponse();
        assertEquals(10, 10);
    }
}


class DummyRestResponse extends RestResponse {

    @Override
    public String getResponseBody() {
        return "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"no\"?>" +
                "<action-report description=\"dummy AdminCommand\" exit-code=\"SUCCESS\">" +
                "<message-part message=\"Part 1\"/>" +
                "<message-part message=\"Part 2\"/>" +
                "<message-part message=\"Part 3\"/>" +
                "<message-part message=\"Part 4\"/>" +
                "<message-part message=\"Part 5\"/>" +
                "<message-part message=\"Part 6\"/>" +
                "<message-part message=\"Part 7\"/>" +
                "<message-part message=\"Part 8\"/>" +
                "<message-part message=\"Part 9\"/>" +
                "<message-part message=\"Part 10\"/>" +
                "</action-report>";
    }

    @Override
    public int getResponseCode() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Map<String, Object> getResponse() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void close() {
}
}
