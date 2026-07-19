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


package com.sun.enterprise.v3.services.impl;

import com.sun.enterprise.config.serverbeans.HttpService;
import com.astra.enterprise.grizzly.config.dom.NetworkListener;
import org.glassfish.grizzly.http.server.util.Mapper;

/**
 * Listener interface for objects, which are interested in handling
 * {@link Mapper} udpdates.
 * 
 * @author Alexey Stashok
 */
public interface MapperUpdateListener {
    void update(HttpService httpService, NetworkListener httpListener, Mapper mapper);
}
