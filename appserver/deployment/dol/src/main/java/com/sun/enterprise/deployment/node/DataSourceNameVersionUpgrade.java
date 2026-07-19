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


package com.sun.enterprise.deployment.node;

/**
 * This interface defines the processing used to upgrade
 * data-source-name to the latest version
 *
 * One element name is matched:
 * "weblogic-application/jdbc-connection-pool/data-source-name" is replaced by
 * "weblogic-application/jdbc-connection-pool/data-source-jndi-name".
 * @author  Gerald Ingalls
 * @version 
 */
public class DataSourceNameVersionUpgrade extends ReplaceVersionUpgrade {
  private static String DATA_SOURCE_NAME =
    "weblogic-application/jdbc-connection-pool/data-source-name";
  private static String DATA_SOURCE_JNDI_NAME =
    "weblogic-application/jdbc-connection-pool/data-source-jndi-name";
  public DataSourceNameVersionUpgrade() {
    super(DATA_SOURCE_NAME, DATA_SOURCE_JNDI_NAME);
  }
}
