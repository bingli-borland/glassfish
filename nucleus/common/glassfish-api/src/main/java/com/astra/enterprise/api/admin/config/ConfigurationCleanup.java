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
 * Contract called on startup right after the configuration has been read
 * (and potentially upgraded) but before the startup services.
 * 
 * This hook is particularly useful to clean up configuration from left
 * over config elements that may have not been synchronized correctly due
 * to various sync optimizations.
 *
 * @author Jerome Dochez
 */
@Contract
public class ConfigurationCleanup {
    // this is a tag interface, rely on postConstruct to do real work.
}
