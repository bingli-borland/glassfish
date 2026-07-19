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


package com.astra.enterprise.security.services.spi.authorization;

import java.util.List;

import com.astra.enterprise.security.services.api.authorization.AzAttributeResolver;
import com.astra.enterprise.security.services.api.authorization.AzEnvironment;
import com.astra.enterprise.security.services.api.authorization.AzResource;
import com.astra.enterprise.security.services.api.authorization.AzSubject;
import com.astra.enterprise.security.services.api.authorization.RoleMappingService;
import com.astra.enterprise.security.services.spi.SecurityProvider;

import org.jvnet.hk2.annotations.Contract;

/**
 * <code>RoleMappingProvider</code> instances are used by the
 * <code>{@link com.astra.enterprise.security.services.api.authorization.RoleMappingService}</code>
 * to evaluate role policy conditions.
 * 
 * The security provider is part of a plug-in mechanism which allows decisions
 * to be handled by a configured implementation.
 */
@Contract
public interface RoleMappingProvider extends SecurityProvider {

	/**
	 * Determine whether the user (<code>AzSubject</code>) has the indicated role
	 * for a given resource (<code>AzResource</code>) and application context.
	 *
	 * @param appContext The application context for the query (can be null).
	 * @param subject The target <code>Subject</code>.
	 * @param resource The <code>URI</code> resource for the query.
	 * @param role The target role.
	 * @param environment The attributes collection representing the environment.
	 * @param attributeResolvers The ordered list of attribute resolvers.
	 *
	 * @see {@link com.astra.enterprise.security.services.api.authorization.RoleMappingService#isUserInRole(String, AzSubject, AzResource, String)}
	 */
	public boolean isUserInRole(String appContext,
			AzSubject subject,
			AzResource resource,
			String role,
			AzEnvironment environment,
			List<AzAttributeResolver> attributeResolvers);

	/**
	 * Find an existing <code>RoleDeploymentContext</code>, or create a new one if one does not
	 * already exist for the specified application context. 
	 *
	 * @param appContext The application context for which the <code>RoleDeploymentContext</code> is desired.
	 * 
	 * @see {@link com.astra.enterprise.security.services.api.authorization.RoleMappingService#findOrCreateDeploymentContext(String)}
	 */
	public RoleMappingService.RoleDeploymentContext findOrCreateDeploymentContext(String appContext);
}
