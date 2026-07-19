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


package com.astra.enterprise.api.admin;

public class InstanceCommandResult {
    public InstanceCommandResult() {}

    public InstanceCommand getInstanceCommand() { return this.ic;}

    public void setInstanceCommand(InstanceCommand i) { this.ic = i;}

    private InstanceCommand ic;
}
