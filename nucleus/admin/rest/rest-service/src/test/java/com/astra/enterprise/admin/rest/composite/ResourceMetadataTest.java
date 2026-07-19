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


package com.astra.enterprise.admin.rest.composite;

import org.codehaus.jettison.json.JSONException;
import com.astra.enterprise.admin.rest.composite.metadata.RestResourceMetadata;
import com.astra.enterprise.admin.rest.composite.resource.DummiesResource;
import com.astra.enterprise.admin.rest.composite.resource.DummyResource;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 *
 * @author jdlee
 */
public class ResourceMetadataTest  {
    @Test
    public void testMetadata() throws JSONException {
        RestResourceMetadata rrmd = new RestResourceMetadata(new DummiesResource());
        Assert.assertNotNull(rrmd);
        Assert.assertEquals(rrmd.getResourceMethods().size(), 3);
        Assert.assertEquals(rrmd.getSubResources().size(), 1);

        rrmd = new RestResourceMetadata(new DummyResource());
        Assert.assertNotNull(rrmd);
        Assert.assertEquals(rrmd.getResourceMethods().size(), 3);
        Assert.assertEquals(rrmd.getSubResources().size(), 0);
    }
}
