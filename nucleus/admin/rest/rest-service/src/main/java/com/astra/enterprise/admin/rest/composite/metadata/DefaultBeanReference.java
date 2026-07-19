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


package com.astra.enterprise.admin.rest.composite.metadata;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import javax.inject.Qualifier;

/**
 * Often a REST model mirrors/wraps an mbean, descriptor bean or config bean.
 * These beans have annotations and javadoc tags that contain information
 * (like descriptions and legal values) that should apply to the corresponding
 * REST model properties.
 *
 * Add this annotation to a model class to indicate the default
 * mbean / descriptor bean / config bean that its properties mirror.
 *
 * @author tmoreau
 */
@Qualifier
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface DefaultBeanReference {
  String bean();
}
