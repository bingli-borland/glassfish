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


package com.astra.enterprise.api.admin.config;

/**
 * A configured object that can reference another configured object
 *
 * @author Jerome Dochez
 * @author Byron Nevins
 */
public interface ReferenceContainer {

    public String getReference();
    public boolean isCluster();
    public boolean isServer();
    public boolean isInstance();
    public boolean isDas();
}
