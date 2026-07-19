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

import java.sql.SQLException;

import javax.resource.ResourceException;
import javax.resource.spi.ConnectionEvent;
import javax.resource.spi.EISSystemException;

/**
 * This class captures the common methods between the spi and cci
 * LocalTransactionImpl classes.
 * @author Sheetal Vartak
 */
public class TransactionImpl {

  private CciManagedConnection mc;

  private boolean sendEvents;

  public TransactionImpl(CciManagedConnection mc, boolean sendEvents) {
    this.mc = mc;
    this.sendEvents = sendEvents;
  }

  public void begin() throws ResourceException {

    try {
      java.sql.Connection con = mc.getJdbcConnection();
      con.setAutoCommit(false);
      if (sendEvents) {
        mc.sendEvent(ConnectionEvent.LOCAL_TRANSACTION_STARTED, null);
      }
    }
    catch (SQLException ex) {
      ResourceException re = new EISSystemException(ex.getMessage());
      re.setLinkedException(ex);
      throw re;
    }
  }

  public void commit() throws ResourceException {
    java.sql.Connection con = null;
    try {
      con = mc.getJdbcConnection();
      con.commit();
      if (sendEvents) {
        mc.sendEvent(ConnectionEvent.LOCAL_TRANSACTION_COMMITTED, null);
      }
    }
    catch (SQLException ex) {
      ResourceException re = new EISSystemException(ex.getMessage());
      re.setLinkedException(ex);
      throw re;
    }
    finally {
      try {
        con.setAutoCommit(true);
      }
      catch (Exception ex) {
      }
    }
  }

  public void rollback() throws ResourceException {
    java.sql.Connection con = null;
    try {
      con = mc.getJdbcConnection();
      con.rollback();
      if (sendEvents) {
        mc.sendEvent(ConnectionEvent.LOCAL_TRANSACTION_ROLLEDBACK, null);
      }
    }
    catch (SQLException ex) {
      ResourceException re = new EISSystemException(ex.getMessage());
      re.setLinkedException(ex);
      throw re;
    }
    finally {
      try {
        con.setAutoCommit(true);
      }
      catch (Exception ex) {
      }
    }
  }

}
