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


package com.sun.enterprise.transaction.api;

/**
 * Transaction constants that can be referenced by other components.
 */
public interface TransactionConstants {
    // LAO_PREPARE_OK is a magic number. Assimung no valid XAResource.prepare returns
    // 123456 as a return value. LAO resource'd prepare method returns this value
    public static final int LAO_PREPARE_OK = 123456;

}
