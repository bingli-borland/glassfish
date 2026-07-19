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

public class Component extends AdminTask {


    String file, name;

    public void setFile(String file) {
        this.file = file;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setForce(boolean force) {
        addCommandParameter("force", Boolean.toString(force));
    }

    public void setPrecompilejsp(boolean precompilejsp) {
        addCommandParameter("precompilejsp", Boolean.toString(precompilejsp));
    }

    public void setContextroot(String contextroot) {
        addCommandParameter("contextroot", contextroot);
    }

    public void setRetreivestubs(String retreive) {
        addCommandParameter("retrieve", retreive);
    }

    public void setVerify(boolean verify) {
        addCommandParameter("verify", Boolean.toString(verify));
    }

}
