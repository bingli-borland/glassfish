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

import com.astra.enterprise.internal.embedded.EmbeddedContainer;
import com.astra.enterprise.internal.embedded.Port;
import org.jvnet.hk2.annotations.Contract;


/**
 * Container for administrative tasks.
 */
@Contract
public interface EmbeddedAdminContainer extends EmbeddedContainer {
    

    /**
     * Executes synchronously a command
     *
     * @param commandName command name as typed by asadmin users
     * @param params command parameters
     * @return an command excecution to follow command's execution
     */
    public CommandExecution execute(String commandName, CommandParameters params);

    /**
     * Make the server listen to administrative requests (CLI, REST) on
     * the passed port.
     *
     * @param port an initialized port
     */
    public void bind(Port port);

}
