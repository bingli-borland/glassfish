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


package com.astra.enterprise.internal.api;

import org.jvnet.hk2.annotations.Contract;

/**
This class provides a contract to initialize the MQ broker
 */

@Contract
public interface MQInitializer {
    /**
     This method initialises the MQ broker.
     The methods throws an exception if the broker or JMSRA cannot be initialized.
    */
      public void initializeBroker() throws Exception;
}

