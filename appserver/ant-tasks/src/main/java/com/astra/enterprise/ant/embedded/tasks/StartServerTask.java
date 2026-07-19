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

public class StartServerTask extends TaskBase {

    String serverID = Constants.DEFAULT_SERVER_ID;
    int port = Constants.DEFAULT_HTTP_PORT;
    String installRoot = null, instanceRoot = null, configFile = null;
    Boolean configFileReadOnly = true;

    public void setServerID(String serverID) {
        this.serverID = serverID;
    }

    /**
     * Set the default http port
     *
     * The default http port will be used only when a custom domain.xml isn't provided
     * via instanceRoot or configFileURI
     *
     * @param port default http port
     */
    public void setHttpPort(int port) {
        this.port = port;
    }

    public void setInstallRoot(String installRoot) {
        this.installRoot = installRoot;
    }

    public void setInstanceRoot(String instanceRoot) {
        this.instanceRoot = instanceRoot;
    }

    public void setConfigFile(String configFile) {
        this.configFile = configFile;
    }

    public void setConfigFileReadOnly(Boolean configFileReadOnly) {
        this.configFileReadOnly = configFileReadOnly;
    }

    public void execute() throws BuildException {
        try {
            Util.startGlassFish(serverID, installRoot, instanceRoot,
                    configFile, configFileReadOnly, port);
        } catch (Exception ex) {
            error(ex);
        }
    }

}
