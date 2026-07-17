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
import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.ws.rs.GET;
import javax.ws.rs.Produces;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;

/**
 * Shows constructor injection of a path parameter in a managed bean.
 *
 * @author robc
 */
@ManagedBean
@RequestScoped
@Path("echoconstructor/{a}")
public class EchoParamConstructorResource {

    public EchoParamConstructorResource() {}

    @Inject
    public EchoParamConstructorResource(@PathParam("a") String a) {
        this.a = a;
    }

    @GET
    @Produces("text/plain")
    public String get() {
        return "ECHO " + a;
    }

    String a;
}
