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


package org.jvnet.hk2.config;

import static java.lang.annotation.ElementType.METHOD;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

/**
 * This annotation may be placed on one String method of an annotation marked with
 * {@link GenerateServiceFromMethod} to indicate that this method contains the name
 * the service should take.
 * 
 * @author jwells
 *
 */
@Documented
@Retention(RUNTIME)
@Target( METHOD )
public @interface GeneratedServiceName {
}
