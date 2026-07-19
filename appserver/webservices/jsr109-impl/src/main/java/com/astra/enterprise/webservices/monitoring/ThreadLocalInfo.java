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


package com.astra.enterprise.webservices.monitoring;

import com.astra.enterprise.webservices.monitoring.MessageTraceImpl;

import javax.servlet.http.HttpServletRequest;

/**
 * This class encapsulates all information contained in the thread local
 * for servlet invocations to trace the messages.
 *
 * @author Jerome Dochez
 */
public class ThreadLocalInfo {
    
    final private String messageId;
    final private HttpServletRequest request;
    private MessageTraceImpl requestMessageTrace;
    
    /** Creates a new instance of ServletThreadLocalConfiguration */
    public ThreadLocalInfo(String messageId, HttpServletRequest request) {
        this.messageId = messageId;
        this.request = request;
    }
    
    public String getMessageId() {
        return messageId;
    }
    
    public HttpServletRequest getRequest() {
        return request;
    }
    
    public void setRequestMessageTrace(MessageTraceImpl trace) {
        requestMessageTrace = trace;
    }
    
    public MessageTraceImpl getRequestMessageTrace() {
        return requestMessageTrace;
    }
    
    
}
