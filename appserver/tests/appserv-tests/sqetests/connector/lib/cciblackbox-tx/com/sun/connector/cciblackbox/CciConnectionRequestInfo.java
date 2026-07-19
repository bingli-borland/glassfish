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

import javax.resource.spi.ConnectionRequestInfo;

/**
 * This implementation class enables a resource adapter to pass its own
 * request-specific data structure across connection request flow 
 * @author Sheetal Vartak
 */
public class CciConnectionRequestInfo implements ConnectionRequestInfo {

  private String user;

  private String password;

  public CciConnectionRequestInfo(String user, String password) {
    this.user = user;
    this.password = password;
  }

  public String getUser() {
    return user;
  }

  public String getPassword() {
    return password;
  }

  public boolean equals(Object obj) {
    if (obj == null) return false;
    if (obj instanceof CciConnectionRequestInfo) {
      CciConnectionRequestInfo other = (CciConnectionRequestInfo) obj;
      return (isEqual(this.user, other.user) && isEqual(this.password, other.password));
    } else {
      return false;
    }
  }

  public int hashCode() {
    String result = "" + user + password;
    return result.hashCode();
  }

  private boolean isEqual(Object o1, Object o2) {
    if (o1 == null) {
      return (o2 == null);
    } else {
      return o1.equals(o2);
    }
  }

}
