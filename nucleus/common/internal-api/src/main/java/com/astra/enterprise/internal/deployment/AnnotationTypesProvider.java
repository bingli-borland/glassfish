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


package com.astra.enterprise.internal.deployment;

import org.jvnet.hk2.annotations.Contract;

import java.lang.annotation.Annotation;

/**
 * Defines a pluggability facility to retrieve annotation types from various
 * containers.
 */
@Contract
public interface AnnotationTypesProvider {

    public Class<? extends Annotation>[] getAnnotationTypes();

    public Class getType(String typename) throws ClassNotFoundException;
    
}
