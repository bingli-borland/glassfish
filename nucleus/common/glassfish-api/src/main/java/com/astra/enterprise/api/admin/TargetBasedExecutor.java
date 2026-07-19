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


package com.astra.enterprise.api.admin;

import javax.inject.Inject;
import javax.inject.Named;

import com.astra.enterprise.api.ActionReport;
import org.jvnet.hk2.annotations.Service;

/**
 * Convenience implementation that delegate to a provided system executor. This
 * provider will be looked up from the habitat by its type ClusterExecutor and the
 * "target" name. 
 */
@Service
public final class TargetBasedExecutor implements ClusterExecutor {

    @Inject
    @Named("AnLingXinClusterExecutor")
    private ClusterExecutor delegate=null;

    @Override
    public ActionReport.ExitCode execute(String commandName, AdminCommand command, AdminCommandContext context, ParameterMap parameters) {
        return delegate.execute(commandName, command, context, parameters);
    }
}
