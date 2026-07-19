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

import org.jvnet.hk2.config.Attribute;
import org.jvnet.hk2.config.ConfigBeanProxy;
import org.jvnet.hk2.config.Configured;
import org.jvnet.hk2.config.DuckTyped;
import org.jvnet.hk2.config.types.PropertyBag;

/**
 * Describes a protocol finder/recognizer, which is able to recognize whether incoming request
 * belongs to the specific protocol or not. If yes - protocol-finder forwards request processing to a
 * specific protocol.
 */
@Configured
public interface ProtocolFinder extends ConfigBeanProxy, PropertyBag {
    /**
     * Finder name, which could be used as reference
     */
    @Attribute(key = true)
    String getName();

    void setName(String value);

    /**
     * Reference to a protocol, which was defined before.
     */
    @Attribute
    String getProtocol();

    void setProtocol(String value);

    /**
     * Finder logic implementation class
     */
    @Attribute(required = true)
    String getClassname();

    void setClassname(String value);

    @DuckTyped
    Protocol findProtocol();

    @DuckTyped
    PortUnification getParent();

    class Duck {
        public static Protocol findProtocol(ProtocolFinder finder) {
            String name = finder.getProtocol();
            final NetworkConfig networkConfig = finder.getParent().getParent().getParent().getParent();
            return networkConfig.findProtocol(name);
        }

        public static PortUnification getParent(ProtocolFinder finder) {
            return finder.getParent(PortUnification.class);
        }
    }
}
