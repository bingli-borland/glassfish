/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package com.sun.enterprise.admin.servermgmt.stringsubs.impl.algorithm;

import java.util.Map;

import org.testng.annotations.Test;

import com.sun.enterprise.admin.servermgmt.stringsubs.SubstitutionAlgorithm;

/**
 * Unit test class for {@link RadixTreeSubstitutionAlgo}.
 */
@Test
public class TestRadixTreeSubstitutionAlgorithm extends AbstractSubstitutionAlgo {

  @Override
  protected SubstitutionAlgorithm getAlgorithm(Map<String, String> substitutionMap) {
    return new RadixTreeSubstitutionAlgo(substitutionMap);
  }
}
