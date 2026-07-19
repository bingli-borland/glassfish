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


package com.astra.enterprise.security.common;

import org.jvnet.hk2.annotations.Contract;

/**
 *
 * @author vbkumarjayanti
 */
@Contract
public interface HAUtil {
    public String getClusterName();
    public String getInstanceName();
    public boolean isHAEnabled();

}
