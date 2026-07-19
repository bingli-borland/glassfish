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
import com.astra.enterprise.grizzly.config.dom.Ssl;
import com.astra.enterprise.grizzly.config.GrizzlyConfig;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * User: Jerome Dochez
 * Date: Mar 4, 2008
 * Time: 2:44:59 PM
 */
public class Ssl2EnabledTest extends ConfigApiTest {
    public String getFileName() {
        return "DomainTest";
    }

    NetworkConfig config = null;

    @Before
    public void setup() {
        config = getHabitat().getService(NetworkConfig.class);
        assertTrue(config !=null);

    }

    @Test
    public void sslEnabledTest() {
        for (final NetworkListener listener : config.getNetworkListeners()
            .getNetworkListener()) {
            Ssl ssl = listener.findHttpProtocol().getSsl();
            if (ssl!=null) {
                try {
                    logger.fine("SSL2 ENABLED = " + ssl.getSsl2Enabled());
                    assertFalse(Boolean.parseBoolean(ssl.getSsl2Enabled()));
                    assertFalse(Boolean.parseBoolean(ssl.getSsl3Enabled()));
                } catch(Exception e) {
                     e.printStackTrace();
                }
            }
        }
    }
}
