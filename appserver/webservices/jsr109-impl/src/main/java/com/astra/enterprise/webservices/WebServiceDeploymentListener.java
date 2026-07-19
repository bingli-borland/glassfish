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


package com.astra.enterprise.webservices;

import com.sun.enterprise.deployment.WebServiceEndpoint;

/**
 * Listener, which is interested in intercepting web services
 * deployment/undeployment
 * 
 * @author Alexey Stashok
 */
public interface WebServiceDeploymentListener {
    public void onDeployed(WebServiceEndpoint endpoint);
    public void onUndeployed(WebServiceEndpoint endpoint);
}
