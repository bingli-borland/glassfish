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

import java.io.*;


import org.jvnet.hk2.annotations.Service;
import org.jvnet.hk2.component.*;
import com.astra.enterprise.api.Param;
import com.astra.enterprise.api.admin.*;
import org.glassfish.hk2.api.PerLookup;

/**
 * Validate DAS host, port, secure options.
 */
@Service(name = "_validate-das-options")
@PerLookup
public class ValidateDasOptions extends LocalInstanceCommand {

    @Param(name = "instance_name", primary = true, optional = false)
    private String instanceName0;

    @Override
    protected boolean mkdirs(File f) {
        return false;
    }
    
    @Override
    protected boolean isDirectory(File f) {
        return true;
    }

    @Override
    protected boolean setServerDirs() {
        return false;
    }

    @Override
    final protected void validate() throws CommandException {
        instanceName = instanceName0;
        super.validate();

        File dasProperties = new File(new File(nodeDirChild, "agent" 
                + File.separator + "config"), "das.properties");

        if (dasProperties.isFile()) {
            validateDasOptions(programOpts.getHost(), String.valueOf(programOpts.getPort()),
                    String.valueOf(programOpts.isSecure()), dasProperties);
        }
    }

    /**
     */
    @Override
    final protected int executeCommand() throws CommandException {
        return SUCCESS;
    }
}
