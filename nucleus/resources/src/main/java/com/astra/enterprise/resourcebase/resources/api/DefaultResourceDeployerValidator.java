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


package com.astra.enterprise.resourcebase.resources.api;

import com.sun.enterprise.config.serverbeans.Resource;
import org.jvnet.hk2.annotations.Service;

import javax.inject.Singleton;

@Service
@Singleton
public class DefaultResourceDeployerValidator implements
        ResourceDeployerValidator {

    @Override
    public boolean isEnabledLocally(Resource res) {
        return false;
    }

    @Override
    public boolean isDeployedLocally(Resource resource) {
        return false;
    }
}
