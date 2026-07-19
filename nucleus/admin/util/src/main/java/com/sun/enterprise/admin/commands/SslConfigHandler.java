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


package com.sun.enterprise.admin.commands;

import com.astra.enterprise.api.ActionReport;
import org.jvnet.hk2.annotations.Contract;

/**
 * Contract for handling the SSL related configuration.
 * @author Jerome Dochez
 */
@Contract
public interface SslConfigHandler {

    /**
     * creates the SSL configuration for a particular create-ssl command
     * invocation.
     *
     * @param command the create-ssl command instance
     * @param report where to place the result of the configuration
     * population.
     */
    void create(CreateSsl command, ActionReport report);

    /**
     * Deletes the SSL configuration for a delete-ssl command invocation
     *
     * @param command the delete-ssl command instance where command parameters can be obtained
     * @param report where to place the result
     */
    void delete(DeleteSsl command, ActionReport report);
}
