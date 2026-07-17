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


package com.astra.enterprise.flashlight.provider;


public interface ProbeProviderListener {

    public void providerRegistered(String moduleName, String providerName, String appName);

    public void providerUnregistered(String moduleName, String providerName, String appName);

}
