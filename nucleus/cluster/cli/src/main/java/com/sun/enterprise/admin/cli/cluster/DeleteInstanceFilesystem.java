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

import com.sun.enterprise.util.StringUtils;


import org.jvnet.hk2.annotations.Service;
import com.astra.enterprise.api.Param;
import com.astra.enterprise.api.admin.*;
import org.glassfish.hk2.api.PerLookup;


// TODO TODO
// wipe out the tree if this is the last instance
// TODO TODO TODO
/**
 * Delete a local server instance.
 */
@Service(name = "_delete-instance-filesystem")
@PerLookup
public class DeleteInstanceFilesystem extends LocalInstanceCommand {

    @Param(name = "instance_name", primary = true, optional = false)
    private String instanceName0;

    @Override
    final protected void validate()
            throws CommandException, CommandValidationException {
        instanceName = instanceName0;
        super.validate();

        if (!StringUtils.ok(getServerDirs().getServerName()))
            throw new CommandException(Strings.get("DeleteInstance.noInstanceName"));
    }

    /**
     */
    @Override
    final protected int executeCommand() throws CommandException {

        if (isRunning()) {
            throw new CommandException(Strings.get("DeleteInstance.running"));
        }

        whackFilesystem();

        return SUCCESS;
    }
}
