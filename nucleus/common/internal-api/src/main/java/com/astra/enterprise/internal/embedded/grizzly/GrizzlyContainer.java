/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package com.astra.enterprise.internal.embedded.grizzly;

import com.astra.enterprise.internal.embedded.EmbeddedContainer;
import com.astra.enterprise.internal.embedded.Port;
import com.astra.enterprise.api.container.Adapter;

/**
 * Grizzly container, should probably be implemented using the GrizzlyWebServer object.
 *
 * @author Jerome Dochez
 */
public interface GrizzlyContainer extends EmbeddedContainer {

    public void bind(Port port);    

    public void add(Adapter adapter);
}
