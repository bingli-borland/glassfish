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

import java.io.Serializable;

import javax.resource.ResourceException;
import javax.resource.spi.ConnectionManager;
import javax.resource.spi.ConnectionRequestInfo;
import javax.resource.spi.ManagedConnection;
import javax.resource.spi.ManagedConnectionFactory;

/**
 * The default ConnectionManager implementation for the
 * non-managed scenario
 * This provieds a hook for a resource adapter to pass a connection 
 * request to an application server.
 * 
 * @author Sheetal Vartak
 */
public class CciConnectionManager implements ConnectionManager, Serializable {

  public CciConnectionManager() {
  }

  public Object allocateConnection(ManagedConnectionFactory mcf, ConnectionRequestInfo info)
      throws ResourceException {
    ManagedConnection mc = mcf.createManagedConnection(null, info);
    return mc.getConnection(null, info);
  }
}
