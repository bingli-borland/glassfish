/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package com.astra.enterprise.admin.amxtest.config;

import com.sun.appserv.management.config.Enabled;
import com.astra.enterprise.admin.amxtest.AMXTestBase;

import java.util.Set;

/**
 */
public final class EnabledTest
        extends AMXTestBase {
    public EnabledTest() {
    }

    public void
    testGetSetEnabled() {
        final Set<Enabled> all = getTestUtil().getAllAMX(Enabled.class);

        for (final Enabled e : all) {
            final String value = e.getEnabled();
            
            e.setEnabled( value );
        }
    }

}


