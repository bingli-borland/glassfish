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


package com.astra.enterprise.ant.tasks;

public class RedeployTask extends DeployTask {

    public RedeployTask() {
        setAction("redeploy");
    }

    public void setForce(boolean force) {
        optionIgnored("force");
    }

}
