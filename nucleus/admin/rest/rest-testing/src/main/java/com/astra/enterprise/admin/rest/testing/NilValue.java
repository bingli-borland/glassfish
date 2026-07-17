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

import org.codehaus.jettison.json.JSONObject;

public class NilValue extends Value {

    NilValue() {
    }

    @Override
    Object getJsonValue() throws Exception {
        return JSONObject.NULL;
    }

    @Override
    void print(IndentingStringBuffer sb) {
        sb.println("nilValue");
    }
}
