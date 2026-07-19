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


package com.sun.enterprise.deployment;

import org.junit.Test;

import static junit.framework.Assert.assertNull;

import static junit.framework.Assert.assertSame;
import static org.easymock.EasyMock.*;

import org.easymock.EasyMockSupport;

import javax.enterprise.inject.spi.Interceptor;

public class EjbInterceptorTest {

  @Test
  public void testGetSetInterceptor() throws Exception {
    EjbInterceptor ejbInterceptor = new EjbInterceptor();
    assertNull( ejbInterceptor.getInterceptor() );

    EasyMockSupport mockSupport = new EasyMockSupport();
    Interceptor interceptor = mockSupport.createMock( Interceptor.class );

    ejbInterceptor.setInterceptor( interceptor );
    assertSame( interceptor, ejbInterceptor.getInterceptor() );
  }

}
