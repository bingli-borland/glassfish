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

import java.io.File;
import java.io.Console;
import java.util.*;
import javax.inject.Inject;


import org.jvnet.hk2.component.*;
import com.astra.enterprise.api.Param;
import com.astra.enterprise.api.admin.*;
import org.glassfish.hk2.api.PerLookup;

import com.sun.enterprise.admin.cli.*;
import com.sun.enterprise.util.SystemPropertyConstants;

/**
 * This is a local command that creates a node agent.
 */
// XXX - make this command disappear until we actually implement it
//@Service(name = "create-node-agent")
@PerLookup
public final class CreateNodeAgentCommand extends CLICommand {

    /*
    @Param(name = "agentdir", optional = true)
    private String agentDir;

    @Param(name = "agentport", optional = true)
    private String agentPort;

    @Param(name = "agentproperties", optional = true, separator = ':')
    private String agentProperties;     // XXX - should it be a Properties?

    @Param(name = "savemasterpassword", optional = true, defaultValue = "false")
    private boolean saveMasterPassword = false;

    @Param(name = "filesystemonly", optional = true, defaultValue = "false")
    private boolean filesystemOnly = false;

    @Param(name = "nodeagent_name", primary = true)
    private String nodeAgentName;

    private File agentsDir;             // the parent dir of all node agents
    */

    /**
     */
    @Override
    protected void validate()
            throws CommandException, CommandValidationException  {

        /*
        if (ok(agentDir)) {
            agentsDir = new File(agentDir);
        } else {
            String agentRoot = getSystemProperty(
                                SystemPropertyConstants.AGENT_ROOT_PROPERTY);
            // AS_DEF_NODES_PATH might not be set on upgraded domains
            if (agentRoot != null)
                agentsDir = new File(agentRoot);
            else
                agentsDir = new File(new File(getSystemProperty(
                                SystemPropertyConstants.INSTALL_ROOT_PROPERTY)),
                                "nodes");
        }
        */

        // XXX - validate lots more...
    }

    /**
     */
    @Override
    protected int executeCommand()
            throws CommandException, CommandValidationException {

        throw new CommandException("Not implemented");
    }
}
