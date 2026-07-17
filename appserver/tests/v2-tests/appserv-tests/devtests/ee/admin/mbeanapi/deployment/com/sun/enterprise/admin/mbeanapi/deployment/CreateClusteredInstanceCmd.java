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


package com.sun.enterprise.admin.mbeanapi.deployment;

import com.sun.appserv.management.config.ClusteredServerConfig;

/**
 */
public class CreateClusteredInstanceCmd extends BaseInstanceCmd
{
    public CreateClusteredInstanceCmd(CmdEnv cmdEnv)
    {
        super(cmdEnv);
    }

    public Object execute() throws Exception
    {
        assert isConnected();

        return (ClusteredServerConfig) getDomainConfig().createClusteredServerConfig(getInstanceName(), 
                getClusterName(), getNodeAgentName(), getOptional());
    }
}
