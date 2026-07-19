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
import static org.testng.AssertJUnit.*;
import org.testng.annotations.Test;

/**
 * This class will test that the zero-config effort is handled correctly by the
 * REST layer. Specifically, with zero-config, certain elements, if their values
 * are all the defaults, will not be persisted to domain.xml.  This poses a problem
 * for the REST layer, which walks the Dom tree, as the element requested by the
 * user is now not represented in the tree.  The REST layer, then, must make sure
 * that the request does not die (with an NPE), but, rather, returns the expected
 * data.
 * @author jdlee
 */
public class ZeroConfigTest extends RestTestBase {
    public static final String BASE_SERVER_CONFIG_URL = "/domain/configs/config/server-config";
    /**
     * Currently (6/29/2012), the transaction-service element is missing from
     * server-config out of the box.  This should continue to be the case once
     * zero-config is fully implemented and integrated.
     */
    @Test(enabled=false)
    public void testTransactionService() {
        final Response response = get(BASE_SERVER_CONFIG_URL + "/transaction-service");
        assertTrue(isSuccess(response));
        Map<String, String> entity = getEntityValues(response);
        assertNotNull(entity);
    }
}
