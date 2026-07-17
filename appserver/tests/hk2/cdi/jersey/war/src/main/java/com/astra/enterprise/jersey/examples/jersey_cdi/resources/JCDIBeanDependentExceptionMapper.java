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
import javax.annotation.PostConstruct;

import javax.ws.rs.container.ResourceContext;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.UriInfo;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;

/**
 *
 * @author Paul.Sandoz@Sun.Com
 */
@Provider
@ManagedBean
public class JCDIBeanDependentExceptionMapper implements ExceptionMapper<JDCIBeanDependentException> {

    // TODO: this should be using proxiable injection support
    private @Context javax.inject.Provider<UriInfo> uiFieldInjectProvider;

    // TODO: this should be using proxiable injection support
    private @Context javax.inject.Provider<ResourceContext> rcProvider;

    private UriInfo uiMethodInject;

    @Context
    public void set(UriInfo ui) {
        this.uiMethodInject = ui;
    }

    @PostConstruct
    public void postConstruct() {
        Logger.getLogger(JCDIBeanDependentExceptionMapper.class.getName()).log(Level.INFO,
                "In post construct " + this);

        if (uiFieldInjectProvider.get() == null || uiMethodInject == null || rcProvider.get() == null) {
            throw new IllegalStateException();
        }
    }


    @Override
    public Response toResponse(JDCIBeanDependentException exception) {

        if (uiFieldInjectProvider.get() == null || uiMethodInject == null || rcProvider.get() == null) {
            throw new IllegalStateException();
        }

        return Response.serverError().entity("JDCIBeanDependentException").build();
    }
}
