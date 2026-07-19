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


package com.astra.enterprise.javaee.core.deployment;

import com.sun.enterprise.deployment.Application;

public class ApplicationHolder {
    public Application app;

    public ApplicationHolder(Application app) {
        this.app = app;
    }
}

