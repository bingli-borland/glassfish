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
import static java.lang.annotation.ElementType.METHOD;
import java.lang.annotation.Retention;
import static java.lang.annotation.RetentionPolicy.RUNTIME;
import java.lang.annotation.Target;

import org.glassfish.external.arc.Taxonomy;
import org.glassfish.external.arc.Stability;

/**
    Annotation used to generate MBeanInfo using a Java interface.
   @author Lloyd Chambers
 */
@Retention(RUNTIME)
@Documented
@Target({METHOD})
@Taxonomy(stability = Stability.NOT_AN_INTERFACE)
public @interface ManagedAttribute {
}







