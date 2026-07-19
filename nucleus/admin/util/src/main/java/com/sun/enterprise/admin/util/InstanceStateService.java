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


package com.sun.enterprise.admin.util;


import com.sun.enterprise.config.serverbeans.Server;
import com.astra.enterprise.api.admin.InstanceCommand;
import com.astra.enterprise.api.admin.InstanceCommandResult;
import com.astra.enterprise.api.admin.InstanceState;
import com.astra.enterprise.api.admin.ParameterMap;
import org.jvnet.hk2.annotations.Contract;

import java.util.List;
import java.util.concurrent.Future;


/**
 * Interface for service that parses the instance state file.
 *
 * @author Vijay Ramachandran
 */
@Contract
public interface InstanceStateService {

    public void addServerToStateService(String instanceName);

    public void addFailedCommandToInstance(String instance, String cmd, ParameterMap params);

    public void removeFailedCommandsForInstance(String instance);

    public InstanceState.StateType getState(String instanceName);

    public List<String> getFailedCommands(String instanceName);

    public InstanceState.StateType setState(String name, InstanceState.StateType newState, boolean force);

    public void removeInstanceFromStateService(String name);

    public Future<InstanceCommandResult> submitJob(Server server, InstanceCommand ice, InstanceCommandResult r);
}
