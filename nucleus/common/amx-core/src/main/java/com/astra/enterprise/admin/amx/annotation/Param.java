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


package com.astra.enterprise.admin.amx.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import static java.lang.annotation.ElementType.*;

import org.glassfish.external.arc.Taxonomy;
import org.glassfish.external.arc.Stability;

/**
 * Annotates the paramete rof a method.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target({PARAMETER, LOCAL_VARIABLE, FIELD})
@Taxonomy(stability = Stability.NOT_AN_INTERFACE)
@Documented
public @interface Param {
    public String name();
    
    /** true if null may be passed */
    public boolean optional() default false;
}







