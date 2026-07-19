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

public abstract class ScalarValue extends Value {
    private String regexp = "";

    public String getRegexp() {
        return regexp;
    }

    public ScalarValue regexp(String val) {
        regexp = val;
        return this;
    }

    protected void assertJsonable() {
        if (getRegexp() != null) {
            throw new IllegalStateException("Regular expressions cannot be converted to json");
        }
    }
}
