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


package com.astra.enterprise.api.admin;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/**
 * annotation to redirect a rest request from CRUD operations on the configuration
 * tree to a command invocation (like deploy, undeploy).
 *
 * @author Jerome Dochez
 */
@Retention(RetentionPolicy.RUNTIME)
public @interface RestRedirect {

    enum OpType { GET, PUT, POST, DELETE}

    /**
     * Rest operation type that should trigger a redirect to an actual asadmin
     * command invocation
     *
     * @return the rest operation type for this redirect
     */
    OpType opType();

    /**
     * Command identification for the redirection.
     *
     * @return the name of the command to invoke
     */
    String commandName();

}
