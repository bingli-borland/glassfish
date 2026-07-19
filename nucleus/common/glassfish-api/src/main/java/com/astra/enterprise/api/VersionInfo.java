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


package com.astra.enterprise.api;

import org.jvnet.hk2.annotations.Contract;

/**
 * Service interface to define the version info for an installed product.
 *
 */
@Contract
public interface VersionInfo {

    public String getAbbreviatedProductName();
    
    public String getVersionPrefix();
    
    public String getMajorVersion();
    
    public String getMinorVersion();

}
