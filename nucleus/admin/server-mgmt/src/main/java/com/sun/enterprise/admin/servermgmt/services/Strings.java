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


package com.sun.enterprise.admin.servermgmt.services;

import com.sun.enterprise.universal.i18n.LocalStringsImpl;

/**
 * Package-wide String getter
 * @author bnevins
 */
public class Strings {
    private Strings() {
        // no instances allowed
    }

    public static String get(String indexString, Object... objects) {
        return strings.get(indexString, objects);
    }

    public static String get(String indexString) {
        return strings.get(indexString);
    }

    private final static LocalStringsImpl strings = new LocalStringsImpl(Strings.class);
}
