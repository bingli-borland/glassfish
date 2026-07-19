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


package com.astra.enterprise.sse.api;

/**
 * Represents a Server-Sent Event data.
 *
 * <p>
 * {@code new ServerSentEventData().data("YHOO").data("+2").data("10)} would send
 * the following event (followed by blank line):
 * <pre>
 * data:YHOO
 * data:+2
 * data:10
 *
 * </pre>
 *
 * <p>
 * {@code new ServerSentEventData().comment("test stream")} would send the
 * following event (followed by blank line):
 * <pre>
 * :test stream
 *
 * </pre>
 *
 * <p>
 * {@code new ServerSentEventData().data("first event").id("1")} would send the
 * following event (followed by blank line):
 * <pre>
 * data:first event
 * id:1
 * </pre>
 *
 * <p>
 * {@code new ServerSentEventData().event("add").data("73857293")} would send the
 * following event (followed by blank line):
 * <pre>
 * event:add
 * data:73857293
 *
 * </pre>
 *
 * @author Jitendra Kotamraju
 */
public final class ServerSentEventData {
    
    private final StringBuilder strBuilder = new StringBuilder();

    public ServerSentEventData comment(String comment) {
        strBuilder.append(':');
        strBuilder.append(comment);
        strBuilder.append('\n');
        return this;
    }

    public ServerSentEventData data(String data) {
        strBuilder.append("data:");
        strBuilder.append(data);
        strBuilder.append('\n');
        return this;
    }

    public ServerSentEventData data() {
        strBuilder.append("data");
        strBuilder.append('\n');
        return this;
    }

    public ServerSentEventData event(String event) {
        strBuilder.append("event:");
        strBuilder.append(event);
        strBuilder.append('\n');
        return this;
    }

    public ServerSentEventData id(String id) {
        strBuilder.append("id:");
        strBuilder.append(id);
        strBuilder.append('\n');
        return this;
    }

    public ServerSentEventData id() {
        strBuilder.append("id");
        strBuilder.append('\n');
        return this;
    }

    public ServerSentEventData retry(int retry) {
        strBuilder.append("retry:");
        strBuilder.append(String.valueOf(retry));
        strBuilder.append('\n');
        return this;
    }

    @Override
    public String toString() {
        return strBuilder.toString();
    }
}
