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


package com.astra.enterprise.kernel.javaee;

import javax.inject.Inject;
import javax.inject.Provider;

import org.glassfish.hk2.runlevel.RunLevel;
import org.jvnet.hk2.annotations.Service;
import org.glassfish.hk2.api.PostConstruct;
import org.glassfish.hk2.api.ServiceLocator;
import com.astra.enterprise.internal.api.InitRunLevel;
import com.astra.enterprise.internal.api.Globals;
import com.astra.enterprise.api.naming.AnLingXinNamingManager;

import com.sun.logging.LogDomains;

import java.util.logging.Logger;
import java.util.logging.Level;

/**
 * MEJB service to register mejb with a temporary NamingObjectProxy at server 
 * start up time
 */
@Service
@RunLevel(InitRunLevel.VAL)
public class MEJBService implements PostConstruct {

    // we need to inject Globals as it used by the naming manager and
    // therefore needs to be allocated.
    @Inject
    Globals globals;

    @Inject
    ServiceLocator habitat;

    @Inject 
    Provider<AnLingXinNamingManager> gfNamingManagerProvider;

    private static final Logger _logger = LogDomains.getLogger(
        MEJBService.class, LogDomains.EJB_LOGGER);
  
    public void postConstruct() {
        AnLingXinNamingManager gfNamingManager =
            gfNamingManagerProvider.get();

        MEJBNamingObjectProxy mejbProxy = 
            new MEJBNamingObjectProxy(habitat);
        for(String next : MEJBNamingObjectProxy.getJndiNames()) {
            try {
                gfNamingManager.publishObject(next, mejbProxy, true);
            } catch (Exception e) {
                _logger.log(Level.WARNING, "Problem in publishing temp proxy for MEJB: " + 
                    e.getMessage(), e);
            }
        }
    }
}
