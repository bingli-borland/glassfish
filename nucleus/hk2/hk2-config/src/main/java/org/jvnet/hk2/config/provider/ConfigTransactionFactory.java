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


package org.jvnet.hk2.config.provider;

import org.jvnet.hk2.annotations.Contract;

/**
 * Provides {@link Configured} bean integration with
 * external configuration systems and providers.
 * 
 * @author Jeff Trent
 */
@Contract
public interface ConfigTransactionFactory {

  /**
   * Gets the active transaction, optionally creating
   * a new transaction if no transaction is active.
   * 
   * @param create
   *    indicates that a new transaction should be
   *    started if no active transaction open yet
   * @return the ConfigTransaction
   */
  ConfigTransaction getActiveTransaction(boolean create);
  
}
