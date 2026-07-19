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


package com.astra.enterprise.connectors.admin.cli;

import com.sun.enterprise.config.serverbeans.Domain;
import com.sun.enterprise.util.LocalStringManagerImpl;
import com.sun.enterprise.util.SystemPropertyConstants;
import com.astra.enterprise.api.ActionReport;
import com.astra.enterprise.api.I18n;
import com.astra.enterprise.api.Param;
import com.astra.enterprise.api.admin.AdminCommand;
import com.astra.enterprise.api.admin.AdminCommandContext;
import com.astra.enterprise.api.admin.ExecuteOn;
import com.astra.enterprise.api.admin.RuntimeType;
import com.astra.enterprise.connectors.config.ConnectorConnectionPool;
import com.astra.enterprise.connectors.config.SecurityMap;

import org.jvnet.hk2.annotations.Service;
import org.glassfish.hk2.api.PerLookup;
import org.jvnet.hk2.config.ConfigSupport;
import org.jvnet.hk2.config.SingleConfigCode;
import org.jvnet.hk2.config.TransactionFailure;

import java.beans.PropertyVetoException;
import java.util.Collection;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.inject.Inject;

/**
 * Delete Connector Work Security Map
 *
 */
@ExecuteOn(RuntimeType.ALL)
@Service(name="delete-connector-security-map")
@PerLookup
@I18n("delete.connector.security.map")
public class DeleteConnectorSecurityMap extends ConnectorSecurityMap implements AdminCommand {

    final private static LocalStringManagerImpl localStrings =
            new LocalStringManagerImpl(DeleteConnectorSecurityMap.class);

    @Param(name="poolname")
    private String poolName;

    @Param(name="mapname", primary=true)
    private String mapName;

    @Param(optional = true, obsolete = true)
    private String target = SystemPropertyConstants.DAS_SERVER_NAME;

    @Inject
    private Domain domain;

    /**
     * Executes the command with the command parameters passed as Properties
     * where the keys are the paramter names and the values the parameter values
     *
     * @param context information
     */
    public void execute(AdminCommandContext context) {
        final ActionReport report = context.getActionReport();

        Collection<ConnectorConnectionPool> ccPools =  domain.getResources().getResources(ConnectorConnectionPool.class);
        // ensure we already have this resource
        if (!isResourceExists(ccPools)) {
            report.setMessage(localStrings.getLocalString(
                    "delete.connector.security.map.notFound",
                    "A security map named {0} for connector connection pool {1} does not exist.",
                    mapName, poolName));
            report.setActionExitCode(ActionReport.ExitCode.FAILURE);
            return;
        }

        try {

            final ConnectorConnectionPool pool = getPool(poolName, ccPools);
            // delete connector-security-map
            ConfigSupport.apply(new SingleConfigCode<ConnectorConnectionPool>() {

                public Object run(ConnectorConnectionPool param) throws PropertyVetoException,
                        TransactionFailure {

                    final List<SecurityMap> securityMaps = param.getSecurityMap();
                    if (securityMaps != null) {
                        for (SecurityMap map : securityMaps) {
                            if (map.getName().equals(mapName)) {
                                param.getSecurityMap().remove(map);
                                break;
                            }
                        }
                    }

                    return param;
                }
            }, pool);
        } catch (TransactionFailure tfe) {
            Logger.getLogger(DeleteConnectorSecurityMap.class.getName()).log(Level.SEVERE,
                    "delete-connector-security-map failed", tfe);
            report.setMessage(localStrings.getLocalString(
                    "delete.connector.security.map.fail",
                    "Unable to delete security map {0} for connector connection pool {1}",
                    mapName, poolName) + " " + tfe.getLocalizedMessage());
            report.setActionExitCode(ActionReport.ExitCode.FAILURE);
            report.setFailureCause(tfe);
            return;
        }
        
        report.setActionExitCode(ActionReport.ExitCode.SUCCESS);
    }

    private boolean isResourceExists(Collection<ConnectorConnectionPool> ccPools) {
        for (ConnectorConnectionPool resource : ccPools) {
            if (resource.getName().equals(poolName)) {
                for (SecurityMap sm : resource.getSecurityMap()) {
                    if (sm.getName().equals(mapName)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
