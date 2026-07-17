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


package com.sun.enterprise.security.ssl;

import java.net.Socket;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLSocket;
import com.astra.enterprise.grizzly.config.ssl.SSLImplementation;
import com.astra.enterprise.grizzly.config.ssl.ServerSocketFactory;
import org.glassfish.grizzly.ssl.SSLSupport;
import org.jvnet.hk2.annotations.ContractsProvided;
import org.jvnet.hk2.annotations.Service;

/**
 *
 * @author Sudarsan Sridhar
 */
@Service(name="com.sun.enterprise.security.ssl.GlassfishSSLImpl")
@ContractsProvided({GlassfishSSLImpl.class, SSLImplementation.class})
public class GlassfishSSLImpl extends SSLImplementation {
    public GlassfishSSLImpl() {
    }

    public String getImplementationName() {
        return "Glassfish";
    }

    public ServerSocketFactory getServerSocketFactory() {
        return new GlassfishServerSocketFactory();
    }

    public SSLSupport getSSLSupport(Socket socket) {
        if(socket instanceof SSLSocket) {
            return new GlassfishSSLSupport((SSLSocket)socket);
        }
        return null;
    }

    public SSLSupport getSSLSupport(SSLEngine ssle) {
        return new GlassfishSSLSupport(ssle);
    }

}
