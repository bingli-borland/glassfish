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


package com.astra.enterprise.admin.mejb;


/**
 *
 * @author  prakash
 * @version 
 */
public interface J2EEModuleCallBack {
    public String getName();
    public String getParentName();
    public String getDeploymentDescriptor();
    public void start(Object module);
    public void stop(Object module);
    public String getServerName();
}

