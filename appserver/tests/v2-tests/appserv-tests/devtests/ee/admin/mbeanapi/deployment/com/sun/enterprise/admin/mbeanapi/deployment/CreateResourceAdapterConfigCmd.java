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

import com.sun.appserv.management.config.ResourceAdapterConfig;

/**
 */
public class CreateResourceAdapterConfigCmd extends BaseResourceCmd
    implements SourceCmd
{
    public CreateResourceAdapterConfigCmd(CmdEnv cmdEnv)
    {
        super(cmdEnv);
    }

    public Object execute() throws Exception
    {
        assert isConnected();

        final ResourceAdapterConfig rac = getDomainConfig().createResourceAdapterConfig(
            getRACName(), getOptional());
        return rac;
    }

    private String getRACName()
    {
        return (String)getCmdEnv().get(kRACName);
    }
}
