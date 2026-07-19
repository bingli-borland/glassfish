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
import java.util.HashMap;
import java.util.Map;

import org.jvnet.hk2.annotations.Service;
import javax.inject.Singleton;



/**
 *
 * @author vbkumarjayanti
 */
@Service
@Singleton
public class AppCNonceCacheMap extends HashMap<String,CNonceCache> {
    
}
