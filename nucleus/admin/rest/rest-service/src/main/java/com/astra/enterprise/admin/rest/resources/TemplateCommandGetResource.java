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


package com.astra.enterprise.admin.rest.resources;


import com.astra.enterprise.api.admin.ParameterMap;

import javax.ws.rs.GET;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import com.astra.enterprise.admin.rest.Constants;
import com.astra.enterprise.admin.rest.results.ActionReportResult;

import org.glassfish.jersey.media.sse.SseFeature;

/**
 *
 * @author ludovic champenois ludo@dev.java.net
 * Code moved from generated classes to here. Gen code inherits from this template class
 * that contains the logic for mapped commands RS Resources
 *
 */
public class TemplateCommandGetResource extends TemplateExecCommand {

    public TemplateCommandGetResource(String resourceName, String commandName, String commandMethod, boolean b) {
        super(resourceName, commandName, commandMethod, "GET", commandName, b);
    }

    @GET
    @Produces({
        "text/html",
        MediaType.APPLICATION_JSON+";qs=0.5",
        MediaType.APPLICATION_XML+";qs=0.5",
        MediaType.APPLICATION_FORM_URLENCODED+";qs=0.5"})
    public Response processGetLegacyFormat() {
        return executeCommandLegacyFormat(prepareParameters());
    }

    @GET
    @Produces(Constants.MEDIA_TYPE_JSON+";qs=0.5")
    public CommandResult processGet() {
        return executeCommand(prepareParameters());
    }

    @GET
    @Produces(SseFeature.SERVER_SENT_EVENTS+";qs=0.5")
    public Response processSseGet() {
        return executeCommandAsSse(prepareParameters());
    }

    private ParameterMap prepareParameters() {
        ParameterMap data = new ParameterMap();
        processCommandParams(data);
        addQueryString(uriInfo.getQueryParameters(), data);
        purgeEmptyEntries(data);
        adjustParameters(data);
        return data;
    }
}
