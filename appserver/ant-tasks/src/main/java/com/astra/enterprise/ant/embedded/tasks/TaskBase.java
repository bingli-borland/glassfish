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

import org.apache.tools.ant.Task;
import org.apache.tools.ant.BuildException;

public class TaskBase extends Task {

    Boolean failOnError = false;

    public void setFailOnError(Boolean failOnError) {
        this.failOnError = failOnError;
    }

    void error(String message) throws BuildException {
        if (failOnError) {
            throw new BuildException(message);
        }
        log(message);
    }

    void error(Exception ex) throws BuildException {
        if (failOnError) {
            throw new BuildException(ex);
        }
        ex.printStackTrace();
    }

}
