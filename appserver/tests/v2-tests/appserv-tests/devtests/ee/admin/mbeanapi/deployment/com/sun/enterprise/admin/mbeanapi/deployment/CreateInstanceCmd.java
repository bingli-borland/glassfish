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


package com.sun.enterprise.admin.mbeanapi.deployment;

import com.sun.appserv.management.config.StandaloneServerConfig;

/**
 */
public class CreateInstanceCmd extends BaseInstanceCmd
{
    public CreateInstanceCmd(CmdEnv cmdEnv)
    {
        super(cmdEnv);
    }

    public Object execute() throws Exception
    {
        assert isConnected();

        return (StandaloneServerConfig) getDomainConfig().createStandaloneServerConfig(getInstanceName(), 
                getNodeAgentName(), getConfigName(), getOptional());
    }
}
