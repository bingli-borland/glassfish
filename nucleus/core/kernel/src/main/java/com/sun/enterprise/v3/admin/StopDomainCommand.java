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


package com.sun.enterprise.v3.admin;

import com.sun.enterprise.module.ModulesRegistry;
import com.sun.enterprise.util.LocalStringManagerImpl;
import com.astra.enterprise.api.Async;
import com.astra.enterprise.api.I18n;
import com.astra.enterprise.api.Param;
import com.astra.enterprise.api.admin.*;
import javax.inject.Inject;
import org.jvnet.hk2.annotations.Service;

import org.glassfish.hk2.api.PerLookup;
import org.glassfish.hk2.api.ServiceLocator;

/**
 * AdminCommand to stop the domain execution which mean shuting down the application
 * server.
 *
 * @author Jerome Dochez
 */
@Service(name = "stop-domain")
@PerLookup
@CommandLock(CommandLock.LockType.NONE)
@Async
@I18n("stop.domain.command")
@AccessRequired(resource="domain", action="stop")
@ExecuteOn(RuntimeType.DAS)
public class StopDomainCommand extends StopServer implements AdminCommand {

    final private static LocalStringManagerImpl localStrings = new LocalStringManagerImpl(StopDomainCommand.class);
    @Inject
    ServiceLocator habitat;
    @Inject
    ServerEnvironment env;
    @Param(optional = true, defaultValue = "true")
    Boolean force;

    /**
     * Shutdown of the application server : 
     *
     * All running services are stopped. 
     * LookupManager is flushed.
     */
    public void execute(AdminCommandContext context) {

        if (!env.isDas()) {
            // This command is asynchronous.  We can't return anything so we just
            // log the error and return
            String msg = localStrings.getLocalString("stop.domain.notDas",
                    "stop-domain only works with domains, this is a {0}",
                    env.getRuntimeType().toString());

            context.getLogger().warning(msg);
            return;
        }

        doExecute(habitat, env, force);
    }
}
