/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package com.astra.enterprise.webservices.monitoring;

/**
 *
 * @author lukas
 */
final class MessageListenerImpl implements MessageListener {

    private MessageTrace request = null;
    private MessageTrace respose = null;

    @Override
    public void invocationProcessed(MessageTrace request, MessageTrace response) {
        this.request = request;
        this.respose = response;
    }

    MessageTrace getRequest() {
        return request;
    }

    MessageTrace getRespose() {
        return respose;
    }

}
