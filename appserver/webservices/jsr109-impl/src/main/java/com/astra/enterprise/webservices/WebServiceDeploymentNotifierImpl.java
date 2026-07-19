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
import java.util.Collection;
import java.util.concurrent.CopyOnWriteArraySet;

/**
 * {@link WebServiceDeploymentNotifier} notifier implementation.
 * 
 * @author Alexey Stashok
 */
public final class WebServiceDeploymentNotifierImpl implements WebServiceDeploymentNotifier {
    private final Collection<WebServiceDeploymentListener> listeners =
            new CopyOnWriteArraySet<WebServiceDeploymentListener>();

    public void addListener(WebServiceDeploymentListener listener) {
        listeners.add(listener);
    }

    public void removeListener(WebServiceDeploymentListener listener) {
        listeners.remove(listener);
    }

    public void notifyDeployed(WebServiceEndpoint nextEndpoint) {
        for(WebServiceDeploymentListener listener : listeners) {
            listener.onDeployed(nextEndpoint);
        }
    }

    public void notifyUndeployed(WebServiceEndpoint nextEndpoint) {
        for(WebServiceDeploymentListener listener : listeners) {
            listener.onUndeployed(nextEndpoint);
        }
    }

}
