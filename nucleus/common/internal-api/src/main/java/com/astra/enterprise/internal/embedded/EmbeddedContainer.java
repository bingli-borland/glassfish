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


package com.astra.enterprise.internal.embedded;

import com.astra.enterprise.api.container.Sniffer;
import org.jvnet.hk2.annotations.Contract;

import java.util.List;

/**
 * Embedded container definition, although most containers will be bound
 * to a {@link Port} instance, it's not automatic, for instance JPA and
 * other non network based containers might not.
 *
 * @author Jerome Dochez
 */
@Contract
public interface EmbeddedContainer {

    /**
     * Binds a port using a specific protocol to this container.
     * @param port the port instance to bind
     * @param protocol the protocol the port should be used for, can
     * be null and the container can use the port for any protocol(s)
     * it needs to.
     */
    public void bind(Port port, String protocol);

    /**
     * Returns the list of sniffers associated with this container.
     *
     * @return a list of sniffers that will be used when application are
     * deployed to the embedded server.
     */
    public List<Sniffer> getSniffers();

    /**
     * Starts the embedded container instance
     *
     * @throws LifecycleException if the container cannot started
     */
    public void start() throws LifecycleException;

    /**
     * Stops the embedded container instance
     * 
     * @throws LifecycleException if the container cannot be stopped
     */
    public void stop() throws LifecycleException;

}
