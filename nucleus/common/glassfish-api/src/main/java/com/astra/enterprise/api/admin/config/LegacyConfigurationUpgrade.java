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
import com.astra.enterprise.api.admin.AdminCommandContext;

/**
 * Contract for upgrading legacy configuration values to their new location or simply removing them if they are no
 * longer supported.  Implementations should notify the user any of any changes.
 *
 * @author Justin Lee
 */
@Contract
public interface LegacyConfigurationUpgrade {
    void execute(AdminCommandContext context);
}
