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


package com.sun.enterprise.security.auth;

import java.util.Date;
import java.util.concurrent.TimeoutException;

/**
 * validate Timestamp received in messages.
 * @author k.venugopal@sun.com
 */
public interface TimestampValidator {

    /**
     * validate given time against current time.
     * @param created  created time
     * @param maxClockSkew   maximum difference allowed between the system clocks of the sender and recipient.
     * @param freshnessLimit maximum duration of time after which the Timestamp becomes stale
     * @throws java.util.concurrent.TimeoutException
     */
    void validate(Date created,long maxClockSkew,long freshnessLimit)throws TimeoutException;
}
