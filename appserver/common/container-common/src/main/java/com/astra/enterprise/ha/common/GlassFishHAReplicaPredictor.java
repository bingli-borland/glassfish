/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package com.astra.enterprise.ha.common;

import org.jvnet.hk2.annotations.Contract;

/**
 * @author Mahesh Kannan
 * .
 */
@Contract
public interface GlassFishHAReplicaPredictor {

    public HACookieInfo makeCookie(String groupName, Object key, String oldJReplica);

}
