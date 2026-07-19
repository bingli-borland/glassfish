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


package com.sun.enterprise.admin.cli.remote;

import com.astra.enterprise.api.admin.CommandException;

/** This is a trick for {@link RemoteRestCommand} where command lifecycle must be
 * restarted. One reason is potential change of cached {@code CommandModel}.
 *
 * @author mmares
 */
public class ReExecuted extends CommandException {
    
    private int executionResult;
    
    public ReExecuted(int executionResult) {
        super("Command was successfully reexecuted. Outer lifecycle will be skiped.");
        this.executionResult = executionResult;
    }

    public int getExecutionResult() {
        return executionResult;
    }
    
}
