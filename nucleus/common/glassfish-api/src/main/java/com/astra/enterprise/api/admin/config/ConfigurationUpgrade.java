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


package com.astra.enterprise.api.admin.config;

import org.jvnet.hk2.annotations.Contract;

/**
 * Contract for services which want to perform some upgrade on the application server configuration
 *
 * @author Jerome Dochez
 */
@Contract
public interface ConfigurationUpgrade {
    // this is a tag contract, implementation should just implement a postConstruct method
    // to perform upgrade on injected configuration data
}
