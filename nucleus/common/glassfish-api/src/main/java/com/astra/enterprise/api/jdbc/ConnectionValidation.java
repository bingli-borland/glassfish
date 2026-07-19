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


package com.astra.enterprise.api.jdbc;

import java.sql.Connection;
import java.sql.SQLException;

/**
 * This interface can be implemented to provide a custom connection validation 
 * mechanism if custom-validation is chosen as the connection-validation-method.
 * 
 * @author Shalini M
 */
public interface ConnectionValidation {
  /**
   * Check for validity of <code>java.sql.Connection</code>
   *
   * @param con       <code>java.sql.Connection</code>to be validated
   * @throws SQLException if the connection is not valid
   */
   boolean isConnectionValid(Connection con) throws SQLException;

}
