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

/**
 * A managed bean that uses (but does not inject) a path parameter.
 *
 * @author robc
 */
@ManagedBean
@Path("echo/{a}")
public class EchoParamResource {

    @GET
    @Produces("text/plain")
    public String get(@PathParam("a") String param) {
        return "ECHO " + param;
    }
}
