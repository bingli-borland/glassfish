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

import org.jvnet.hk2.annotations.Contract;

/**
 * Defines the builder for an embdded container. This is mostly a
 * tag interface that will be implemented by the embedded container
 * main configuration element (like http-service for web, network-listener
 * for grizzly)
 *
 * @author Jerome Dochez
 */
@Contract
public interface ContainerBuilder<T extends EmbeddedContainer> {

    /**
     * Default sets of container that can be built.
     * Other containers can be added not using one of this predefined types.
     */
    public enum Type {
        /**
         * ejb container type
         */
        ejb,
        /**
         * web container type
         */
        web,
        /**
         * jruby container type
         */
        jruby,
        /**
         * persistence container type 
         */
        jpa,
        /**
         * webservices container type
         */
        webservices,
        /**
         * all installed containers
         */
        all }
    
    /**
     * Creates a embedded container
     *
     * @param server the embedded server in which the container resides.
     * @return the embedded container instance
     */
    T create(Server server);
}
