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


package org.jvnet.hk2.config;

import org.jvnet.hk2.annotations.Contract;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import static java.lang.annotation.ElementType.TYPE;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

/**
 * Contract-like annotation used on services indicating that their lifecycle is
 * governed by the {@link Configured} bean they are associated with, and
 * configured by.
 * 
 * @author Kohsuke Kawaguchi
 * @author Jeff Trent
 */
@Contract
@Retention(RUNTIME)
@Target(TYPE)
public @interface ConfiguredBy {
  /**
   * {@link Configured} class that the component will be associated with.
   */
  Class<?> value();
}
