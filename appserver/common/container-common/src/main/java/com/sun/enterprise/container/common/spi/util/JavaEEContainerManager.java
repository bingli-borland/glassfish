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


package com.sun.enterprise.container.common.spi.util;

import com.sun.enterprise.container.common.spi.JavaEEContainer;

import org.jvnet.hk2.annotations.Contract;

@Contract
public interface JavaEEContainerManager {

    public void registerContainer(String componentId, JavaEEContainer container);

    public void unregisterContainer(String componentId);

    public JavaEEContainer getContainerFor(String componentId);

}
