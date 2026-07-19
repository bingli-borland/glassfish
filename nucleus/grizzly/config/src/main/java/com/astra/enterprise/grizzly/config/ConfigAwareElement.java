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


package com.astra.enterprise.grizzly.config;

import com.astra.enterprise.grizzly.config.dom.NetworkListener;
import org.glassfish.hk2.api.ServiceLocator;
import org.jvnet.hk2.config.ConfigBeanProxy;

/**
 * Grizzly config elements like protocols, filters, which implement this
 * interface, will get correspondent dom configuration element.
 * 
 * @author Alexey Stashok
 */
public interface ConfigAwareElement<E extends ConfigBeanProxy> {
    public void configure(ServiceLocator habitat, NetworkListener networkListener, E configuration);
}
