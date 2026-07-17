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

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Provider;
import javax.ws.rs.POST;
import javax.ws.rs.Path;

/**
 *
 * @author Paul.Sandoz@Oracle.Com
 */
@RequestScoped
@Path("/form")
public class FormResource {

    // Delay instantiation until required by POST method
    // as form parameters will not make sense if other HTTP methods are
    // also declared
    @Inject Provider<FormBean> pfb;

    // Ideally we need to support @Inject on resource/sub-resource and
    // sub-resource locator methods
    @POST
    public String post() {
        FormBean fb = pfb.get();
        return fb.getX().add(fb.getY()).toString();
    }
}
