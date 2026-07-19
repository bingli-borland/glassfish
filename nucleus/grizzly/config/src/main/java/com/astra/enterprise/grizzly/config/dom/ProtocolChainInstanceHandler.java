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
import org.jvnet.hk2.config.Element;
import org.jvnet.hk2.config.types.PropertyBag;

/**
 * Defines protocol chain instantiation and releasing logic
 */
@Configured
public interface ProtocolChainInstanceHandler extends ConfigBeanProxy, PropertyBag {

    /**
     * Protocol chain instance handler implementation class
     */
    @Attribute
    String getClassname();

    void setClassname(String value);

    /**
     * Defines protocol chain configuration
     */
    @Element
    ProtocolChain getProtocolChain();

    void setProtocolChain(ProtocolChain value);
}
