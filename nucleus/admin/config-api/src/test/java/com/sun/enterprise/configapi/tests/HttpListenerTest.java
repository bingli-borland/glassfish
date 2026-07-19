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

import com.astra.enterprise.grizzly.config.dom.NetworkListener;
import com.astra.enterprise.grizzly.config.dom.NetworkListeners;
import com.astra.enterprise.grizzly.config.dom.Transport;
import static org.junit.Assert.assertTrue;
import org.junit.Before;
import org.junit.Test;
import org.jvnet.hk2.config.ConfigSupport;
import org.jvnet.hk2.config.SingleConfigCode;
import org.jvnet.hk2.config.TransactionFailure;

/**
 * HttpListener related tests
 *
 * @author Jerome Dochez
 */
public class HttpListenerTest extends ConfigApiTest {


    public String getFileName() {
        return "DomainTest";
    }

    NetworkListener listener = null;

    @Before
    public void setup() {
        NetworkListeners service = getHabitat().getService(NetworkListeners.class);
        assertTrue(service!=null);
        for (NetworkListener item : service.getNetworkListener()) {
            if ("http-listener-1".equals(item.getName())) {
                listener= item;
                break;
            }
        }

        logger.fine("listener = " + listener);
        assertTrue(listener!=null);                 

    }
    
    @Test
    public void portTest() {
        logger.fine("port = " + listener.getPort());
        assertTrue("8080".equals(listener.getPort()));
    }

    @Test
    public void validTransaction() throws TransactionFailure {
        
        ConfigSupport.apply(new SingleConfigCode<Transport>() {
            public Object run(Transport okToChange) {
                okToChange.setAcceptorThreads("2");
                logger.fine("ID inside the transaction is " + okToChange.getName());
                return null;
            }
        }, listener.findTransport());
        logger.fine("ID outside the transaction is " + listener.getName());
        assertTrue("2".equals(listener.findTransport().getAcceptorThreads()));
    }    
}
