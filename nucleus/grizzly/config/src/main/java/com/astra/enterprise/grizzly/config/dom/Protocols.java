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
 * Contains the description of higher level protocols like: http, https, iiop, etc.
 */
@Configured
public interface Protocols extends ConfigBeanProxy, PropertyBag {
    /**
     * List of Protocol implementations
     */
    @Element
    List<Protocol> getProtocol();

    @DuckTyped
    Protocol findProtocol(String name);

    @DuckTyped
    NetworkConfig getParent();
    
    class Duck {
        public static Protocol findProtocol(Protocols protocols, String name) {
            for (Protocol protocol : protocols.getProtocol()) {
                if (protocol.getName().equals(name)) {
                    return protocol;
                }
            }

            return null;
        }

        public static NetworkConfig getParent(Protocols protocols) {
            return protocols.getParent(NetworkConfig.class);
        }

    }
}
