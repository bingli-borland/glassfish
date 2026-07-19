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

/**
 * This implementation class is used by an application component to pass
 * connection-specific info/properties to the getConnection method in 
 * CciConnectionFactory class
 *
 * @author Sheetal Vartak
 */
public class CciConnectionSpec implements javax.resource.cci.ConnectionSpec {

  private String user;

  private String password;

  public CciConnectionSpec(String user, String password) {
    this.user = user;
    this.password = password;
  }

  public CciConnectionSpec() {
  }

  public String getUser() {
    return user;
  }

  public String getPassword() {
    return password;
  }
}
