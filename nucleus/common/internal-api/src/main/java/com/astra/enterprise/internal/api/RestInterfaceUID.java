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


package com.astra.enterprise.internal.api;

import org.jvnet.hk2.annotations.Contract;


/**
 * Interface to get REST Interface UID.
 *
 * @author Rajeshwar Patil
 */
@Contract
public interface RestInterfaceUID {
    /**
     * Returns unique ID to be used by local clients.
     * 
     * @return String the unique ID. Returns null for unathorized clients.
     */
    String getUID();

}
