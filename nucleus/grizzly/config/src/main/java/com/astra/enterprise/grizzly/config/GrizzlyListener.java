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


package com.astra.enterprise.grizzly.config;

import java.beans.PropertyChangeEvent;
import java.io.IOException;
import java.net.InetAddress;

import com.astra.enterprise.grizzly.config.dom.NetworkListener;
import org.glassfish.hk2.api.ServiceLocator;

/**
 * <p>The GrizzlyServiceListener is responsible of mapping incoming requests to the proper Container or Grizzly
 * extensions. Registered Containers can be notified by Grizzly using three mode:</p>
 *
 * <ul> <li>At the transport level: Containers can be notified when TCP, TLS or UDP requests are mapped to them.</li>
 * <li>At the protocol level: Containers can be notified when protocols (ex: SIP, HTTP) requests are mapped to
 * them.</li> </li>At the requests level: Containers can be notified when specific patterns requests are mapped to
 * them.</li> <ul>
 *
 * @author Jeanfrancois Arcand
 * @author Justin Lee
 */
@SuppressWarnings("UnusedDeclaration")
public interface GrizzlyListener {
    
    void start() throws IOException;

    void stop() throws IOException;

    void destroy();

    String getName();
    
    InetAddress getAddress();

    int getPort();

    /*
     * Configures the given grizzlyListener.
     *
     * @param networkListener The NetworkListener to configure
     */
    void configure(ServiceLocator habitat, NetworkListener networkListener) throws IOException;

    void processDynamicConfigurationChange(ServiceLocator habitat, PropertyChangeEvent[] events);

    <T> T getAdapter(Class<T> adapterClass);
}
