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


package com.astra.enterprise.admin.rest;

import com.sun.enterprise.util.LocalStringManagerImpl;
import javax.inject.Inject;
import org.glassfish.hk2.api.PostConstruct;
import org.glassfish.hk2.api.PreDestroy;
import org.glassfish.hk2.api.ServiceLocator;
import com.astra.enterprise.internal.api.LocalPassword;
import com.astra.enterprise.internal.api.RestInterfaceUID;
import com.astra.enterprise.server.ServerEnvironmentImpl;
import org.jvnet.hk2.annotations.Service;

/**
 * @author Ludovic Champenois ludo@dev.java.net
 * @author Rajeshwar Patil
 */
@Service
public class RestService implements PostConstruct, PreDestroy, RestInterfaceUID {

    @Inject
    private ServiceLocator habitat;

    @Inject
    com.sun.enterprise.config.serverbeans.Domain domain;

    @Inject
    com.astra.enterprise.flashlight.MonitoringRuntimeDataRegistry monitoringRegistry;

    @Inject
    ServerEnvironmentImpl env;

    @Inject
    LocalPassword localPassword;

    public final static LocalStringManagerImpl localStrings =
            new LocalStringManagerImpl(RestService.class);

    @Override
    public void postConstruct() {
        //events.register(this);
    //    logger.fine(localStrings.getLocalString("rest.service.initialization",
    //            "Initializing REST interface support"));

    }

    @Override
    public void preDestroy() {
    }

    @Override
    public String getUID() {
        if (_uid == null) {
            _uid = localPassword.getLocalPassword();
        }
        return _uid;
    }

    public static String getRestUID() {
        return _uid;
    }

    private static String _uid;
}
