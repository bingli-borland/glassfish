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


package com.astra.enterprise.nucleus.admin.rest;

import java.util.Map;
import javax.ws.rs.core.Response;
import com.astra.enterprise.admin.rest.client.utils.MarshallingUtils;
import static org.testng.AssertJUnit.*;
import org.testng.annotations.Test;

/**
 *
 * @author jasonlee
 */
public class MetadataTest extends RestTestBase {
    protected static final String URL_CONFIG = "/domain/configs/config.json";
    protected static final String URL_UPTIMECOMMAND = "/domain/uptime.json";
    
    @Test
    public void configParameterTest() {
        Response response = options(URL_CONFIG);
        assertTrue(isSuccess(response));
        // Really dumb test.  Should be good enough for now

        Map extraProperties = MarshallingUtils.buildMapFromDocument(response.readEntity(String.class));
        assertNotNull(extraProperties);

        // Another dumb test to make sure that "name" shows up on the HTML page
        response = getClient().target(getAddress(URL_CONFIG)).request().get(Response.class);
        assertTrue(response.readEntity(String.class).contains("extraProperties"));
    }
    
    @Test
    public void UpTimeMetadaDataTest() {
        Response response = options(URL_UPTIMECOMMAND);
        assertTrue(isSuccess(response));

        Map extraProperties = MarshallingUtils.buildMapFromDocument(response.readEntity(String.class));
        assertNotNull(extraProperties);

        // Another dumb test to make sure that "extraProperties" shows up on the HTML page
        response = getClient().target(getAddress(URL_UPTIMECOMMAND)).request().get(Response.class);
        String resp = response.readEntity(String.class);
        assertTrue(resp.contains("extraProperties"));
        // test to see if we get the milliseconds parameter description which is an
        //optional param metadata for the uptime command
        assertTrue(resp.contains("milliseconds"));
        assertTrue(resp.contains("GET"));
    }
}
