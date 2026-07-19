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

import java.util.Map;
import org.jvnet.hk2.annotations.Contract;

/**
 *
 * @author vbkumarjayanti
 */
@Contract
public interface CNonceCache extends Map<String, NonceInfo> {

    /**
     * @param cnonceCacheSize the cnonceCacheSize to set
     */
    public void setCnonceCacheSize(long cnonceCacheSize);
    /**
     * @param nonceValidity the nonceValidity to set
     */
    public void setNonceValidity(long nonceValidity);

    /**
     * @return the cnonceCacheSize
     */
    public long getCnonceCacheSize();

    /**
     * @return the nonceValidity
     */
    public long getNonceValidity();

    /**
     * Initialize the cache
     */
    public void init(long size, String name, long validity, Map<String, String> props);
    /**
     * destroy
     */
    public void destroy();
}
