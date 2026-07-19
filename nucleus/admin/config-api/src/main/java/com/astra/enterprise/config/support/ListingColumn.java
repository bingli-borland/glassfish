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


package com.astra.enterprise.config.support;

import com.astra.enterprise.api.I18n;
import org.jvnet.hk2.config.GenerateServiceFromMethod;
import org.jvnet.hk2.config.GeneratedServiceName;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.RetentionPolicy.RUNTIME;

/**
 * List command column annotation.
 *
 * This annotation works with the Listing annotation to provide additional 
 * information about columns in the output. The annotation can be placed on 
 * any method that takes no arguments and returns a type that can be converted to
 * a String, including DuckTyped methods.
 * 
 * @author Tom Mueller
 */
@Retention(RUNTIME)
@Target(ElementType.METHOD)
public @interface ListingColumn {
    /** 
     * Determines the order of the columns from left to right. The "key" attribute
     * is assigned order value 0. Higher order values are for columns further
     * to the right. 
     */
    int order() default GenericListCommand.ColumnInfo.NONKEY_ORDER;
    
    /**
     * Returns the header for the column.  The calculate dvalue is the method
     * name converted to XML form, e.g., getSomeAttr is SOME-ATTR
     */
    String header() default ""; 
     
    /**
     * Determines whether a column should be excluded from the output. The default
     * is false. 
     */
    boolean exclude() default false;
    
    /** 
     * Determines whether a column should be included in the --long output by
     * default.  The default is true.
     */
    boolean inLongByDefault() default true;
}
