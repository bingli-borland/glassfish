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
import static java.lang.annotation.RetentionPolicy.RUNTIME;
import java.lang.annotation.Target;
import javax.management.MBeanOperationInfo;
import static java.lang.annotation.ElementType.METHOD;

import org.glassfish.external.arc.Taxonomy;
import org.glassfish.external.arc.Stability;

/**
    Annotation used to generate MBeanInfo using a Java interface.
   @author Lloyd Chambers
 */
@Retention(RUNTIME)
@Target({METHOD})
@Documented
@Taxonomy(stability = Stability.NOT_AN_INTERFACE)
public @interface ManagedOperation {
    public int impact() default MBeanOperationInfo.UNKNOWN;
}





