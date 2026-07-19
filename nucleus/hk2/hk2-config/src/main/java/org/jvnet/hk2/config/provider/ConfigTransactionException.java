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

import org.glassfish.hk2.api.HK2RuntimeException;

/**
 * A generic Transaction failure.
 *
 * @see ConfigTransactionRejectedException
 * 
 * @author Jeff Trent
 */
public class ConfigTransactionException extends HK2RuntimeException {

    /**
     * For serialization
     */
    private static final long serialVersionUID = -5359924169380254813L;

  public ConfigTransactionException(String message) {
    super(message);
  }

  public ConfigTransactionException(String message, Throwable cause) {
    super(message, cause);
  }

}
