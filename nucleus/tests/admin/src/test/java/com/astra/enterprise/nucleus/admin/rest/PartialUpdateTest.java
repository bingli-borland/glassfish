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
import static org.testng.AssertJUnit.*;
import org.testng.annotations.Test;

/**
 *
 * @author jasonlee
 */
public class PartialUpdateTest extends RestTestBase {
    @Test(enabled=false)
    // TODO: rework this to use something nucleus-friendly
    public void testPartialUpdate() {
        final String endpoint = JdbcTest.BASE_JDBC_CONNECTION_POOL_URL + "/DerbyPool";
        final String newDesc = generateRandomString();
        Map<String, String> origAttrs = getEntityValues(get(endpoint));
        Map<String, String> newAttrs = new HashMap<String, String>() {{
            put ("description", newDesc);
        }};
        post(endpoint, newAttrs);
        Map<String, String> updatedAttrs = getEntityValues(get(endpoint));
        assertEquals(newDesc, updatedAttrs.get("description"));
        assertEquals(origAttrs.get("driverClassname"), updatedAttrs.get("driverClassname"));
        assertEquals(origAttrs.get("resType"), updatedAttrs.get("resType"));
        assertEquals(origAttrs.get("validationClassname"), updatedAttrs.get("validationClassname"));
        assertEquals(origAttrs.get("datasourceClassname"), updatedAttrs.get("datasourceClassname"));
        assertEquals(origAttrs.get("name"), updatedAttrs.get("name"));
        assertEquals(origAttrs.get("transactionIsolationLevel"), updatedAttrs.get("transactionIsolationLevel"));
        assertEquals(origAttrs.get("initSql"), updatedAttrs.get("initSql"));
        assertEquals(origAttrs.get("sqlTraceListeners"), updatedAttrs.get("sqlTraceListeners"));
        assertEquals(origAttrs.get("validationTableName"), updatedAttrs.get("validationTableName"));
        assertEquals(origAttrs.get("resType"), updatedAttrs.get("resType"));
    }
}
