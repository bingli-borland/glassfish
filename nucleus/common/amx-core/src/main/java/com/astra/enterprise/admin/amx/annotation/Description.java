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


import org.glassfish.external.arc.Taxonomy;
import org.glassfish.external.arc.Stability;

/**
   @author Lloyd Chambers
 */
@Retention(RetentionPolicy.RUNTIME)
// target of anything
@Taxonomy(stability = Stability.NOT_AN_INTERFACE)
@Documented
public @interface Description {
    public String value() default "";
}







