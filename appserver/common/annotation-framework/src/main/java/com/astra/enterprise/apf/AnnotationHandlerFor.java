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


package com.astra.enterprise.apf;

import org.glassfish.hk2.api.Metadata;
import org.jvnet.hk2.annotations.Service;

import java.lang.annotation.Annotation;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import javax.inject.Qualifier;

import static java.lang.annotation.RetentionPolicy.RUNTIME;

/**
 * Normally goes with {@link Service} annotation, and this annotation must be placed
 * on a class that implements {@link AnnotationHandler}.
 *
 * @author sanjeeb.sahoo@oracle.com
 */
@Retention(RUNTIME)
@Target(ElementType.TYPE)
@Qualifier
public @interface AnnotationHandlerFor {
    @Metadata(AnnotationHandler.ANNOTATION_HANDLER_METADATA)
    Class<? extends Annotation> value();
}
