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


package com.astra.enterprise.flashlight.provider;

import org.jvnet.hk2.annotations.Contract;

/**
 * Created by IntelliJ IDEA.
 * User: mk
 * Date: Nov 10, 2009
 * Time: 9:12:22 PM
 * To change this template use File | Settings | File Templates.
 */
@Contract
public interface ProbeProviderEventListener {

    public <T> void probeProviderAdded(String moduleProviderName, String moduleName,
    		String probeProviderName, String invokerId,
    		Class<T> providerClazz, T provider);

}
