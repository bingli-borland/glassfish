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

import com.sun.enterprise.module.ModulesRegistry;
import com.astra.enterprise.api.*;
import com.astra.enterprise.api.admin.*;
import javax.inject.Inject;
import com.sun.enterprise.v3.admin.RestartServer;
import com.sun.enterprise.v3.admin.RestartServer;


import org.jvnet.hk2.annotations.Service;
import org.glassfish.hk2.api.PerLookup;

/**
 *
 * @author bnevins
 */
@Service(name = "_restart-instance")
@PerLookup
@CommandLock(CommandLock.LockType.NONE) // allow restart always
@Async
@I18n("restart.instance.command")
@ExecuteOn(RuntimeType.INSTANCE)
public class RestartInstanceInstanceCommand extends RestartServer implements AdminCommand {

    @Inject
    ModulesRegistry registry;
    @Inject
    private ServerEnvironment env;
    // no default value!  We use the Boolean as a tri-state.
    @Param(name = "debug", optional = true)
    private Boolean debug;

    @Override
    public void execute(AdminCommandContext context) {
        if (!env.isInstance()) {
            String msg = Strings.get("restart.instance.notInstance",
                    env.getRuntimeType().toString());

            context.getLogger().warning(msg);
            return;
        }
        setRegistry(registry);
        setServerName(env.getInstanceName());

        if (debug != null)
            setDebug(debug);

        doExecute(context);
    }
}
