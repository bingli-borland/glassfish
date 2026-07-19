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

import java.util.LinkedList;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.inject.Inject;

import com.astra.enterprise.api.StartupRunLevel;
import org.glassfish.hk2.api.ServiceHandle;
import org.glassfish.hk2.api.ServiceLocator;
import org.glassfish.hk2.runlevel.RunLevel;
import org.glassfish.hk2.utilities.BuilderHelper;
import org.jvnet.hk2.annotations.Service;

/**
 * This service is here to start fighterfish if it is available.  This
 * is done to maintain fighterfish compatibility with older versions
 * of glassfish
 * 
 * @author jwells
 *
 */
@Service
@RunLevel(value=StartupRunLevel.VAL, mode=RunLevel.RUNLEVEL_MODE_NON_VALIDATING)
public class FighterFishStartupService {
    private final static String FIGHTERFISH_START_SERVICE = "com.astra.enterprise.osgijpa.extension.JPAStartupService";
    
    @Inject
    private ServiceLocator locator;
    
    private List<ServiceHandle<?>> fighterFishHandles;
    
    @SuppressWarnings("unused")
    @PostConstruct
    private void postConstruct() {
        fighterFishHandles = locator.getAllServiceHandles(
                BuilderHelper.createContractFilter(FIGHTERFISH_START_SERVICE));
        
        for (ServiceHandle<?> fighterFishHandle : fighterFishHandles) {
            fighterFishHandle.getService();
        }
        
    }
    
    @SuppressWarnings("unused")
    @PreDestroy
    private void preDestroy() {
        if (fighterFishHandles == null) return;
        
        List<ServiceHandle<?>> localHandles = new LinkedList<ServiceHandle<?>>(fighterFishHandles);
        fighterFishHandles.clear();
        
        for (ServiceHandle<?> handle : localHandles) {
            handle.destroy();
        }
    }

}
