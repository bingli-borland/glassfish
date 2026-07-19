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


package com.astra.enterprise.admin.rest.composite.resource;

import javax.ws.rs.DELETE;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.QueryParam;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.UriInfo;
import com.astra.enterprise.admin.rest.composite.LegacyCompositeResource;
import com.astra.enterprise.admin.rest.model.BaseModel;

/**
 *
 * @author jdlee
 */
public class DummyResource extends LegacyCompositeResource {
    @GET
    public BaseModel getDummyData(@QueryParam("foo") String foo) {
        return compositeUtil.getModel(BaseModel.class);
    }

    @DELETE
    public Response deleteDummy(@PathParam("name") String name) {
        return Response.ok().build();
    }

    @Override
    public UriInfo getUriInfo() {
        return new DummyUriInfo();
    }
}
