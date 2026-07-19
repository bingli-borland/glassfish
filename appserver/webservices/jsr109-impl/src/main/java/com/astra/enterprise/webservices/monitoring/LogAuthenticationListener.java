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


package com.astra.enterprise.webservices.monitoring;

import java.security.Principal;
import java.util.logging.Logger;
import java.util.logging.Level;

import com.sun.enterprise.deployment.BundleDescriptor;
import com.sun.enterprise.deployment.util.DOLUtils;
import com.astra.enterprise.webservices.LogUtils;

/**
 * Log all authentication successes and failures.
 *
 * @author Jerome Dochez
 */
public class LogAuthenticationListener implements AuthenticationListener {
    
    private static final Logger logger = LogUtils.getLogger();
    
    
    /** Creates a new instance of LogAuthenticationListener */
    public LogAuthenticationListener() {
    }
    
    /**
     * notification that a user properly authenticated while making 
     * a web service invocation.
     */
    public void authSucess(BundleDescriptor bundleDesc, Endpoint endpoint, Principal principal) {
        if (DOLUtils.ejbType().equals(bundleDesc.getModuleType())) {
            if (logger.isLoggable(Level.FINER)) {
                logger.log(Level.FINER, LogUtils.AUTHENTICATION_SUCCESS,
                        new Object[] {endpoint.getEndpointSelector(),
                            bundleDesc.getModuleID(), "ejb module"});
            }
        } else {
            if (logger.isLoggable(Level.FINER)) {
                logger.log(Level.FINER, LogUtils.AUTHENTICATION_SUCCESS,
                        new Object[] {endpoint.getEndpointSelector(),
                            bundleDesc.getModuleID(), "web app"});
            }
        }
    }
    
    /**
     * notification that a user authentication attempt has failed.
     * @param endpoint the endpoint selector 
     * @param principal Optional principal that failed
     */
    public void authFailure(BundleDescriptor bundleDesc, Endpoint endpoint, Principal principal) {
        if (DOLUtils.ejbType().equals(bundleDesc.getModuleType())) {
            if (logger.isLoggable(Level.FINE)) {
                logger.log(Level.FINE, LogUtils.AUTHENTICATION_FAILURE,
                        new Object[] {endpoint.getEndpointSelector(),
                            bundleDesc.getModuleID(), "ejb module"});
            }
        } else {
            if (logger.isLoggable(Level.FINE)) {
                logger.log(Level.FINE, LogUtils.AUTHENTICATION_FAILURE,
                        new Object[] {endpoint.getEndpointSelector(),
                            bundleDesc.getModuleID(), "web app"});
            }
        }
    }
}
