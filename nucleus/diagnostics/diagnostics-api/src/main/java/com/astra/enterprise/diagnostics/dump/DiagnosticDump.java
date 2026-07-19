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


package com.astra.enterprise.diagnostics.dump;

import com.astra.enterprise.api.admin.AdminCommand;

/**
 * This interface represents a diagnostic dump. The interface must be
 * implemented along with the com.astra.enterprise.api.admin.AdminCommand
 * interface.
 */
public interface DiagnosticDump
  extends AdminCommand
{
  /**
   * Gets the dump description.
   *
   * @return the dump description.
   */
  public String getDescription();

  /**
   * Gets a list of log message id's that, if logged, should trigger
   * this dump to be executed.
   *
   * @return list of message id's that trigger the execution of this dump.
   */
  public String[] getTriggerMessageIds();
}

