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

@Configured
public interface Transports extends ConfigBeanProxy, PropertyBag {
    /**
     * Defines public SelectionKey handler, which could be referenced within transport
     */
    @Element
    List<SelectionKeyHandler> getSelectionKeyHandler();

    /**
     * Defines the transports
     */
    @Element
    List<Transport> getTransport();

    @DuckTyped
    NetworkConfig getParent();
    
    class Duck {
        public static NetworkConfig getParent(Transports transports) {
            return transports.getParent(NetworkConfig.class);
        }

    }
}
