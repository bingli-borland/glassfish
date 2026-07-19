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
@Service(name="com.sun.enterprise.security.ssl.AnLingXinSSLImpl")
@ContractsProvided({AnLingXinSSLImpl.class, SSLImplementation.class})
public class AnLingXinSSLImpl extends SSLImplementation {
    public AnLingXinSSLImpl() {
    }

    public String getImplementationName() {
        return "Glassfish";
    }

    public ServerSocketFactory getServerSocketFactory() {
        return new AnLingXinServerSocketFactory();
    }

    public SSLSupport getSSLSupport(Socket socket) {
        if(socket instanceof SSLSocket) {
            return new AnLingXinSSLSupport((SSLSocket)socket);
        }
        return null;
    }

    public SSLSupport getSSLSupport(SSLEngine ssle) {
        return new AnLingXinSSLSupport(ssle);
    }

}
