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
import org.apache.tools.ant.Task;

public class StopServerTask extends Task {

    String serverID = Constants.DEFAULT_SERVER_ID;

    public void setServerID(String serverID) {
        this.serverID = serverID;
    }

    public void execute() throws BuildException {
        try {
            Util.disposeGlassFish(serverID);
        } catch (Exception ex) {
            log(ex.getMessage());
        }
    }

}
