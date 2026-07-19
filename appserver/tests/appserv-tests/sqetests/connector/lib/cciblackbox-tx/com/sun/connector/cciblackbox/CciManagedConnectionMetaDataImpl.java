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

import java.sql.Connection;
import java.sql.SQLException;

import javax.resource.ResourceException;
import javax.resource.spi.EISSystemException;
import javax.resource.spi.IllegalStateException;
import javax.resource.spi.ManagedConnectionMetaData;

/**
 * This class gives info about a ManagedConnection and the connected EIS 
 * instance.
 * @author Sheetal Vartak
 */
public class CciManagedConnectionMetaDataImpl implements ManagedConnectionMetaData {

  private CciManagedConnection mc;

  public CciManagedConnectionMetaDataImpl(CciManagedConnection mc) {
    this.mc = mc;
  }

  public String getEISProductName() throws ResourceException {
    try {
      Connection con = mc.getJdbcConnection();
      return con.getMetaData().getDatabaseProductName();
    }
    catch (SQLException ex) {
      ResourceException re = new EISSystemException(ex.getMessage());
      re.setLinkedException(ex);
      throw re;
    }
  }

  public String getEISProductVersion() throws ResourceException {
    try {
      Connection con = mc.getJdbcConnection();
      return con.getMetaData().getDatabaseProductVersion();
    }
    catch (SQLException ex) {
      ResourceException re = new EISSystemException(ex.getMessage());
      re.setLinkedException(ex);
      throw re;
    }
  }

  public int getMaxConnections() throws ResourceException {
    try {
      Connection con = mc.getJdbcConnection();
      return con.getMetaData().getMaxConnections();
    }
    catch (SQLException ex) {
      ResourceException re = new EISSystemException(ex.getMessage());
      re.setLinkedException(ex);
      throw re;
    }
  }

  public String getUserName() throws ResourceException {
    if (mc.isDestroyed()) {
      throw new IllegalStateException("ManagedConnection has been destroyed");
    }
    return mc.getPasswordCredential().getUserName();
  }

}
