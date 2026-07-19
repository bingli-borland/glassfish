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


package com.astra.enterprise.admin.amxtest.config;

import com.sun.appserv.management.config.Description;
import com.astra.enterprise.admin.amxtest.AMXTestBase;

import java.util.Set;


/**
 */
public final class DescriptionTest
        extends AMXTestBase {
    public DescriptionTest() {
    }

    public void
    testGetSetDescription() {
        final Set<Description> all = getTestUtil().getAllAMX(Description.class);

        for (final Description d : all) {
            final String description = d.getDescription();

            d.setDescription(description == null ? "test" : description);
        }
    }

}


