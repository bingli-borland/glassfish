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


package com.astra.enterprise.security.services.common;

import static java.lang.annotation.ElementType.TYPE;
import static java.lang.annotation.RetentionPolicy.RUNTIME;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import javax.inject.Qualifier;
import org.glassfish.hk2.api.Metadata;

/**
 * Qualifier used to enable a security check at the point of service injection or lookup.
 * Security Services, which are to protected against unqualified injection/look-up, should be annotated as something below
 *   e.g.,   @Secure(accessPermissionName = "security/service/<service-type>/<some-specific-name>")
 *   
 * Any caller which injects or looks up the protected security service, the caller's jar/class should be granted the following policy
 *   e.g.,  
 *     grant codeBase "file:<path>/<to>/<caller-jar>" {
 *         permission com.astra.enterprise.security.services.common.SecureServiceAccessPermission "security/service/<service-type>/<some-specific-name>";
 *     };
 *
 */
@Retention(RUNTIME)
@Qualifier
@Inherited
@Target({ TYPE })
public @interface Secure {
	
	public static final String NAME = "accessPermissionName";
	
	public static final String PERMISSION_NAME_PREFIX = "security/service/";
	
    public static final String DEFAULT_PERM_NAME = PERMISSION_NAME_PREFIX + "default";

	/**
	 * the permission name to be protected
	 * if the accessPermissionName is not specified, a default value of "security/service/default" is used.
	 * @return name of the protected HK2 service
	 */	
	@Metadata(NAME)
	public String accessPermissionName();

	
}
