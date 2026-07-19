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

import org.jvnet.hk2.annotations.Contract;

/**
 * This is an extensible facade class to support options
 * which can be passed from the client to server
 * and uses the CommandAspects
 * @author Bhakti Mehta
 */
@Contract
public interface CommandAspectFacade {

    /**
     * Execute when command is finished successfully or not.
     */
    void done( AdminCommand command, Job instance);


}
