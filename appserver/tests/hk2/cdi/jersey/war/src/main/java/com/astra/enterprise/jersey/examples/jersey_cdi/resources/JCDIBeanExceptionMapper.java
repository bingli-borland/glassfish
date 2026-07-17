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

import javax.annotation.PostConstruct;
import javax.enterprise.context.ApplicationScoped;

import javax.ws.rs.container.ResourceContext;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.UriInfo;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;

/**
 *
 * @author paulsandoz
 */
@Provider
@ApplicationScoped
public class JCDIBeanExceptionMapper implements ExceptionMapper<JDCIBeanException> {

    private @Context UriInfo uiFieldInject;

    private @Context ResourceContext rc;

    private UriInfo uiMethodInject;

    @Context
    public void set(UriInfo ui) {
        this.uiMethodInject = ui;
    }

    @PostConstruct
    public void postConstruct() {
        Logger.getLogger(JCDIBeanExceptionMapper.class.getName()).log(Level.INFO,
                "In post construct " + this);

        if (uiFieldInject == null || uiMethodInject == null || rc == null)
            throw new IllegalStateException();
    }

    public Response toResponse(JDCIBeanException exception) {
        if (uiFieldInject == null || uiMethodInject == null || rc == null)
            throw new IllegalStateException();

        return Response.serverError().entity("JDCIBeanException").build();
    }

}
