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


package com.astra.enterprise.admin.rest.testing;

public class DoubleValue extends ScalarValue {

    private double value;

    DoubleValue() {
    }

    public double getValue() {
        return this.value;
    }

    public DoubleValue value(double val) {
        this.value = val;
        regexp(null);
        return this;
    }

    @Override
    public Object getJsonValue() throws Exception {
        assertJsonable();
        return getValue();
    }

    @Override
    public void print(IndentingStringBuffer sb) {
        sb.println("doubleValue value=" + getValue() + " regexp=" + getRegexp());
    }
}
