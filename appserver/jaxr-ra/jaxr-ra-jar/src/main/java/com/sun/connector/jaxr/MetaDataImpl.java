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

import javax.resource.NotSupportedException;
import javax.resource.ResourceException;
import javax.resource.spi.EISSystemException;
import javax.resource.spi.IllegalStateException;
import javax.resource.spi.ManagedConnectionMetaData;

public class MetaDataImpl
  implements ManagedConnectionMetaData
{
  private static final String PRODUCT_NAME = "JAXR Resource Adapter";
  private static final String PRODUCT_VERSION = "1.0";
  private static final int MAX_CONNECTIONS = 150;
  private JaxrManagedConnection mc;
  
  public MetaDataImpl(JaxrManagedConnection paramJaxrManagedConnection)
  {
    this.mc = paramJaxrManagedConnection;
  }
  
  public String getEISProductName()
    throws ResourceException
  {
    try
    {
      return "JAXR Resource Adapter";
    }
    catch (Exception localException)
    {
      EISSystemException localEISSystemException = new EISSystemException(localException.getMessage());
      localEISSystemException.setLinkedException(localException);
      throw localEISSystemException;
    }
  }
  
  public String getEISProductVersion()
    throws ResourceException
  {
    try
    {
      return "1.0";
    }
    catch (Exception localException)
    {
      EISSystemException localEISSystemException = new EISSystemException(localException.getMessage());
      localEISSystemException.setLinkedException(localException);
      throw localEISSystemException;
    }
  }
  
  public int getMaxConnections()
    throws ResourceException
  {
    try
    {
      return 150;
    }
    catch (Exception localException)
    {
      EISSystemException localEISSystemException = new EISSystemException(localException.getMessage());
      localEISSystemException.setLinkedException(localException);
      throw localEISSystemException;
    }
  }
  
  public String getUserName()
    throws ResourceException
  {
    if (this.mc.isDestroyed()) {
      throw new IllegalStateException("ManagedConnection has been destroyed");
    }
    throw new NotSupportedException("Credentials not supported in JAXR Connector");
  }
}
