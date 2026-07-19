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

import java.util.Hashtable;

/** Mapping between JDBC Type codes and the ResultSet.getXXX methods
 * This class is used by the CciInteractionSpec.exec() to determine 
 * what getXXX method to use for a particular type of parameter.
 * @author Sheetal Vartak
 */

public class Mapping extends Hashtable {

  public Mapping() {
    this.put(new Integer(java.sql.Types.TINYINT), "getByte");
    this.put(new Integer(java.sql.Types.SMALLINT), "getShort");
    this.put(new Integer(java.sql.Types.INTEGER), "getInt");
    this.put(new Integer(java.sql.Types.BIGINT), "getLong");
    this.put(new Integer(java.sql.Types.REAL), "getFloat");
    this.put(new Integer(java.sql.Types.FLOAT), "getDouble");
    this.put(new Integer(java.sql.Types.DOUBLE), "getDouble");
    this.put(new Integer(java.sql.Types.DECIMAL), "getBigDecimal");
    this.put(new Integer(java.sql.Types.NUMERIC), "getBigDecimal");
    this.put(new Integer(java.sql.Types.BIT), "getBoolean");
    this.put(new Integer(java.sql.Types.CHAR), "getString");
    this.put(new Integer(java.sql.Types.VARCHAR), "getString");
    this.put(new Integer(java.sql.Types.LONGVARCHAR), "getString");
    this.put(new Integer(java.sql.Types.BINARY), "getBytes");
    this.put(new Integer(java.sql.Types.VARBINARY), "getBytes");
    this.put(new Integer(java.sql.Types.LONGVARBINARY), "getBinaryStream");
    this.put(new Integer(java.sql.Types.DATE), "getDate");
    this.put(new Integer(java.sql.Types.TIME), "getTime");
    this.put(new Integer(java.sql.Types.TIMESTAMP), "getTimestamp");
    this.put(new Integer(java.sql.Types.OTHER), "getObject");
  }
}
