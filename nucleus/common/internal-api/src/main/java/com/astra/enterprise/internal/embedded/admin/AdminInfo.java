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


package com.astra.enterprise.internal.embedded.admin;

import com.astra.enterprise.internal.embedded.ContainerBuilder;
import com.astra.enterprise.internal.embedded.Server;
import org.jvnet.hk2.annotations.Service;

import javax.inject.Inject;

/**
 * So far, the admin container does not require much configuration but we
 * could imagine that it will eventually support configuring wether or not
 * to start the AminGUI.
 *
 * @author Jerome Dochez
 */
@Service
public class AdminInfo implements ContainerBuilder<EmbeddedAdminContainer> {
    
    @Inject
    EmbeddedAdminContainer ctr;

    public EmbeddedAdminContainer create(Server server) {
        return ctr;
    }
}
