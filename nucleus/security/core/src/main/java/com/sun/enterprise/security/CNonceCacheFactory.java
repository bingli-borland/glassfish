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


package com.sun.enterprise.security;

import com.astra.enterprise.security.common.CNonceCache;
import org.jvnet.hk2.annotations.Contract;

/**
 *
 * @author vbkumarjayanti
 */
@Contract
public interface CNonceCacheFactory {
    public static final String CLUSTER_NAME_PROP="cluster_name";
    public static final String INSTANCE_NAME_PROP="instance_name";
    public CNonceCache createCNonceCache(String appName, String clusterName,
            String instanceName, String storeName);
}
