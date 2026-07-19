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


package com.astra.enterprise.internal.embedded.admin;

import com.astra.enterprise.api.ActionReport;

/**
 *  Instance to follow command excecution.
 */
public interface CommandExecution {

    ActionReport getActionReport();

    ActionReport.ExitCode getExitCode();

    String getMessage();
}
