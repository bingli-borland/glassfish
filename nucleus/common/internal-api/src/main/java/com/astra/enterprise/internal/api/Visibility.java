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


package com.astra.enterprise.internal.api;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/**
 * Defines a component visibility.
 *
 * Sometimes it is interesting to segragate items of the same kind that are meant
 * to be public or visible to the users. For instance some commands, might be
 * private to glassfish administration.
 *
 * @author Jerome Dochez
 */
@Retention(RetentionPolicy.RUNTIME)
public @interface Visibility {
    Class<? extends Privacy> value();
}
