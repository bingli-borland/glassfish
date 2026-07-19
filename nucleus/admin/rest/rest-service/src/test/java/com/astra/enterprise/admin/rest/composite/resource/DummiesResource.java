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

import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.QueryParam;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.UriInfo;
import com.astra.enterprise.admin.rest.composite.LegacyCompositeResource;
import com.astra.enterprise.admin.rest.composite.RestCollection;
import com.astra.enterprise.admin.rest.composite.metadata.HelpText;
import com.astra.enterprise.admin.rest.model.BaseModel;

/**
 *
 * @author jdlee
 */
@Path("dummies")
public class DummiesResource extends LegacyCompositeResource {

    @Override
    public UriInfo getUriInfo() {
        return new DummyUriInfo();
    }

    @GET
    public RestCollection<BaseModel> getDummyDataCollection(
            @QueryParam("type") @HelpText(bundle="com.astra.enterprise.admin.rest.composite.HelpText", key="dummy.type") String type
            ) {
        RestCollection<BaseModel> rc = new RestCollection<BaseModel>();

        return rc;
    }

    @Path("id/{name}")
    public DummyResource getDummyData(@QueryParam("foo") String foo) {
        return getSubResource(DummyResource.class);
    }

    @POST
    public Response createDummy(BaseModel model) {
        return Response.ok().build();
    }
}
