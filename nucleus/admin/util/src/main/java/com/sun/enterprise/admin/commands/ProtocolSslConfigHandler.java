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


package com.sun.enterprise.admin.commands;

import com.sun.enterprise.util.LocalStringManagerImpl;
import com.astra.enterprise.api.ActionReport;
import com.astra.enterprise.grizzly.config.dom.NetworkConfig;
import com.astra.enterprise.grizzly.config.dom.Protocol;
import com.astra.enterprise.grizzly.config.dom.Ssl;
import org.jvnet.hk2.annotations.Service;
import org.jvnet.hk2.config.ConfigSupport;
import org.jvnet.hk2.config.SingleConfigCode;
import org.jvnet.hk2.config.TransactionFailure;

@Service(name="protocol")
public class ProtocolSslConfigHandler implements SslConfigHandler {

    final private static LocalStringManagerImpl localStrings =
            new LocalStringManagerImpl(ProtocolSslConfigHandler.class);


    // ------------------------------------------- Methods from SslConfigHandler


    @Override
    public void create(final CreateSsl command, final ActionReport report) {
        try {
            final Protocol protocol =
                    command.findOrCreateProtocol(command.listenerId, false);
            if (protocol == null) {
                report.setMessage(
                        localStrings.getLocalString(
                                "create.ssl.protocol.notfound.fail",
                                "Unable to find protocol {0}.",
                                command.listenerId));
                report.setActionExitCode(ActionReport.ExitCode.FAILURE);
                return;
            } else {
                ConfigSupport.apply(new SingleConfigCode<Protocol>() {
                                    public Object run(Protocol param) throws TransactionFailure {
                                        Ssl newSsl = param.createChild(Ssl.class);
                                        param.setSecurityEnabled("true");
                                        command.populateSslElement(newSsl);
                                        param.setSsl(newSsl);
                                        return newSsl;
                                    }
                                }, protocol);
            }
        } catch (TransactionFailure transactionFailure) {
            command.reportError(report, transactionFailure);
            return;
        }
        command.reportSuccess(report);
    }

    @Override
    public void delete(final DeleteSsl command, final ActionReport report) {
        try {
            NetworkConfig networkConfig = command.config.getNetworkConfig();
            final Protocol protocol = networkConfig.findProtocol(command.listenerId);
            if (protocol != null) {

                ConfigSupport.apply(new SingleConfigCode<Protocol>() {
                    public Object run(Protocol param) {
                        param.setSecurityEnabled("false");
                        param.setSsl(null);
                        return null;
                    }
                }, protocol);
            }
        } catch (TransactionFailure transactionFailure) {
            command.reportError(report, transactionFailure);
        }
    }
}
