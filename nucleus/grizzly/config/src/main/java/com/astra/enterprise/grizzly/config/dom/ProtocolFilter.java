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
 * Defines single protocol filter in a sequence
 */
@Configured
public interface ProtocolFilter extends ConfigBeanProxy, PropertyBag {
    /**
     * Protocol filter name, which could be used as reference
     */
    @Attribute(key = true)
    String getName();

    void setName(String value);

    /**
     * Protocol filter implementation class
     */
    @Attribute(required = true)
    String getClassname();

    void setClassname(String value);

    @DuckTyped
    Protocol findProtocol();

    @DuckTyped
    ProtocolChain getParent();

    class Duck {
        public static Protocol findProtocol(ProtocolFilter filter) {
            return filter.getParent().getParent();
        }

        public static ProtocolChain getParent(ProtocolFilter filter) {
            return filter.getParent(ProtocolChain.class);
        }
    }
}
