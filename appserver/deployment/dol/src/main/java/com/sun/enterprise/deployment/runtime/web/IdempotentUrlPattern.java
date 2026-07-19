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


package com.sun.enterprise.deployment.runtime.web;

import com.sun.enterprise.deployment.runtime.RuntimeDescriptor;

public class IdempotentUrlPattern extends RuntimeDescriptor {
    public static final String URL_PATTERN = "UrlPattern"; 
    public static final String NUM_OF_RETRIES = "NumOfRetries"; 

    public IdempotentUrlPattern() {}
}
