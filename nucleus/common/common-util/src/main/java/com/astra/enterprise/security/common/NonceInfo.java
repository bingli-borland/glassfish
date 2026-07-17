/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package com.astra.enterprise.security.common;

import java.io.Serializable;

public class NonceInfo implements Serializable {

    private volatile long count;
    private volatile long timestamp;

    public void setCount(long l) {
        count = l;
    }

    public long getCount() {
        return count;
    }

    public void setTimestamp(long l) {
        timestamp = l;
    }

    public long getTimestamp() {
        return timestamp;
    }
}
