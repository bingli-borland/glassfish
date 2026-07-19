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
 * Used to indicate what units a scalar property has (e.g. that a long property holds bytes)
 *
 * @author tmoreau
 */
@Qualifier
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface Units {
  public static final String SECONDS = "seconds";
  public static final String MINUTES = "minutes";
  public static final String HOURS = "hours";
  public static final String MILLISECONDS = "milliseconds";
  public static final String BYTES = "bytes";
  public static final String KILOBYTES = "kilobytes";
  public static final String MEGABYTES = "megabytes";
  public static final String DATE = "date";
  public static final String PERCENT = "percent";
  String units();
}
