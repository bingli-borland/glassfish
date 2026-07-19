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

import static java.lang.annotation.ElementType.METHOD;
import static java.lang.annotation.ElementType.TYPE;
import static java.lang.annotation.RetentionPolicy.RUNTIME;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import javax.inject.Scope;

import org.glassfish.hk2.api.Proxiable;

/**
 * Scope used by security services that enables a flexible binding to service instances.
 */
@Retention(RUNTIME)
@Scope
// @Proxiable MUST be added back in later once we understand why cglib is having problems
@Target({ TYPE, METHOD })
public @interface SecurityScope {
}
