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

import com.sun.appserv.management.base.Util;
import com.sun.appserv.management.config.ResourceConfig;
import com.sun.appserv.management.config.StandaloneServerConfig;
import com.sun.appserv.management.util.misc.ExceptionUtil;

/**
 */
public abstract class ResourceConfigTestBase
        extends ConfigMgrTestBase {
    protected ResourceConfigTestBase() {
        super();

        StandaloneServerConfigTest.ensureDefaultInstance(getDomainRoot());
    }

    protected void
    addReference(final ResourceConfig rc) {
        final StandaloneServerConfig server =
                StandaloneServerConfigTest.ensureDefaultInstance(getDomainRoot());
        assert server != null;

        if (server.getResourceRefConfigMap().get(rc.getName()) != null) {
            warning("ResourceRefConfig already exists for: " + rc.getName());
        } else {
            try {
                server.createResourceRefConfig(rc.getName(), false);
            }
            catch (Exception e) {
                final Throwable rootCause = ExceptionUtil.getRootCause(e);

                warning("Couldn't add RefConfig to: " + Util.getObjectName(rc));
            }
        }

        assert server.getResourceRefConfigMap().get(rc.getName()) != null;
    }


}


