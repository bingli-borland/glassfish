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
import org.jvnet.hk2.config.Element;
import org.jvnet.hk2.config.types.PropertyBag;

import javax.validation.constraints.Pattern;
import java.util.List;

/**
 * Defines the type of protocol chain and describes protocol filters, which will participate in request processing
 */
@Configured
public interface ProtocolChain extends ConfigBeanProxy, PropertyBag {
    String TYPE = "STATELESS";
    String TYPE_PATTERN = "STATELESS|STATEFUL";

    /**
     * Protocol chain instance handler implementation class
     */
    @Attribute
    String getClassname();

    void setClassname(String value);

    /**
     * Protocol chain type. Could be STATEFUL or STATELESS
     */
    @Attribute(defaultValue = TYPE)
    @Pattern(regexp = TYPE_PATTERN)
    String getType();

    void setType(String value);

    /**
     * Defines protocol filter sequence, which will process a request.
     */
    @Element
    List<ProtocolFilter> getProtocolFilter();

    void setProtocolFilter(List<ProtocolFilter> list);

    @DuckTyped
    Protocol getParent();

    class Duck {
        public static Protocol getParent(ProtocolChain chain) {
            return chain.getParent(Protocol.class);
        }
    }
}
