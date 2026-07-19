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

import java.util.Map;

/**
 */
public abstract class BaseTest
{
    public BaseTest()
    {
    }

    public void run() throws Exception
    {
        setup();
        runInternal();
        dismantle();
    }

    protected abstract void runInternal() throws Exception;

    protected void setup() throws Exception {}
    protected void dismantle() throws Exception {}

    protected CmdFactory getCmdFactory()
    {
        return Env.getCmdFactory();
    }

}
