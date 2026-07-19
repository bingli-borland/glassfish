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


package com.astra.enterprise.deployment.client;

/**
 * This factory is for retrieving an implementation instance of DeploymentFacility.
 * <p>
 * Currently is returns only a remote implementation.  The local implementation
 * cannot/should not be referenced from here due to module dependencies.  The
 * local implementation refers to classes that are loaded into the DAS, classes
 * which are not present in a remote deployment client and therefore should not
 * be referenced from remote clients.
 */
public class DeploymentFacilityFactory {

    
    public static DeploymentFacility getDeploymentFacility() {
        return new RemoteDeploymentFacility();
    }
}
