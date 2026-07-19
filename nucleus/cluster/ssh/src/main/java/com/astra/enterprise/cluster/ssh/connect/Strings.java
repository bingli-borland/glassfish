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


package com.astra.enterprise.cluster.ssh.connect;
import com.sun.enterprise.universal.i18n.LocalStringsImpl;

/**
 * Strings -- Get your Strings here.
 * One file with Strings
 * So one class for messing with them!
 * Nothing in here is public protected.  Only for use by this one java package.
 * @author Byron Nevins
 */

final class Strings {
    private Strings() {
        // no instances allowed!
    }

    final static String get(String indexString) {
        return strings.get(indexString);
    }

    final static String get(String indexString, Object... objects) {
        return strings.get(indexString, objects);
    }

    final private static LocalStringsImpl strings = new LocalStringsImpl(Strings.class);
}
