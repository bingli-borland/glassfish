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

import mockit.Mock;
import mockit.MockUp;
import mockit.Mocked;
import mockit.Verifications;
import mockit.Expectations;
import mockit.integration.junit4.JMockit;

import com.astra.enterprise.contextpropagation.*;
import com.astra.enterprise.contextpropagation.spi.ContextMapHelper;

import com.astra.enterprise.diagnostics.context.Context;
import com.astra.enterprise.diagnostics.context.ContextManager;

import org.junit.Test;
import org.junit.Assert;
import org.junit.runner.RunWith;
import org.junit.Ignore;

@RunWith(JMockit.class)
public class ContextManagerImplUnitTest {

 /**
  * Verify that ContextManagerImpl initialization registers a
  * ContextViewFactory with the ContextMapHelper.
  *
  * This test assumes only that initialization takes place by the time
  * the first new ContextManagerImpl has been created.
  */
  @Test
  @Ignore
  public void testViewFactoryRegistration()
  {
    new MockUp<ContextMapHelper>(){
      @Mock
      public void registerContextFactoryForPrefixNamed(
        String prefixName, ContextViewFactory factory)
      {
        Assert.assertEquals(prefixName, ContextManager.WORK_CONTEXT_KEY);
        Assert.assertTrue("com.astra.enterprise.diagnostics.context.impl.ContextManagerImpl$DiagnosticContextViewFactory".equals(factory.getClass().getName()));
      }
    };

    ContextManagerImpl cmi = new ContextManagerImpl();
  }

 /**
  * Verify the expected delegation to ContextMap by
  * ContextManagerImpl on invocation of getContext.
  */
  @Test
  @Ignore
  public void testGetContextUseOfContextMap_new(
    @Mocked final ContextMap mockedContextMap)
  throws Exception
  {
    new Expectations(){

      // We expect ContextManagerImpl to call getScopeAwareContextMap, but
      // we also need that method to return a ContextMap instance so 
      // we tell the mocking framework to return an instance. 
      ContextMapHelper expectationsRefContextMapHelper;
      {
        expectationsRefContextMapHelper.getScopeAwareContextMap(); returns(mockedContextMap,null,null);
      }

      // We expect ContextManagerImpl to then go ahead and use the
      // ContextMap - in particular to call get (from which we deliberately
      // return null) and the createViewCapable (from which we return null
      // which is in practice an exceptional condition (which will result
      // in a WARNING log message) but does fine for this test.
      ContextMap expectationsRefContextMap = mockedContextMap;
      {
        expectationsRefContextMap.get(ContextManager.WORK_CONTEXT_KEY); returns(null,null,null);
        expectationsRefContextMap.createViewCapable(ContextManager.WORK_CONTEXT_KEY); returns(null,null,null);
      }
    };

    ContextManagerImpl cmi = new ContextManagerImpl();
    Context ci = cmi.getContext();
  }

}
