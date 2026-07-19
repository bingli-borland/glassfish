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

import java.util.ArrayList;
import java.util.List;


public class DeployTask extends TaskBase {

    String serverID = Constants.DEFAULT_SERVER_ID;
    String app = null; // a default value?
    List<String> deployParams = new ArrayList();

    public void setServerID(String serverID) {
        this.serverID = serverID;
    }

    public void setApp(String app) {
        this.app = app;
    }

    public void setName(String name) {
        deployParams.add("--name=" + name);
    }

    public void setContextroot(String contextroot) {
        deployParams.add("--contextroot=" + contextroot);
    }

    public void setForce(boolean force) {
        deployParams.add("--force=" + force);
    }


    public void setPrecompilejsp(boolean precompilejsp) {
        deployParams.add("--precompilejsp=" + precompilejsp);
    }

    public void setVerify(boolean verify) {
        deployParams.add("--verify=" + verify);
    }

    public void setCreatetables(boolean createtables) {
        deployParams.add("--createtables=" + createtables);
    }

    public void setDropandcreatetables(boolean dropandcreatetables) {
        deployParams.add("--dropandcreatetables=" + dropandcreatetables);
    }

    public void setUniquetablenames(boolean uniquetablenames) {
        deployParams.add("--uniquetablenames=" + uniquetablenames);
    }

    public void setEnabled(boolean enabled) {
        deployParams.add("--enabled=" + enabled);
    }

    public void setAvailabilityenabled(boolean availabilityenabled) {
        deployParams.add("--availabilityenabled=" + availabilityenabled);
    }

    public void setDescription(String description) {
        deployParams.add("--description=" + description);
    }

    public void setVirtualservers(String virtualservers) {
        deployParams.add("--virtualservers=" + virtualservers);
    }

    public void setRetrievestubs(String retrieve) {
        deployParams.add("--retrieve=" + retrieve);
    }

    public void setdbvendorname(String dbvendorname) {
        deployParams.add("--dbvendorname=" + dbvendorname);
    }

    public void setLibraries(String libraries) {
        deployParams.add("--libraries=" + libraries);
    }

    public void setDeploymentPlan(String deploymentplan) {
        deployParams.add("--deploymentplan=" + deploymentplan);
    }

    public void execute() throws BuildException {
        try {
            Util.deploy(app, serverID, deployParams);
        } catch (Exception ex) {
            error(ex.getMessage());
        }
    }

}
