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

import java.util.HashMap;
import java.util.Map;
import javax.ws.rs.core.Response;
import org.testng.annotations.Test;

/**
 *
 * @author jasonlee
 */
public class ExternalResourceTest extends RestTestBase {
    protected static final String URL_EXTERNAL_RESOURCE = "/domain/resources/external-jndi-resource";
    @Test(enabled=false)
    public void createAndDeleteExternalResource() {
        final String resourceName = "resource_" + generateRandomString();
        final String jndiName = "jndi/"+resourceName;
        Map<String, String> newResource = new HashMap<String, String>() {{
            put("id", resourceName);
            put("jndilookupname", jndiName);
            put("factoryClass", "com.astra.enterprise.resources.custom.factory.PrimitivesAndStringFactory");
            put("restype", "java.lang.Double");
        }};
        Response response = post (URL_EXTERNAL_RESOURCE, newResource);
        checkStatusForSuccess(response);

        response = get(URL_EXTERNAL_RESOURCE + "/" + resourceName);
        checkStatusForSuccess(response);

        response = delete(URL_EXTERNAL_RESOURCE + "/" + resourceName);
        checkStatusForSuccess(response);
    }
}
