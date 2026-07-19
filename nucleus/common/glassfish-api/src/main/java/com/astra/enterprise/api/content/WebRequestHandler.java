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


package com.astra.enterprise.api.content;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.annotation.ElementType;

/**
 * Annotation that denote a class capable of handling
 * particular URL patterns. The definition of handling
 * is loose in this particular context as it can be
 * file servicing, or any other type of behaviour. The
 * type of handling the annotated class will usually be
 * defined by an interface the class implements
 *
 * @see {link:FileServer} 
 *
 * @author Jerome Dochez
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface WebRequestHandler {
    /**
     * Returns the URL pattern for URL request this class
     * is capable of handling.
     * @return URL pattern
     */
    public String urlPattern() default "";
}
