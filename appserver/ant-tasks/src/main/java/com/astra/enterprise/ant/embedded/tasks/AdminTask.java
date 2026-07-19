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


package com.astra.enterprise.ant.embedded.tasks;

import org.apache.tools.ant.BuildException;

public class AdminTask extends TaskBase {

    String serverID = Constants.DEFAULT_SERVER_ID;
    String commandLine;

    public void setServerID(String serverID) {
        this.serverID = serverID;
    }

    public void setCommandLine(String cmdLine) {
        this.commandLine = cmdLine;
    }

    public void execute() throws BuildException {
        try {
            Util.runCommand(commandLine, serverID);
        } catch (Exception ex) {
            error(ex.getMessage());
        }
    }

}
