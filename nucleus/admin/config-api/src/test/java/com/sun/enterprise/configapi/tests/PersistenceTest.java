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

import com.astra.enterprise.grizzly.config.dom.NetworkListeners;
import com.astra.enterprise.grizzly.config.dom.Transport;
import org.jvnet.hk2.config.ConfigSupport;
import org.jvnet.hk2.config.SingleConfigCode;
import org.jvnet.hk2.config.TransactionFailure;

/**
 * Test the persistence to a file...
 */
public class PersistenceTest extends ConfigPersistence {

    public String getFileName() {
        return "DomainTest";
    }
    
    public void doTest() throws TransactionFailure {
        NetworkListeners service = getHabitat().getService(NetworkListeners.class);
        // now do a transaction

        ConfigSupport.apply(new SingleConfigCode<Transport>() {
            public Object run(Transport param) {
                param.setAcceptorThreads("8989");
                return null;
            }
        }, service.getNetworkListener().get(0).findTransport());
        //To change body of implemented methods use File | Settings | File Templates.
    }

    public boolean assertResult(String s) {
        return s.contains("acceptor-threads=\"8989\"");
    }
}
