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


package com.astra.enterprise.admin.monitor.cli;

import com.astra.enterprise.api.ActionReport;
import org.jvnet.hk2.annotations.Contract;

/**
 * Commin interface for monitor task implementation
 *
 * @author Sreenivas Munnangi
 */
@Contract
public interface MonitorContract {
    public ActionReport process(final ActionReport report, final String filter);
    public String getName();
}
