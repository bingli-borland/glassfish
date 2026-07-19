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


package com.astra.enterprise.api.admin;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.annotation.ElementType;

/**
 * A marker annotation for annotations that indicate that an AdminCommand
 * functionality is to be extended in a certain way. The aspect implementation
 * is provided by a CommandAspectImpl service that is named with the name of the
 * annotation.
 * 
 * See empty CommandAspectBase implementation to extend and @Async annotation
 * for an example of how this is used.
 * 
 * @author andriy.zhdanov
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.ANNOTATION_TYPE)
public @interface CommandAspect {
    Class<? extends CommandAspectImpl> value();
}
