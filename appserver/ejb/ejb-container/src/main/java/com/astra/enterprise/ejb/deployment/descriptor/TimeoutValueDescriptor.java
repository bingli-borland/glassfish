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


package com.astra.enterprise.ejb.deployment.descriptor;

import java.util.concurrent.TimeUnit;

import com.astra.enterprise.deployment.common.Descriptor;

public class TimeoutValueDescriptor extends Descriptor {


    private long value;
    private TimeUnit unit;

    public void setValue(long l) {
        value = l;
    }

    public void setUnit(TimeUnit t) {
        unit = t;
    }

    public long getValue() {
        return value;
    }

    public TimeUnit getUnit() {
        return unit;
    }


}
