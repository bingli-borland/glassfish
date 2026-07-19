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


package com.sun.enterprise.v3.admin.cluster;

/**
 * Only accessible inside this package.
 * @author bnevins
 */
class Constants {
    private Constants() {
        // no instances are allowed
    }

    // these are all not localized because REST etc. depends on them.
    static final String NONE = "Nothing to list.";

    static final String PARTIALLY_RUNNING_DISPLAY = " partially running";
    static final String PARTIALLY_RUNNING = "PARTIALLY_RUNNING";
}
