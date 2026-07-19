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


package com.astra.enterprise.resourcebase.resources.api;

import org.glassfish.hk2.api.Metadata;

import javax.inject.Qualifier;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.RetentionPolicy.RUNTIME;

/**
 *
 * @author Jagadish Ramu
 */
@Qualifier
@Retention(RUNTIME)
@Target(ElementType.TYPE)
public @interface ResourceDeployerInfo {
    @Metadata(com.astra.enterprise.resourcebase.resources.util.ResourceManagerFactory.METADATA_KEY)
    Class<?> value();
    
    Class<? extends ResourceDeployerValidator> validator() default
    	com.astra.enterprise.resourcebase.resources.api.DefaultResourceDeployerValidator.class;
}
