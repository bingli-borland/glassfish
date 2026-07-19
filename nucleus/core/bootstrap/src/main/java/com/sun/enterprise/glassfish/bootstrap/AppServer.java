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


package com.sun.enterprise.glassfish.bootstrap;

import org.glassfish.hk2.api.Proxiable;

import javax.inject.Scope;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.METHOD;
import static java.lang.annotation.ElementType.TYPE;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

/**
 * AppServer is the scope for objects whose life cycles are tied to the life cycle of the application server.  They
 * are created when the application server is created and they are destroyed when the application server is destroyed.
 *
 * @author j.j.snyder
 */
@Documented
@Retention(RUNTIME)
@Scope
@Target( { TYPE, METHOD })
@Proxiable
public @interface AppServer {
}
