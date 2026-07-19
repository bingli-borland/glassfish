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
import javax.resource.cci.ConnectionMetaData;
import javax.resource.spi.EISSystemException;

/**
 * @author Sheetal Vartak
 */
public class CciConnectionMetaDataImpl implements ConnectionMetaData {

  private CciManagedConnection mc;

  public CciConnectionMetaDataImpl(CciManagedConnection mc) {
    this.mc = mc;
  }

  public String getEISProductName() throws ResourceException {
    try {
      java.sql.Connection con = mc.getJdbcConnection();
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
      java.sql.Connection con = mc.getJdbcConnection();
      return con.getMetaData().getDatabaseProductVersion();
    }
    catch (SQLException ex) {
      ResourceException re = new EISSystemException(ex.getMessage());
      re.setLinkedException(ex);
      throw re;
    }
  }

  public String getUserName() throws ResourceException {
    if (mc.isDestroyed()) {
      throw new ResourceException("ManagedConnection has been destroyed");
    }
    return mc.getPasswordCredential().getUserName();
  }

}
