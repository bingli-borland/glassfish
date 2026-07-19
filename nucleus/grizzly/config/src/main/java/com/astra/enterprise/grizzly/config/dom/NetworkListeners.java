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


package com.astra.enterprise.grizzly.config.dom;

import org.jvnet.hk2.config.ConfigBeanProxy;
import org.jvnet.hk2.config.Configured;
import org.jvnet.hk2.config.DuckTyped;
import org.jvnet.hk2.config.Element;
import org.jvnet.hk2.config.types.PropertyBag;

import java.util.List;

/**
 * Contains set of network-listener, which bind protocol to a specific endpoint to listen on
 */
@Configured
public interface NetworkListeners extends ConfigBeanProxy, PropertyBag {
    /**
     * Defines public thread-pool(s), which could be referenced within network-listener element(s)
     */
    @Element
    List<ThreadPool> getThreadPool();

    /**
     * Defines network listeners
     */
    @Element
    List<NetworkListener> getNetworkListener();

    @DuckTyped
    NetworkConfig getParent();
    
    class Duck {
        public static NetworkConfig getParent(NetworkListeners listeners) {
            return listeners.getParent(NetworkConfig.class);
        }

    }
}
