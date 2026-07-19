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

/**
 */
public class DeleteConfigCmd extends BaseCmd
{
    public static final String kConfigName = "ConfigName";

    public DeleteConfigCmd(CmdEnv cmdEnv)
    {
        super(cmdEnv);
    }

    public Object execute() throws Exception
    {
        assert isConnected();

        getDomainConfig().removeConfigConfig(getConfigName());

        return new Integer(0);
    }

    private String getConfigName()
    {
        return (String)getCmdEnv().get(kConfigName);
    }
}
