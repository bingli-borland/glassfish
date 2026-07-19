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

/**
 * Contains complete Grizzly configuration.
 */
@Configured
public interface NetworkConfig extends ConfigBeanProxy, PropertyBag {
    /**
     * Describes low level transports configuration.  Like tcp, udp, ssl
     * transports configuration
     */
    @Element(required = true)
    Transports getTransports();

    void setTransports(Transports value);

    /**
     * Describes higher level protocols like: http, https, iiop
     */
    @Element(required = true)
    Protocols getProtocols();

    void setProtocols(Protocols value);

    /**
     * Binds protocols with lower level transports
     */
    @Element(required = true)
    NetworkListeners getNetworkListeners();

    void setNetworkListeners(NetworkListeners value);

    @DuckTyped
    NetworkListener getNetworkListener(String name);

    @DuckTyped
    Protocol findProtocol(String name);

    class Duck {
        public static Protocol findProtocol(NetworkConfig config, String name) {
            for (final Protocol protocol : config.getProtocols().getProtocol()) {
                if (protocol.getName().equals(name)) {
                    return protocol;
                }
            }
            return null;
        }

        public static NetworkListener getNetworkListener(NetworkConfig config, String name) {
            if (name != null) {
                for (final NetworkListener listener : config.getNetworkListeners().getNetworkListener()) {
                    if (listener.getName().equals(name)) {
                        return listener;
                    }
                }
            }
            return null;
        }
    }
}
