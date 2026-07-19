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


package com.sun.enterprise.admin.remote;

import com.astra.enterprise.api.ActionReport;
import com.astra.enterprise.api.admin.ParameterMap;

/**
 *
 * @author martinmares
 */
public class ParamsWithPayload {
    
    private final RestPayloadImpl.Outbound payloadOutbound;
    private final RestPayloadImpl.Inbound payloadInbound;
    private final ActionReport actionReport;
    private final ParameterMap parameters;

    public ParamsWithPayload(RestPayloadImpl.Inbound payloadInbound, ParameterMap parameters, ActionReport actionReport) {
        this.payloadInbound = payloadInbound;
        this.parameters = parameters;
        this.payloadOutbound = null;
        this.actionReport = actionReport;
    }

    public ParamsWithPayload(RestPayloadImpl.Outbound payloadOutbound, ParameterMap parameters) {
        this.payloadOutbound = payloadOutbound;
        this.payloadInbound = null;
        this.parameters = parameters;
        this.actionReport = null;
    }
    
    public ParamsWithPayload(RestPayloadImpl.Outbound payloadOutbound, ActionReport actionReport) {
        this.payloadOutbound = payloadOutbound;
        this.payloadInbound = null;
        this.parameters = null;
        this.actionReport = actionReport;
    }

    public RestPayloadImpl.Outbound getPayloadOutbound() {
        return payloadOutbound;
    }

    public RestPayloadImpl.Inbound getPayloadInbound() {
        return payloadInbound;
    }

    public ParameterMap getParameters() {
        return parameters;
    }

    public ActionReport getActionReport() {
        return actionReport;
    }

    
}
