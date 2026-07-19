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


package com.sun.enterprise.admin.servermgmt.stringsubs.impl;

import java.util.Map;

import com.sun.enterprise.admin.servermgmt.stringsubs.SubstitutionAlgorithm;
import com.sun.enterprise.admin.servermgmt.stringsubs.impl.algorithm.RadixTreeSubstitutionAlgo;

/**
 * A factory to retrieve the algorithm used to perform String substitution.
 */
public class SubstitutionAlgorithmFactory {

  /**
   * Get's the algorithm use to perform string substitution.
   *
   * @param substitutionMap {@link Map} of substitutable key/value pairs.
   * @return String substitution algorithm.
   */
  public SubstitutionAlgorithm getAlgorithm(Map<String, String> substitutionMap) {
    return new RadixTreeSubstitutionAlgo(substitutionMap);
  }
}
