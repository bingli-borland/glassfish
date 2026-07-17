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

import java.util.Map;

import com.sun.appserv.management.config.PersistenceManagerFactoryResourceConfig;

/**
 */
public class CreatePMFResourceCmd extends BaseResourceCmd
    implements SourceCmd
{
    public CreatePMFResourceCmd(CmdEnv cmdEnv)
    {
        super(cmdEnv);
    }

    public Object execute() throws Exception
    {
        assert isConnected();

        final PersistenceManagerFactoryResourceConfig resource =
        	getDomainConfig().createPersistenceManagerFactoryResourceConfig(
            	getJNDIName(), getOptional());
        return resource;
    }
}
