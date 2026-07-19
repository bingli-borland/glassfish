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


package com.sun.enterprise.configapi.tests;

import com.astra.enterprise.grizzly.config.dom.NetworkConfig;
import com.astra.enterprise.grizzly.config.dom.NetworkListener;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import org.junit.Before;
import org.junit.Test;

import java.util.List;

/**
 * HttpListener.getEnabled() API test
 *
 * User: Jerome Dochez Date: Feb 21, 2008 Time: 2:06:44 PM
 */
public class EnabledTest extends ConfigApiTest {
    public String getFileName() {
        return "DomainTest";
    }

    List<NetworkListener> listeners = null;

    @Before
    public void setup() {
        NetworkConfig service = getHabitat().getService(NetworkConfig.class);
        assertTrue(service != null);
        listeners = service.getNetworkListeners().getNetworkListener();
    }

    @Test
    public void enabled() {
        for (NetworkListener listener : listeners) {
            logger.fine("Listener " + listener.getName() + " enabled "
                + listener.getEnabled());
            if ("http-listener-2".equals(listener.getName())) {
                assertFalse(new Boolean(listener.getEnabled()));
            } else {
                assertTrue(new Boolean(listener.getEnabled()));
            }
        }
    }
}
