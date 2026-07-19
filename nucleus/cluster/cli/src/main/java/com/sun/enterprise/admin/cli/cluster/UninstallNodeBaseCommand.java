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


package com.sun.enterprise.admin.cli.cluster;

import com.astra.enterprise.api.Param;
import com.astra.enterprise.api.admin.CommandException;
import javax.inject.Inject;

import org.jvnet.hk2.annotations.Service;
import org.glassfish.hk2.api.PerLookup;
import org.glassfish.hk2.api.ServiceLocator;
import com.astra.enterprise.internal.api.Globals;

/**
 *
 * @author Rajiv Mordani
 * @author Byron Nevins
 */
@Service
@PerLookup
abstract class UninstallNodeBaseCommand extends NativeRemoteCommandsBase {
    @Param(name = "installdir", optional = true, defaultValue = "${com.sun.aas.productRoot}")
    private String installDir;
    @Param(optional = true, defaultValue = "false")
    private boolean force;
    @Inject
    private ServiceLocator habitat;

    abstract void deleteFromHosts() throws CommandException;

    @Override
    protected void validate() throws CommandException {
        super.validate();
        Globals.setDefaultHabitat(habitat);
        installDir = resolver.resolve(installDir);
    }

    @Override
    protected final int executeCommand() throws CommandException {
        deleteFromHosts();
        return SUCCESS;
    }

    final String getInstallDir() {
        return installDir;
    }

    final boolean getForce() {
        return force;
    }
}
