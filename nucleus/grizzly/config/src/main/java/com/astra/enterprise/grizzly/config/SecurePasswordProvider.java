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


package com.astra.enterprise.grizzly.config;

/**
 * Common secure store password provider.
 * Used to customize the way of retrieving passwords for the key and trust stores.
 * 
 * @author Alexey Stashok
 */
public interface SecurePasswordProvider {
    String getPassword();
}
