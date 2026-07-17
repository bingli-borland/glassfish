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

import java.util.List;
import java.util.Set;

import javax.annotation.ManagedBean;

import javax.ws.rs.DefaultValue;
import javax.ws.rs.Encoded;
import javax.ws.rs.GET;
import javax.ws.rs.Produces;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.QueryParam;

/**
 * Shows injection of path and query parameters into the fields of a managed bean.
 *
 * @author robc
 */
@ManagedBean
@Path("echofield/{b}")
public class EchoParamFieldResource {

    @GET
    @Produces("text/plain")
    public String get(@QueryParam("a") String a) {
        return "ECHO " + a + " " + b;
    }

    @PathParam("b") String b;
    @QueryParam("a") String a;
    @PathParam("b") Set<String> bs;
    @PathParam("b") List<String> bl;
    @PathParam("b") @Encoded String be;
    @QueryParam("a") Set<String> as;
    @QueryParam("a") @Encoded String ae;
    @QueryParam("a") @DefaultValue("boo") String ad;
    @QueryParam("c") @DefaultValue("boo") String c;
}
