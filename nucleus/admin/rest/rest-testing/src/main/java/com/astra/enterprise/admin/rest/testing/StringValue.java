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

public class StringValue extends ScalarValue {
    private String value = "";

    StringValue() {
    }

    public String getValue() {
        return this.value;
    }

    public StringValue value(String val) {
        this.value = val;
        regexp(null);
        return this;
    }

    @Override
    Object getJsonValue() throws Exception {
        assertJsonable();
        return getValue();
    }

    @Override
    void print(IndentingStringBuffer sb) {
        sb.println("stringValue value=" + getValue() + " regexp=" + getRegexp());
    }
}
