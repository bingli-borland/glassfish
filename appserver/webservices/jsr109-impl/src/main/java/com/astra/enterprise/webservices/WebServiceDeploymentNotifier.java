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
 * Notifies {@link WebServiceDeployerListener}s about web service deployment/undeployment
 * 
 * @author Alexey Stashok
 */
public interface WebServiceDeploymentNotifier {
    public void addListener(WebServiceDeploymentListener listener);
    public void removeListener(WebServiceDeploymentListener listener);

    public void notifyDeployed(WebServiceEndpoint nextEndpoint);
    public void notifyUndeployed(WebServiceEndpoint nextEndpoint);
}
