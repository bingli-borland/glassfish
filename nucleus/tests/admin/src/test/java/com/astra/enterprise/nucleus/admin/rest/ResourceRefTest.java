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
import static org.testng.AssertJUnit.*;
import org.testng.annotations.Test;

/**
 *
 * @author jasonlee
 */
public class ResourceRefTest extends RestTestBase {
    private static final String URL_CREATE_INSTANCE = "/domain/create-instance";
    private static final String URL_JDBC_RESOURCE = "/domain/resources/jdbc-resource";
    private static final String URL_RESOURCE_REF = "/domain/servers/server/server/resource-ref";

    @Test(enabled=false)
    public void testCreatingResourceRef() {
        final String instanceName = "instance_" + generateRandomString();
        final String jdbcResourceName = "jdbc_" + generateRandomString();
        Map<String, String> newInstance = new HashMap<String, String>() {{
            put("id", instanceName);
            put("node", "localhost-domain1");
        }};
        Map<String, String> jdbcResource = new HashMap<String, String>() {{
            put("id", jdbcResourceName);
            put("connectionpoolid", "DerbyPool");
            put("target", instanceName);
        }};
        Map<String, String> resourceRef = new HashMap<String, String>() {{
            put("id", jdbcResourceName);
            put("target", "server");
        }};

        try {
            Response response = post(URL_CREATE_INSTANCE, newInstance);
            assertTrue(isSuccess(response));

            response = post(URL_JDBC_RESOURCE, jdbcResource);
            assertTrue(isSuccess(response));

            response = post(URL_RESOURCE_REF, resourceRef);
            assertTrue(isSuccess(response));
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            Response response = delete("/domain/servers/server/" + instanceName + "/resource-ref/" + jdbcResourceName, new HashMap<String, String>() {{
                put("target", instanceName);
            }});
            assertTrue(isSuccess(response));
            response = get("/domain/servers/server/" + instanceName + "/resource-ref/" + jdbcResourceName);
            assertFalse(isSuccess(response));

            response = delete(URL_JDBC_RESOURCE + "/" + jdbcResourceName);
            assertTrue(isSuccess(response));
            response = get(URL_JDBC_RESOURCE + "/" + jdbcResourceName);
            assertFalse(isSuccess(response));

            response = delete("/domain/servers/server/" + instanceName + "/delete-instance");
            assertTrue(isSuccess(response));
            response = get("/domain/servers/server/" + instanceName);
            assertFalse(isSuccess(response));
        }
    }
}
