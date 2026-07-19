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


package com.astra.enterprise.api;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import com.astra.enterprise.api.admin.CommandAspect;

/**
 * Admin Command implementations can use this annotation to indicate asynchronous
 * execution of their logic.
 *
 * @author Jerome Dochez
 * 
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@CommandAspect(AsyncImpl.class)
public @interface Async {

    int priority() default Thread.NORM_PRIORITY;
}
