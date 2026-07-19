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


package com.astra.enterprise.ant.tasks;

import org.apache.tools.ant.BuildException;


public class StopServerTask extends AdminTask {

    private String domain;

    public StopServerTask() {
        setCommand("stop-domain");
    }

    public void setDomain(String domain) {
        this.domain = domain;
    }

    public void setDomaindir(String domaindir) {
        addCommandParameter("domaindir", domaindir);
    }

	public void setForce(boolean force) {
        addCommandParameter("force", Boolean.toString(force));
    }

    public void execute() throws BuildException {
        if (domain != null)
            addCommandOperand(domain);
        super.execute();
    }
}
