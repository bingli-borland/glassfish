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
import org.jvnet.hk2.annotations.Contract;

/**
 * Any property for which help text needs to be specified should be marked with this annotation.  The help text will be
 * calculated and returned as part of the OPTIONS response.
 * @author jdlee
 */
@Qualifier
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.FIELD, ElementType.PARAMETER})
public @interface HelpText {
    /**
     * The name of the resource bundle from which to retrieve the help text
     * @return
     */
    String bundle();
    /**
     * The key in the bundle for the help text
     * @return
     */
    String key();
}
