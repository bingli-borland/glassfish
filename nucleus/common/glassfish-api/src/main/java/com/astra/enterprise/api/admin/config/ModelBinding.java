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


package com.astra.enterprise.api.admin.config;

import java.lang.annotation.*;

/**
 * Defines a binding to a model class, used to retrieve metadata about this
 * model.
 *
 */
@Documented
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface ModelBinding {
    /**
     * returns the model the annotated type is bound to
     *
     * @return the model type
     */
    public Class<?> type();

    /**
     * Returns the getter method name defined on the {@link com.astra.enterprise.api.admin.config.ModelBinding#type()}
     * type annotated with model information like {@link org.jvnet.hk2.config.Attribute}
     *
     * @return the type getter method name
     */
    public String getterMethodName();
}
