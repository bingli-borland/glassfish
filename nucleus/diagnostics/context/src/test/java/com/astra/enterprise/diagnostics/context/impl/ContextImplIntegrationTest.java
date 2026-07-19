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


package com.astra.enterprise.diagnostics.context.impl;

import junit.framework.Assert;
import com.astra.enterprise.diagnostics.context.ContextManager;
import org.junit.Test;
import org.junit.Ignore;

import javax.inject.Inject;

public class ContextImplIntegrationTest
    extends org.jvnet.hk2.testing.junit.HK2Runner
{
  @Inject
  private ContextManager mContextManager;

  @Test
  @Ignore
  public void testInjectionOccurred()
  {
    System.out.println("mContextManager instance of " + mContextManager.getClass().getName());
    Assert.assertNotNull("mContextManager should have been injected, but it is still null.", mContextManager);
  }

}
