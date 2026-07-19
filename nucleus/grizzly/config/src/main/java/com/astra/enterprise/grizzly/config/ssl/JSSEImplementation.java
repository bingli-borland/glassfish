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


package com.astra.enterprise.grizzly.config.ssl;

import java.net.Socket;
import javax.net.ssl.SSLEngine;

import org.glassfish.grizzly.ssl.SSLSupport;

/**
 * JSSEImplementation:
 *
 * Concrete implementation class for JSSE
 *
 * @author EKR
 */
public class JSSEImplementation extends SSLImplementation {
    static final String JSSE14Factory = "com.astra.enterprise.grizzly.config.ssl.JSSE14Factory";
    static final String SSLSocketClass = "javax.net.ssl.SSLSocket";
    private JSSEFactory factory;

    public JSSEImplementation() throws ClassNotFoundException {
        // Check to see if JSSE is floating around somewhere
        Class.forName(SSLSocketClass);
        try {
            Class factcl = Class.forName(JSSE14Factory);
            factory = (JSSEFactory) factcl.newInstance();
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

    @Override
    public String getImplementationName() {
        return "JSSE";
    }

    @Override
    public ServerSocketFactory getServerSocketFactory() {
        return factory.getSocketFactory();
    }

    @Override
    public SSLSupport getSSLSupport(Socket s) {
        return factory.getSSLSupport(s);
    }
    // START SJSAS 6439313

    @Override
    public SSLSupport getSSLSupport(SSLEngine sslEngine) {
        return factory.getSSLSupport(sslEngine);
    }
    // END SJSAS 6439313    
}
