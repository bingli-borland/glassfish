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


public class StartServerTask extends AdminTask {

    private String domain;

    public StartServerTask() {
        setCommand("start-domain");
    }

    public void setDomain(String domain) {
        this.domain = domain;
    }

    public void setDomaindir(String domaindir) {
        addCommandParameter("domaindir", domaindir);
    }

    public void setDebug(Boolean debug) {
        addCommandParameter("debug", debug.toString());
    }

    public void execute() throws BuildException {
        if (domain != null)
            addCommandOperand(domain);
        super.execute();
    }
}
