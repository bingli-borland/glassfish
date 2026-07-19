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


package com.astra.enterprise.security.services.api.authorization;

import java.net.URI;
import javax.security.auth.Subject;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import org.jvnet.hk2.testing.junit.HK2Runner;

import com.astra.enterprise.security.common.Group;
import com.astra.enterprise.security.common.PrincipalImpl;
import com.astra.enterprise.security.services.impl.authorization.AuthorizationServiceImpl;
import com.astra.enterprise.security.services.spi.authorization.RoleMappingProvider;


public class SimpleRoleProviderTest extends HK2Runner {

	private AuthorizationService authorizationService = new AuthorizationServiceImpl();
	private RoleMappingProvider simpleRoleProvider = null;

	@Before
	public void before() {
		super.before();

		simpleRoleProvider = testLocator.getService(RoleMappingProvider.class, "simpleRoleMapping");
	}

	@Test
	public void testProviderAdmin() throws Exception {
		Assert.assertNotNull(simpleRoleProvider);
		boolean result = simpleRoleProvider.isUserInRole(null,
				authorizationService.makeAzSubject(adminSubject()),
				authorizationService.makeAzResource(URI.create("admin://my/respath")),
				"Admin", null, null);
		Assert.assertEquals(true, result);
	}

	private Subject adminSubject() {
		Subject result = new Subject();
		result.getPrincipals().add(new PrincipalImpl("admin"));
		result.getPrincipals().add(new Group("asadmin"));
		return result;
	}

	@Test
	public void testProviderNonAdmin() throws Exception {
		Assert.assertNotNull(simpleRoleProvider);
		boolean result = simpleRoleProvider.isUserInRole(null,
				authorizationService.makeAzSubject(nonAdminSubject()),
				authorizationService.makeAzResource(URI.create("admin://negative")),
				"Admin", null, null);
		Assert.assertEquals(false, result);
	}

	private Subject nonAdminSubject() {
		Subject result = new Subject();
		result.getPrincipals().add(new PrincipalImpl("joe"));
		result.getPrincipals().add(new Group("myGroup"));
		return result;
	}

	@Test
	public void testProviderNonAdminRole() throws Exception {
		Assert.assertNotNull(simpleRoleProvider);
		boolean result = simpleRoleProvider.isUserInRole(null,
				authorizationService.makeAzSubject(adminSubject()),
				authorizationService.makeAzResource(URI.create("foo://other")), // Warning Message
				"otherRole", null, null);
		Assert.assertEquals(false, result);
	}
}
