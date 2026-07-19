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


package com.sun.connector.cciblackbox;

import javax.resource.ResourceException;

/**This implementation class defines a local transaction demarcation 
 * at the application level.
 * @author Sheetal Vartak
 */
public class CciLocalTransactionImpl implements javax.resource.cci.LocalTransaction {

  private CciManagedConnection mc;

  private TransactionImpl transaction;

  public CciLocalTransactionImpl(CciManagedConnection mc) {
    this.mc = mc;
    transaction = new TransactionImpl(mc, true);
  }

  public void begin() throws ResourceException {
    try {
      transaction.begin();
    }
    catch (ResourceException e) {
      throw new ResourceException(e.getMessage());
    }
  }

  public void commit() throws ResourceException {
    try {
      transaction.commit();
    }
    catch (ResourceException e) {
      throw new ResourceException(e.getMessage());
    }
  }

  public void rollback() throws ResourceException {
    try {
      transaction.rollback();
    }
    catch (ResourceException e) {
      throw new ResourceException(e.getMessage());
    }
  }
}
