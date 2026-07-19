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


package com.sun.enterprise.security.cli;

import com.sun.enterprise.config.serverbeans.SecurityService;
import com.sun.enterprise.security.ssl.SSLUtils;
import com.sun.enterprise.util.LocalStringManagerImpl;
import com.sun.enterprise.util.SystemPropertyConstants;
import com.astra.enterprise.api.ActionReport;
import com.astra.enterprise.api.I18n;
import com.astra.enterprise.api.Param;
import com.astra.enterprise.api.admin.*;
import com.astra.enterprise.config.support.CommandTarget;
import com.astra.enterprise.config.support.TargetType;
import javax.inject.Inject;

import org.jvnet.hk2.annotations.Service;
import org.glassfish.hk2.api.PerLookup;

/**
 * author - Nithya Subramanian
 *
 * Usage: list-supported-cipher-suites
 *         [--help] [--user admin_user] [--passwordfile file_name]
 *         [target_name(default server)]
 **/

@Service(name = "list-supported-cipher-suites")
@PerLookup
@CommandLock(CommandLock.LockType.NONE)
@I18n("list.supported.cipher.suites")
@ExecuteOn({RuntimeType.DAS})
@TargetType({CommandTarget.DAS, CommandTarget.STANDALONE_INSTANCE, CommandTarget.CLUSTERED_INSTANCE})
@RestEndpoints({
    @RestEndpoint(configBean=SecurityService.class,
        opType=RestEndpoint.OpType.GET, 
        path="list-supported-cipher-suites", 
        description="List Supported Cipher Suites")
})
@AccessRequired(resource="domain/security-service", action="read")
public class ListSupportedCipherSuites implements AdminCommand {

    final private static LocalStringManagerImpl localStrings =
            new LocalStringManagerImpl(ListSupportedCipherSuites.class);
    @Inject
    SSLUtils sslutils;

    /*@Param(name = "target", optional = true, defaultValue =
    SystemPropertyConstants.DEFAULT_SERVER_INSTANCE_NAME)
    private String target;*/
    @Param(optional = true, primary = true, defaultValue = SystemPropertyConstants.DEFAULT_SERVER_INSTANCE_NAME)
    private String target;


    @Override
    public void execute(AdminCommandContext context) {
        final ActionReport report = context.getActionReport();
        String[] cipherSuites = sslutils.getSupportedCipherSuites();

        for (String cipherSuite : cipherSuites) {
            if (!cipherSuite.contains("_KRB5_")) {
                ActionReport.MessagePart part = report.getTopMessagePart().addChild();
                part.setMessage(cipherSuite);
            }
        }

        report.setActionExitCode(ActionReport.ExitCode.SUCCESS);

    }
}
