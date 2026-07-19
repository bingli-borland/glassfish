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
 * Many, if not all, <code>RestModel</code> instances will expose properties that mirror similarly-named properties on
 * <code>ConfigBean</code>s in another module. In such instances, it is undesirable that metadata (e.g., default values,
 * min/max, etc) be repeated. This annotation allows a model author to refer to the property on the related
 * <code>ConfigBean</code> from which the system should pull metadata.
 * @author jdlee
 */
@Qualifier
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface AttributeReference {
    String bean() default "";
    String attribute() default "";
}
