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


package com.astra.enterprise.ant.embedded.tasks;

import org.apache.tools.ant.BuildException;


public class UndeployTask extends TaskBase {

    String serverID = Constants.DEFAULT_SERVER_ID;
    String name;

    public void setServerID(String serverID) {
        this.serverID = serverID;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void execute() throws BuildException {
        try {
            Util.undeploy(name, serverID);
        } catch (Exception ex) {
            error(ex.getMessage());
        }
    }
}
