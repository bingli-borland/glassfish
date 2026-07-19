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


package com.sun.enterprise.v3.services.impl;

import com.sun.enterprise.config.serverbeans.VirtualServer;

/**
 *
 * @author oleksiys
 */
public interface HttpAdapter {
    public ContainerMapper getMapper();
    public VirtualServer getVirtualServer();
    public String getWebAppRootPath();
}
