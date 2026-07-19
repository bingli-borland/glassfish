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

import com.sun.appserv.management.base.Container;
import com.sun.appserv.management.base.Util;
import com.sun.appserv.management.base.XTypes;
import com.sun.appserv.management.config.AMXConfig;
import com.sun.appserv.management.config.HTTPAccessLogConfig;
import com.sun.appserv.management.config.HTTPServiceConfig;
import com.sun.appserv.management.config.VirtualServerConfig;
import com.sun.appserv.management.config.VirtualServerConfigKeys;
import com.sun.appserv.management.util.misc.MapUtil;

import java.util.HashMap;
import java.util.Map;

/**
 */
public final class VirtualServerConfigTest
        extends ConfigMgrTestBase {
    static final String HOSTS = "localhost";

    public VirtualServerConfigTest() {
    }

    protected Container
    getProgenyContainer() {
        return getHTTPService();
    }

    protected String
    getProgenyJ2EEType() {
        return XTypes.VIRTUAL_SERVER_CONFIG;
    }


    protected void
    removeProgeny(final String name) {
        getHTTPService().removeVirtualServerConfig(name);
    }

    protected final VirtualServerConfig
    create(String name) {
        return (VirtualServerConfig) createProgeny(name, null);
    }

    private Map<String, String>
    getOptional() {
        final Map<String, String> m = new HashMap<String, String>();
        m.put(VirtualServerConfigKeys.STATE_KEY, VirtualServerConfigKeys.STATE_DISABLED);
        m.put(VirtualServerConfigKeys.DOC_ROOT_PROPERTY_KEY, "/");
        m.put(VirtualServerConfigKeys.ACCESS_LOG_PROPERTY_KEY, "/");

        return m;
    }

    protected final AMXConfig
    createProgeny(
            final String name,
            final Map<String, String> extra) {
        final Map<String, String> allOptions = MapUtil.newMap(extra, getOptional());

        return (getHTTPService().createVirtualServerConfig(name, "localhost", allOptions));
    }

    protected final HTTPServiceConfig
    getHTTPService() {
        return getConfigConfig().getHTTPServiceConfig();
    }

    public void
    testCreateHTTPAccessLog()
            throws Exception {
        if (!checkNotOffline("testCreateRemove")) {
            return;
        }

        final String NAME = "VirtualServerConfigMgrTest-testCreateHTTPAccessLog";
        try {
            removeEx(NAME);
            final VirtualServerConfig newVS =
                    (VirtualServerConfig) createProgeny(NAME, null);
            assert newVS != null;
            //trace( "newVS.getState: " + newVS.getState() );
            // assert newVS.getState().equals("disabled");

            assert (newVS.getHTTPAccessLogConfig() == null);

            final HTTPAccessLogConfig accessLog =
                    newVS.createHTTPAccessLogConfig("false", "${com.sun.aas.instanceRoot}/logs/access", null);
            assert (accessLog != null);
            assert (Util.getObjectName(accessLog).equals(Util.getObjectName(newVS.getHTTPAccessLogConfig())));

            newVS.removeHTTPAccessLogConfig();
        }
        finally {
            remove(NAME);
        }
    }
}


