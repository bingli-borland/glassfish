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


package com.astra.enterprise.admin.amxtest.ext.update;

import com.astra.enterprise.admin.amxtest.AMXTestBase;
import com.astra.enterprise.admin.amxtest.Capabilities;

/**
 */
public final class UpdateStatusTest
        extends AMXTestBase {

    public UpdateStatusTest() {
    }

    public static Capabilities
    getCapabilities() {
        return getOfflineCapableCapabilities(false);
    }

    public void testUpdateStatus() {
        assert (getDomainRoot().getUpdateStatus() != null);
    }

    public void testGetNumModules() {
        int m = 0;

        m = getDomainRoot().getUpdateStatus().getNumModules();
        System.out.println("No of modules found " + m);
    }

}
