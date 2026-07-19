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


package com.astra.enterprise.security.services.impl;

import java.security.AccessController;

import javax.inject.Inject;
import javax.inject.Singleton;

import org.glassfish.hk2.api.Factory;
import org.glassfish.hk2.api.ServiceLocator;

import com.astra.enterprise.security.services.common.PrivilegedLookup;
import com.astra.enterprise.security.services.common.Secure;
import com.astra.enterprise.security.services.common.StateManager;
import com.astra.enterprise.security.services.common.SecurityScope;

import com.astra.enterprise.security.services.api.authentication.AuthenticationService;

import com.sun.enterprise.config.serverbeans.Domain;

/**
 * The factory of AuthenticationService instances used by the SecurityScopeContext.
 */
@Singleton
@Secure(accessPermissionName = "security/service/authentication")
public class AuthenticationServiceFactory extends ServiceFactory implements Factory<AuthenticationService> {
    
    @Inject
    private StateManager manager;

    @Inject
    private ServiceLocator serviceLocator;

    @SecurityScope
    public AuthenticationService provide() {
        String currentState = manager.getCurrent();

        // Get Service Instance
        AuthenticationService atnService = AccessController.doPrivileged( 
                new PrivilegedLookup<AuthenticationService>(
                        serviceLocator, AuthenticationService.class));

        // Get Service Configuration
        com.astra.enterprise.security.services.config.AuthenticationService atnConfiguration =
            serviceLocator.getService(com.astra.enterprise.security.services.config.AuthenticationService.class,currentState);

        // Initialize Service
        atnService.initialize(atnConfiguration);

        return atnService;
    }

    @Override
    public void dispose(AuthenticationService instance) {
    }

    /**
     * Helper function to obtain the Authentication Service configuration from the Domain.
     */
    public static com.astra.enterprise.security.services.config.AuthenticationService getAuthenticationServiceConfiguration(Domain domain) {
		com.astra.enterprise.security.services.config.AuthenticationService atnConfiguration =
        	ServiceFactory.getSecurityServiceConfiguration(
        			domain, com.astra.enterprise.security.services.config.AuthenticationService.class);
        return atnConfiguration;
	}
}
