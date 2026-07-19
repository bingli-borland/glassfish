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
 * Factory interface to construct components based on the JSSE version in use.
 *
 * @author Bill Barker
 */
interface JSSEFactory {
    /**
     * Returns the ServerSocketFactory to use.
     */
    ServerSocketFactory getSocketFactory();

    /**
     * returns the SSLSupport attached to this socket.
     */
    SSLSupport getSSLSupport(Socket socket);

    /**
     * returns the SSLSupport attached to this SSLEngine.
     */
    SSLSupport getSSLSupport(SSLEngine sslEngine);
}
