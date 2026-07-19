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


package com.astra.enterprise.weld.services;

import com.sun.enterprise.transaction.api.JavaEETransactionManager;
import org.glassfish.hk2.api.ServiceLocator;
import org.junit.Test;

import static junit.framework.Assert.*;
import static org.easymock.EasyMock.*;

import static javax.transaction.Status.*;


import org.easymock.EasyMockSupport;

public class TransactionServicesImplTest {
  @Test
  public void testisTransactionActive() throws Exception {
    EasyMockSupport mockSupport = new EasyMockSupport();
    ServiceLocator serviceLocator = mockSupport.createMock( ServiceLocator.class );
    JavaEETransactionManager transactionManager = mockSupport.createMock( JavaEETransactionManager.class );

    doTestIsTransactionActive( mockSupport,
                                          serviceLocator,
                                          transactionManager,
                                          STATUS_ACTIVE );

    doTestIsTransactionActive( mockSupport,
                                          serviceLocator,
                                          transactionManager,
                                          STATUS_MARKED_ROLLBACK );

    doTestIsTransactionActive( mockSupport,
                                          serviceLocator,
                                          transactionManager,
                                          STATUS_PREPARED );

    doTestIsTransactionActive( mockSupport,
                                          serviceLocator,
                                          transactionManager,
                                          STATUS_UNKNOWN );

    doTestIsTransactionActive( mockSupport,
                                          serviceLocator,
                                          transactionManager,
                                          STATUS_PREPARING );

    doTestIsTransactionActive( mockSupport,
                                          serviceLocator,
                                          transactionManager,
                                          STATUS_COMMITTING );

    doTestIsTransactionActive( mockSupport,
                                          serviceLocator,
                                          transactionManager,
                                          STATUS_ROLLING_BACK );

    doTestIsNotTransactionActive( mockSupport,
                                          serviceLocator,
                                          transactionManager,
                                          STATUS_COMMITTED );

    doTestIsNotTransactionActive( mockSupport,
                                          serviceLocator,
                                          transactionManager,
                                          STATUS_ROLLEDBACK );

    doTestIsNotTransactionActive( mockSupport,
                                          serviceLocator,
                                          transactionManager,
                                          STATUS_NO_TRANSACTION );
  }

  private void doTestIsTransactionActive( EasyMockSupport mockSupport,
                                          ServiceLocator serviceLocator,
                                          JavaEETransactionManager transactionManager,
                                          int expectedStatus ) throws Exception {

    expect( serviceLocator.getService(JavaEETransactionManager.class) ).andReturn( transactionManager );
    expect( transactionManager.getStatus() ).andReturn( expectedStatus );
    mockSupport.replayAll();

    TransactionServicesImpl transactionServices = new TransactionServicesImpl( serviceLocator );
    assertTrue( transactionServices.isTransactionActive() );

    mockSupport.verifyAll();
    mockSupport.resetAll();
  }

  private void doTestIsNotTransactionActive( EasyMockSupport mockSupport,
                                          ServiceLocator serviceLocator,
                                          JavaEETransactionManager transactionManager,
                                          int expectedStatus ) throws Exception {

    expect( serviceLocator.getService(JavaEETransactionManager.class) ).andReturn( transactionManager );
    expect( transactionManager.getStatus() ).andReturn( expectedStatus );
    mockSupport.replayAll();

    TransactionServicesImpl transactionServices = new TransactionServicesImpl( serviceLocator );
    assertFalse( transactionServices.isTransactionActive() );

    mockSupport.verifyAll();
    mockSupport.resetAll();
  }
}
