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


package com.sun.enterprise.connectors.work.context;

import javax.resource.spi.work.WorkContext;


public class CustomWorkContext_A implements WorkContext {
    public String getName() {
        return "CustomWorkContext_A";
    }

    public String getDescription() {
        return "CustomWorkContext_A";
    }
}
