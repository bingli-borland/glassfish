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

import java.util.logging.Level;
import java.util.logging.Logger;

import javax.annotation.ManagedBean;
import javax.annotation.Resource;
import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

import javax.ws.rs.GET;
import javax.ws.rs.Produces;
import javax.ws.rs.Path;
import javax.ws.rs.QueryParam;
import javax.ws.rs.container.ResourceContext;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.UriInfo;

/**
 *
 * @author Paul.Sandoz@Sun.Com
 */
@Path("/jcdibean/dependent/per-request")
@ManagedBean
public class JCDIBeanDependentPerRequestResource {

    private @Resource(name="injectedResource") int injectedResource = 0;

    private @Context UriInfo uiFieldInject;

    private @Context ResourceContext rc;

    private @QueryParam("x") String x;

    private UriInfo uiMethodInject;

    @Context
    public void set(UriInfo ui) {
        this.uiMethodInject = ui;
    }

    @PostConstruct
    public void postConstruct() {
        Logger.getLogger(JCDIBeanDependentPerRequestResource.class.getName()).log(Level.INFO,
                "In post construct " + this +
                "; uiFieldInject: " + uiFieldInject + "; uiMethodInject: " + uiMethodInject);

        if (uiFieldInject == null || uiMethodInject == null || rc == null)
            throw new IllegalStateException();
    }

    @GET
    @Produces("text/plain")
    public String getMessage() {
        Logger.getLogger(JCDIBeanDependentPerRequestResource.class.getName()).log(Level.INFO,
                "In getMessage " + this +
                "; uiFieldInject: " + uiFieldInject + "; uiMethodInject: " + uiMethodInject);

        if (uiFieldInject == null || uiMethodInject == null || rc == null)
            throw new IllegalStateException();

        return x + injectedResource++;
    }

    @PreDestroy
    public void preDestroy() {
        Logger.getLogger(JCDIBeanDependentPerRequestResource.class.getName()).log(Level.INFO, "In pre destroy");
    }
}
