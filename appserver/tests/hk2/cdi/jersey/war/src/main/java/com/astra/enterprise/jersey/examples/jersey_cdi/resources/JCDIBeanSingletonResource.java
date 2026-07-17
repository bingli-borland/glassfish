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

import javax.annotation.Resource;
import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.enterprise.context.ApplicationScoped;

import javax.ws.rs.GET;
import javax.ws.rs.Produces;
import javax.ws.rs.Path;
import javax.ws.rs.container.ResourceContext;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.UriInfo;

/**
 *
 * @author Paul.Sandoz@Sun.Com
 */
@Path("/jcdibean/singleton")
@ApplicationScoped
public class JCDIBeanSingletonResource {

    private @Resource(name="injectedResource") int injectedResource = 0;

    // TODO: this should be using proxiable injection support
    private @Context UriInfo uiFieldInjectProvider;

    // TODO: this should be using proxiable injection support
    private @Context ResourceContext rcProvider;

    private UriInfo uiMethodInject;

    @Context
    public void set(UriInfo ui) {
        this.uiMethodInject = ui;
    }

    @PostConstruct
    public void postConstruct() {
        Logger.getLogger(JCDIBeanSingletonResource.class.getName()).log(Level.INFO,
                "In post construct " + this);

        if (uiFieldInjectProvider == null || uiMethodInject == null || rcProvider == null) {
            throw new IllegalStateException();
        }
    }

    @GET
    @Produces("text/plain")
    public String getMessage() {
        Logger.getLogger(JCDIBeanSingletonResource.class.getName()).log(Level.INFO,
                "In getMessage " + this +
                "; uiFieldInject: " + uiFieldInjectProvider + "; uiMethodInject: " + uiMethodInject);

        if (uiFieldInjectProvider == null || uiMethodInject == null || rcProvider == null) {
            throw new IllegalStateException();
        }

        return Integer.toString(injectedResource++);
    }

    @Path("exception")
    public String getException() {
        throw new JDCIBeanException();
    }

    @PreDestroy
    public void preDestroy() {
        Logger.getLogger(JCDIBeanSingletonResource.class.getName()).log(Level.INFO, "In pre destroy " + this);
    }
}
