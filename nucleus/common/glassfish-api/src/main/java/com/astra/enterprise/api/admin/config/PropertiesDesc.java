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


package com.astra.enterprise.api.admin.config;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import java.lang.annotation.Documented;

import static java.lang.annotation.ElementType.METHOD;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

/**
 * Annotation that holds an array of {@link PropertyDesc} for properties eg {@link org.jvnet.hk2.config.types.Property}.
 * Needed because it's not otherwise possible to have more than one annotation of the same type.
 */
@Retention(RUNTIME)
@Target({METHOD})
@Documented
public @interface PropertiesDesc {
    /** name of the property */
    PropertyDesc[] props();
    
    /** returns true if these describe &lt;system-property> */
    boolean systemProperties() default false;
}

