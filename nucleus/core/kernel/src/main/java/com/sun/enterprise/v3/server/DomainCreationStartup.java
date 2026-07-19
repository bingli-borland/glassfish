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


package com.sun.enterprise.v3.server;

import com.sun.enterprise.module.bootstrap.*;
import com.astra.enterprise.api.admin.ServerEnvironment;
import com.astra.enterprise.api.event.EventListener;
import com.astra.enterprise.api.event.EventTypes;
import com.astra.enterprise.api.event.Events;
import com.astra.enterprise.server.ServerEnvironmentImpl;
import org.jvnet.hk2.annotations.Service;

import javax.inject.Inject;
import java.util.logging.Logger;

/**
 * Created by IntelliJ IDEA.
 * User: dochez
 * Date: Sep 18, 2009
 * Time: 10:46:34 PM
 * To change this template use File | Settings | File Templates.
 */
@Service(name = "DomainCreation")
public class DomainCreationStartup implements ModuleStartup {

    @Inject
    Events events;

    @Inject
    ServerEnvironmentImpl env;

    public void setStartupContext(StartupContext startupContext) {
        //To change body of implemented methods use File | Settings | File Templates.
    }

    public void start() {
        //To change body of implemented methods use File | Settings | File Templates.
    }

    public void stop() {
        try {
            env.setStatus(ServerEnvironment.Status.stopped);
            events.send(new EventListener.Event(EventTypes.SERVER_SHUTDOWN), false);
        } catch (Exception ex) {
            Logger.getAnonymousLogger().warning(ex.getMessage());
        }
    }
}
