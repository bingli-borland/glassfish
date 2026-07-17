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

/**
 */
public abstract class BaseResourceCmd extends BaseCmd
{
    public static final String kJNDIName    = "JNDIName";
    public static final String kOptional    = "Optional";
    public static final String kTarget      = "Target";
    public static final String kRACName     = "resourceAdapterName";


    public BaseResourceCmd(CmdEnv cmdEnv)
    {
        super(cmdEnv);
    }

    protected String getJNDIName()
    {
        return (String)getCmdEnv().get(kJNDIName);
    }

    protected String getTarget()
    {
        return (String)getCmdEnv().get(kTarget);
    }

    protected Map getOptional()
    {
        return (Map)getCmdEnv().get(kOptional);
    }
}
