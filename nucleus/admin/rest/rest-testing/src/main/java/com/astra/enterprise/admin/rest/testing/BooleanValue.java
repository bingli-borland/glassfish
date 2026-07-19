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


package com.astra.enterprise.admin.rest.testing;

public class BooleanValue extends ScalarValue {
    private boolean value;

    BooleanValue() {
    }

    public boolean getValue() {
        return this.value;
    }

    public BooleanValue value(boolean val) {
        this.value = val;
        regexp(null);
        return this;
    }

    @Override
    Object getJsonValue() throws Exception {
        assertJsonable();
        return (getValue()) ? Boolean.TRUE : Boolean.FALSE;
    }

    @Override
    void print(IndentingStringBuffer sb) {
        sb.println("booleanValue value=" + getValue() + " regexp=" + getRegexp());
    }
}
