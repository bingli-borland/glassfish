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


package com.sun.enterprise.tools.classmodel;

public class Constants {

  /**
   * This is the target inhabitants file built.
   * <p>
   * Passed as a system property.
   */
  public static final String PARAM_INHABITANT_TARGET_FILE = "inhabitants.target.file";
  
  /**
   * This is the source inhabitants file read.
   * <p>
   * Passed as a system property.
   */
  public static final String PARAM_INHABITANT_SOURCE_FILE = "inhabitants.source.file";
  
  /**
   * This is the source files (jars | directories) to introspect and build a habitat for. 
   * <p>
   * Passed as a system property.
   */
  public static final String PARAM_INHABITANTS_SOURCE_FILES = "inhabitants.source.files";
  
  /**
   * This is the working classpath the introspection machinery will use to resolve
   * referenced contracts and annotations.  <b>Without this you may see a bogus
   * inhabitants file being generated.</b>  The indicator for this is a habitat with
   * only class names and missing indicies.
   * <p>
   * Passed as a system property.
   */
  public static final String PARAM_INHABITANTS_CLASSPATH = "inhabitants.classpath";

  /**
   * Set to true if the inhabitants should be sorted
   * <p>
   * Passed as a system property.
   */
  public static final String PARAM_INHABITANTS_SORTED = "inhabitants.sorted";
  
  /**
   * This is the optionally provided Advisor for pruning and/or caching the {@link #PARAM_INHABITANTS_CLASSPATH}.
   * <p>
   * Passed as a system property.
   */
  public static final String PARAM_INHABITANTS_CLASSPATH_ADVISOR = "inhabitants.classpath.advisor";
}
