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


package com.sun.enterprise.deployment.io;

import org.glassfish.hk2.api.Metadata;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import javax.inject.Qualifier;

import static java.lang.annotation.RetentionPolicy.RUNTIME;

/**
 * Normally goes with {@link org.jvnet.hk2.annotations.Service} annotation,
 * and this annotation must be placed on a class that extends
 * {@link com.sun.enterprise.deployment.io.ConfigurationDeploymentDescriptorFile}.
 */
@Qualifier
@Retention(RUNTIME)
@Target(ElementType.TYPE)
public @interface ConfigurationDeploymentDescriptorFileFor {
    /** Used as the metadata key */
    public final static String DESCRIPTOR_FOR = "DescriptorFor";
    
    /**
     * the value of the annotation should represent the area 
     * this configuration deployment descriptor file is for
     */
    @Metadata(DESCRIPTOR_FOR)
    String value();
}
