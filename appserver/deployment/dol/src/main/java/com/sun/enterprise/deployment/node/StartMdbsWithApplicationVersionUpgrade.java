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
 * start-mdbs-with-application to the latest version
 *
 * @author  Gerald Ingalls
 * @version 
 */
public class StartMdbsWithApplicationVersionUpgrade extends RemoveVersionUpgrade {
  private static String START_MDBS_WITH_APPLICATION =
    "weblogic-application/ejb/start-mdbs-with-application";
  public StartMdbsWithApplicationVersionUpgrade() {
    super(START_MDBS_WITH_APPLICATION);
  }
}
