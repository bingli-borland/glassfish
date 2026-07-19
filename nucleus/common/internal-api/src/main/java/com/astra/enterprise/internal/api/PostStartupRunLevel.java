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

import static java.lang.annotation.ElementType.TYPE;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import org.glassfish.hk2.runlevel.RunLevel;

/**
 * The meta annotation representing the {@link PostStartup} RunLevel.
 * 
 * @author Jeff Trent
 * @see {@link RunLevelService} in Hk2
 */
@Retention(RUNTIME)
@Target(TYPE)
@Inherited
@RunLevel(20)
public @interface PostStartupRunLevel {
    public static final int VAL = 20;
}
