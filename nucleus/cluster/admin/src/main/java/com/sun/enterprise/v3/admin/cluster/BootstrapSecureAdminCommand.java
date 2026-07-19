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

import com.sun.enterprise.config.serverbeans.Domain;
import java.io.File;
import java.io.IOException;
import com.astra.enterprise.api.ActionReport;
import com.astra.enterprise.api.admin.*;
import javax.inject.Inject;

import org.jvnet.hk2.annotations.Service;
import org.glassfish.hk2.api.PerLookup;
import org.glassfish.hk2.api.PostConstruct;

/**
 * Bootstraps secure admin on a new instance by downloading the minimum files
 * required for the client to offer client authentication using a cert.
 * 
 * @author Tim Quinn
 */
@Service(name="_bootstrap-secure-admin")
@PerLookup
@ExecuteOn(value={RuntimeType.DAS})
@RestEndpoints({
    @RestEndpoint(configBean=Domain.class,
        opType=RestEndpoint.OpType.POST, 
        path="_bootstrap-secure-admin", 
        description="_bootstrap-secure-admin")
})
public class BootstrapSecureAdminCommand implements AdminCommand, PostConstruct {

    private final static String DOWNLOADED_FILE_MIME_TYPE = "application/octet-stream";
    private final static String DOWNLOAD_DATA_REQUEST_NAME = "secure-admin";

    private File[] bootstrappedFiles = null;

    @Inject
    private ServerEnvironment env;
    
    
    @Override
    public void postConstruct() {
        bootstrappedFiles = new File[] {
            env.getJKS(),
            env.getTrustStore()
                };
    }

    @Override
    public void execute(AdminCommandContext context) {
        final ActionReport report = context.getActionReport();
        final Payload.Outbound outboundPayload = context.getOutboundPayload();
        final File instanceRoot = env.getInstanceRoot();

        try {
            for (File f : bootstrappedFiles) {
                outboundPayload.attachFile(
                        DOWNLOADED_FILE_MIME_TYPE,
                        instanceRoot.toURI().relativize(f.toURI()),
                        DOWNLOAD_DATA_REQUEST_NAME,
                        f);
            }
            report.setActionExitCode(ActionReport.ExitCode.SUCCESS);
        } catch (IOException ex) {
            report.setActionExitCode(ActionReport.ExitCode.FAILURE);
            report.setFailureCause(ex);
        }
    }
}
