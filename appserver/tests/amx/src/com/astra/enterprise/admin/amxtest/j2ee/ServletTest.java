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


package com.astra.enterprise.admin.amxtest.j2ee;

import com.sun.appserv.management.j2ee.Servlet;
import com.astra.enterprise.admin.amxtest.AMXTestBase;

import java.util.Set;

/**
 Test serialization on the AMX Stats/Statistics classes which travel
 from server to client.
 */
public final class ServletTest
        extends AMXTestBase {
    public ServletTest() {
    }

    public void
    testFindMappings() {
        final Set<Servlet> servlets = getTestUtil().getAllAMX(Servlet.class);

        for (final Servlet servlet : servlets) {
            final String[] mappings = servlet.findMappings();

            servlet.getClassLoadTime();
            servlet.getEngineName();
            servlet.getLoadTime();
            servlet.getModelerType();
        }
    }

}

