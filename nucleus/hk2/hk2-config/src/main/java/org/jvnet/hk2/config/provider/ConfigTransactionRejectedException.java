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

/**
 * Thrown by {@link ConfiguredBy} services that signifies that
 * the service rejected the configuration and the transaction
 * was automatically rolled back.
 * 
 * @author Jeff Trent
 */
@SuppressWarnings("serial")
public class ConfigTransactionRejectedException extends ConfigTransactionException {

  public ConfigTransactionRejectedException(String message) {
    super(message);
  }

  public ConfigTransactionRejectedException(String message, Throwable cause) {
    super(message, cause);
  }
  
}
