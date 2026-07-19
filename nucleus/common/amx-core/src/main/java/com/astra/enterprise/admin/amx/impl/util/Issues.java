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


package com.astra.enterprise.admin.amx.impl.util;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.logging.Level;
import com.astra.enterprise.admin.amx.util.AMXLoggerInfo;

/**
 */
public final class Issues {

    private final Set<String> mIssues = Collections.synchronizedSet(new HashSet<String>());

    private Issues() {
        // disallow instantiation
    }
    private static final Issues AMX_ISSUES = new Issues();

    public static Issues getAMXIssues() {
        return AMX_ISSUES;
    }

    public void notDone(final String description) {
        final boolean wasMissing = mIssues.add(description);
        if (wasMissing) {
            AMXLoggerInfo.getLogger().log(Level.FINE, "NOT DONE: {0}", description);
        }
    }
}

































