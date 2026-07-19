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

import java.util.Properties;
import javax.resource.spi.ConnectionRequestInfo;

public class JaxrConnectionRequestInfo
  implements ConnectionRequestInfo
{
  private String user;
  private String password;
  private Properties properties;
  
  public JaxrConnectionRequestInfo(String paramString1, String paramString2)
  {
    this.user = paramString1;
    this.password = paramString2;
  }
  
  public JaxrConnectionRequestInfo(Properties paramProperties)
  {
    this.properties = paramProperties;
  }
  
  public void setProperties(Properties paramProperties)
  {
    this.properties = paramProperties;
  }
  
  public Properties getProperties()
  {
    return this.properties;
  }
  
  public String getUser()
  {
    return this.user;
  }
  
  public String getPassword()
  {
    return this.password;
  }
  
  public boolean equals(Object paramObject)
  {
    if (paramObject == null) {
      return false;
    }
    if ((paramObject instanceof JaxrConnectionRequestInfo))
    {
      JaxrConnectionRequestInfo localJaxrConnectionRequestInfo = (JaxrConnectionRequestInfo)paramObject;
      Properties localProperties = localJaxrConnectionRequestInfo.getProperties();
      return (isEqual(this.properties, localProperties)) && (this.properties.hashCode() == localJaxrConnectionRequestInfo.getProperties().hashCode());
    }
    return false;
  }
  
  public int hashCode()
  {
    return this.properties == null ? "".hashCode() : this.properties.hashCode();
  }
  
  private boolean isEqual(Object paramObject1, Object paramObject2)
  {
    if (paramObject1 == null) {
      return paramObject2 == null;
    }
    return paramObject1.equals(paramObject2);
  }
}
