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


package com.astra.enterprise.jersey.examples.jersey_cdi.resources;

import javax.annotation.ManagedBean;
import javax.ws.rs.GET;
import javax.ws.rs.Produces;
import javax.ws.rs.Path;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.Request;
import javax.ws.rs.core.UriInfo;

/**
 * Shows injection of context objects into the fields of a managed bean.
 *
 * @author robc
 */
@ManagedBean
@Path("/simple")
public class MySimpleResource {

    @GET
    @Produces("text/plain")
    public String get() {
        return "OK " + request.getMethod() + " " + uriInfo.getRequestUri();
    }

    @Context UriInfo uriInfo;
    @Context Request request;
}
