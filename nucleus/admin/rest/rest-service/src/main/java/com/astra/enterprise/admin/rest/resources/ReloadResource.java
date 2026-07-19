/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * bing.li                            2026-07-17                              Initial version
 *
 */


package com.astra.enterprise.admin.rest.resources;

import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.core.Context;
import com.astra.enterprise.admin.rest.adapter.Reloader;
import com.astra.enterprise.internal.api.ServerContext;
import org.glassfish.jersey.server.ResourceConfig;

/**
 *
 * @author ludo
 */
@Path("reload")
public class ReloadResource {

    @POST
    public void reload(@Context Reloader r, @Context ResourceConfig rc ,  @Context ServerContext sc) {
        ClassLoader originalContextClassLoader = Thread.currentThread().getContextClassLoader();
        try {
            ClassLoader apiClassLoader = sc.getCommonClassLoader();
            Thread.currentThread().setContextClassLoader(apiClassLoader);
            rc.getClasses().add(com.astra.enterprise.admin.rest.resources.StaticResource.class);
            r.reload();
        } finally {
            Thread.currentThread().setContextClassLoader(originalContextClassLoader);
        }
    }
}
