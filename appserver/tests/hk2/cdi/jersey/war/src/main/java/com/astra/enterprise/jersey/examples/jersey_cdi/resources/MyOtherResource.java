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
import javax.ws.rs.PathParam;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.Request;
import javax.ws.rs.core.UriInfo;

/**
 * Shows injection of context objects and path parameters into the fields of a managed bean.
 *
 * @author robc
 */
@ManagedBean
@Path("/other/{c}/{d}")
public class MyOtherResource {

    @GET
    @Produces("text/plain")
    public String get() {
        return "OTHER " + c + " " + d;
    }

    @Context UriInfo uriInfo;
    @Context Request request;

    @PathParam("c") String c;
    @PathParam("d") String d;

}
