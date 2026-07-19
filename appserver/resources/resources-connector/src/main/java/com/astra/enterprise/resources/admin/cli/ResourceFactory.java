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


package com.astra.enterprise.resources.admin.cli;

import com.astra.enterprise.api.I18n;
import org.glassfish.hk2.api.IterableProvider;
import com.astra.enterprise.resources.api.Resource;

import org.jvnet.hk2.annotations.Service;
import org.glassfish.hk2.api.PerLookup;

import javax.inject.Inject;
import javax.inject.Provider;

/**
 *
 * @author PRASHANTH ABBAGANI
 * 
 * Factory class which returns the appropriate ResourceManager
 */
@Service(name="resource-factory")
@PerLookup
@I18n("add.resources")
public class ResourceFactory {

    @Inject
    private IterableProvider<ResourceManager> resourceManagers;

    public ResourceManager getResourceManager(Resource resource) {
        String resourceType = resource.getType();

        ResourceManager resourceManager = null;

        for (ResourceManager rm : resourceManagers) {
            if ((rm.getResourceType()).equals(resourceType)) {
                resourceManager = rm;
                break;
            }
        }

        return resourceManager;
    }
    
}
