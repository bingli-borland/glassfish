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


package com.sun.enterprise.v3.admin.cluster;


import com.sun.enterprise.config.serverbeans.*;
import com.sun.enterprise.util.LocalStringManagerImpl;
import com.astra.enterprise.api.ActionReport;
import com.astra.enterprise.api.I18n;
import com.astra.enterprise.api.admin.AdminCommandContext;

import org.jvnet.hk2.annotations.Service;
import org.glassfish.hk2.api.PerLookup;
import org.jvnet.hk2.config.ConfigSupport;
import org.jvnet.hk2.config.SingleConfigCode;
import org.jvnet.hk2.config.TransactionFailure;

import java.beans.PropertyVetoException;
import java.util.logging.Logger;
import com.astra.enterprise.api.admin.RestEndpoint;
import com.astra.enterprise.api.admin.RestEndpoint.OpType;
import com.astra.enterprise.api.admin.RestEndpoints;

/**
 *  This is a remote command that copies a config to a destination config.
 * Usage: copy-config
 	[--systemproperties  (name=value)[:name=value]*]
	source_configuration_name destination_configuration_name
 * @author Bhakti Mehta
 */
@Service(name = "copy-config")
@I18n("copy.config.command")
@PerLookup
//        {"Configs", "copy-config", "POST", "copy-config", "Copy Config"},
@RestEndpoints({
    @RestEndpoint(configBean=Configs.class, opType=OpType.POST, path="copy-config", description="Copy Config")
})
public final class CopyConfigCommand extends CopyConfig {

    final private static LocalStringManagerImpl localStrings =
        new LocalStringManagerImpl(CopyConfigCommand.class);

    @Override
    public void execute(AdminCommandContext context) {
        ActionReport report = context.getActionReport();
        report.setActionExitCode(ActionReport.ExitCode.SUCCESS);

        if (configs.size() != 2) {
            report.setMessage(localStrings.getLocalString("Config.badConfigNames",
                    "You must specify a source and destination config."));
            report.setActionExitCode(ActionReport.ExitCode.FAILURE);
            return;
        }

        final String srcConfig = configs.get(0);
        final String destConfig = configs.get(1);
        //Get the config from the domain
        //does the src config exist
        final Config config = domain.getConfigNamed(srcConfig);
        if (config == null ){
            report.setMessage(localStrings.getLocalString(
                    "Config.noSuchConfig", "Config {0} does not exist.", srcConfig));
            report.setActionExitCode(ActionReport.ExitCode.FAILURE);
            return;
        }

        //does dest config exist
        final Config destinationConfig = domain.getConfigNamed(destConfig);
        if (destinationConfig != null ){
            report.setMessage(localStrings.getLocalString(
                    "Config.configExists", "Config {0} already exists.", destConfig));
            report.setActionExitCode(ActionReport.ExitCode.FAILURE);
            return;
        }

        //Copy the config
        final String configName = destConfig ;
        final Logger logger = context.getLogger();
        try {
            ConfigSupport.apply(new SingleConfigCode<Configs>(){
                @Override
                public Object run(Configs configs ) throws PropertyVetoException, TransactionFailure {
                    return copyConfig(configs,config,configName,logger);
                }
            }   ,domain.getConfigs());


        } catch (TransactionFailure e) {
            report.setMessage(
                localStrings.getLocalString(
                    "Config.copyConfigError",
                    "CopyConfig error caused by " ,
                 e.getLocalizedMessage()));
            report.setActionExitCode(ActionReport.ExitCode.FAILURE);
            report.setFailureCause(e);
        }
    }

}
