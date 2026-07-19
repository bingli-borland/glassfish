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


package com.astra.enterprise.connectors.admin.cli.internal;

import com.sun.appserv.connectors.internal.api.ConnectorConstants;
import com.sun.appserv.connectors.internal.api.ConnectorRuntime;
import com.sun.enterprise.config.serverbeans.Resources;
import com.astra.enterprise.api.ActionReport;
import com.astra.enterprise.api.Param;
import com.astra.enterprise.api.admin.AdminCommand;
import com.astra.enterprise.api.admin.AdminCommandContext;
import com.astra.enterprise.api.admin.CommandLock;

import org.jvnet.hk2.annotations.Service;
import org.glassfish.hk2.api.PerLookup;

import java.util.List;
import java.util.Map;
import java.util.Properties;
import com.astra.enterprise.api.admin.RestEndpoint;
import com.astra.enterprise.api.admin.RestEndpoints;

import javax.inject.Inject;

/**
 * @author Jagadish Ramu
 */
@Service(name = "_get-mcf-config-properties")
@PerLookup
@CommandLock(CommandLock.LockType.NONE)
@RestEndpoints({
    @RestEndpoint(configBean=Resources.class,
        opType=RestEndpoint.OpType.GET,
        path="get-mcf-config-properties",
        description="Get MCF Config Properties")
})
public class GetMCFConfigProperties implements AdminCommand {

    @Inject
    private ConnectorRuntime connectorRuntime;

    @Param
    private String connectionDefnName;

    @Param
    private String rarName;


    /**
     * @inheritDoc
     */
    public void execute(AdminCommandContext context) {
        final ActionReport report = context.getActionReport();

        try {
            Map<String, String> mcfConfigProps =
                    connectorRuntime.getMCFConfigProps(rarName, connectionDefnName);
            Properties extraProperties = new Properties();
            extraProperties.put("mcfConfigProps", mcfConfigProps);
            List<String> confidentialProperties = connectorRuntime.getConfidentialProperties(
                    rarName, ConnectorConstants.MCF, connectionDefnName);
            extraProperties.put("confidentialConfigProps", confidentialProperties);
            report.setExtraProperties(extraProperties);
        } catch (Exception e) {
            report.setMessage("_get-mcf-config-properties failed : " + e.getMessage());
            report.setActionExitCode(ActionReport.ExitCode.FAILURE);
            report.setFailureCause(e);
            return;
        }

        ActionReport.ExitCode ec = ActionReport.ExitCode.SUCCESS;
        report.setActionExitCode(ec);
    }
}
