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


package com.sun.ejb.spi.sfsb.util;

import org.jvnet.hk2.annotations.Contract;

@Contract
public interface SFSBVersionManager {

    public long NO_VERSION = -404;

    public long getRequestClientVersion();
    
    public void setRequestClientVersion(long val);
    
    public void clearRequestClientVersion();
    
    public long getResponseClientVersion();

    public void setResponseClientVersion(long val);
    
    public void clearResponseClientVersion();

    public void removeAll(long containerId);
    
}
