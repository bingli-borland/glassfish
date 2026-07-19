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

import com.astra.enterprise.grizzly.config.dom.FileCache;
import com.astra.enterprise.grizzly.config.dom.Http;
import com.astra.enterprise.grizzly.config.dom.NetworkConfig;
import com.astra.enterprise.grizzly.config.dom.NetworkListener;
import com.astra.enterprise.grizzly.config.dom.Protocol;
import static junit.framework.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import org.junit.Before;
import org.junit.Test;
import org.jvnet.hk2.config.ConfigSupport;
import org.jvnet.hk2.config.SingleConfigCode;
import org.jvnet.hk2.config.TransactionFailure;

/**
 * HttpService related tests
 *
 * @author Jerome Dochez
 */
public class HttpServiceTest extends ConfigApiTest {
    public String getFileName() {
        return "DomainTest";
    }

    NetworkListener listener = null;

    @Before
    public void setup() {
        listener = getHabitat().<NetworkConfig>getService(NetworkConfig.class).getNetworkListener("admin-listener");
        assertTrue(listener != null);
    }

    @Test
    public void connectionTest() {
        final String max = listener.findHttpProtocol().getHttp().getMaxConnections();
        logger.fine("Max connections = " + max);
        assertEquals("Should only allow 250 connections.  The default is 256, however.", "250", max);
    }

    @Test
    public void validTransaction() throws TransactionFailure {
        final String max = listener.findHttpProtocol().getHttp().getMaxConnections();

        ConfigSupport.apply(new SingleConfigCode<NetworkListener>() {
            public Object run(NetworkListener okToChange) throws TransactionFailure {
                final Http http = okToChange.createChild(Http.class);
                http.setMaxConnections("100");
                http.setTimeoutSeconds("65");
                http.setFileCache(http.createChild(FileCache.class));
                ConfigSupport.apply(new SingleConfigCode<Protocol>() {
                    @Override
                    public Object run(Protocol param) {
                        param.setHttp(http);
                        return null;
                    }
                }, okToChange.findHttpProtocol());
                return http;
            }
        }, listener);

        ConfigSupport.apply(new SingleConfigCode<Http>() {
            @Override
            public Object run(Http param) {
                param.setMaxConnections(max);
                return null;
            }
        }, listener.findHttpProtocol().getHttp());
        try {
            ConfigSupport.apply(new SingleConfigCode<Http>() {
                public Object run(Http param) throws TransactionFailure {
                    param.setMaxConnections("7");
                    throw new TransactionFailure("Sorry, changed my mind", null);
                }
            }, listener.findHttpProtocol().getHttp());
        } catch (TransactionFailure e) {
            logger.fine("good, got my exception about changing my mind");
        }
    }
}
