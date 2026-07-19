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


package com.astra.enterprise.kernel.embedded;

import org.jvnet.hk2.annotations.Service;
import javax.inject.Inject;
import com.astra.enterprise.internal.embedded.LifecycleException;
import com.astra.enterprise.internal.embedded.Port;
import com.astra.enterprise.internal.embedded.admin.CommandExecution;
import com.astra.enterprise.internal.embedded.admin.CommandParameters;
import com.astra.enterprise.internal.embedded.admin.EmbeddedAdminContainer;
import com.astra.enterprise.api.container.Sniffer;
import com.astra.enterprise.api.admin.CommandRunner;
import com.astra.enterprise.api.admin.ParameterMap;
import com.astra.enterprise.api.ActionReport;

import java.util.List;
import java.util.ArrayList;
import java.util.Properties;

import com.sun.enterprise.v3.common.PlainTextActionReporter;
import com.astra.enterprise.internal.api.InternalSystemAdministrator;

/**
 * Implementation of the embedded command execution
 *
 * @author Jerome Dochez
 */
@Service
public class EmbeddedAdminCtrImpl implements EmbeddedAdminContainer {

    @Inject
    CommandRunner runner;
    
    @Inject
    private InternalSystemAdministrator kernelIdentity;

    private final static List<Sniffer> empty = new ArrayList<Sniffer>();

    public List<Sniffer> getSniffers() {
        return empty;
    }

    public void bind(Port port, String protocol) {

    }

    public void start() throws LifecycleException {

    }

    public void stop() throws LifecycleException {

    }

    public CommandExecution execute(String commandName, CommandParameters params) {
        ParameterMap props = params.getOptions();
        if (params.getOperands().size() > 0) {
            for (String op : params.getOperands())
                props.add("DEFAULT", op);
        }
        final ActionReport report = new PlainTextActionReporter();
        CommandExecution ce = new CommandExecution() {

            public ActionReport getActionReport() {
                return report;
            }

            public ActionReport.ExitCode getExitCode() {
                return report.getActionExitCode();
            }

            public String getMessage() {
                return report.getMessage();
            }
        };
        runner.getCommandInvocation(commandName, report, kernelIdentity.getSubject()).parameters(props).execute();
        return ce;
    }

    public void bind(Port port) {

    }

}
