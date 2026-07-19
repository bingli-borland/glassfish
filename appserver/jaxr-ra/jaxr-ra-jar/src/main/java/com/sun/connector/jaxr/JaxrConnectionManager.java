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


package com.sun.connector.jaxr;

import java.io.Serializable;
import java.util.logging.Logger;
import javax.resource.ResourceException;
import javax.resource.spi.ConnectionManager;
import javax.resource.spi.ConnectionRequestInfo;
import javax.resource.spi.ManagedConnection;
import javax.resource.spi.ManagedConnectionFactory;
import org.glassfish.logging.annotation.LogMessagesResourceBundle;

public class JaxrConnectionManager
  implements ConnectionManager, Serializable
{
  @LogMessagesResourceBundle
  private static final Logger log = Logger.getLogger("com.sun.connector.jaxr");
  
  public Object allocateConnection(ManagedConnectionFactory paramManagedConnectionFactory, ConnectionRequestInfo paramConnectionRequestInfo)
    throws ResourceException
  {
    this.log.fine("JAXRConnectionManager allocateConnection");
    this.log.fine("JAXRConnectionManager allocateConnection calling JAXRManagedConnectionFactory createManagedConnection");
    ManagedConnection localManagedConnection = paramManagedConnectionFactory.createManagedConnection(null, paramConnectionRequestInfo);
    this.log.fine("JAXRConnectionManager allocateConnection - calling managerConnection getConnection");
    return localManagedConnection.getConnection(null, paramConnectionRequestInfo);
  }
}
