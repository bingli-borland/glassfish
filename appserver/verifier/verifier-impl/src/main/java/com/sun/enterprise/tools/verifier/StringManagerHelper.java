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


package com.sun.enterprise.tools.verifier;

import com.sun.enterprise.util.LocalStringManagerImpl;

public class StringManagerHelper {

    private static LocalStringManagerImpl localStrings =
            new LocalStringManagerImpl(Verifier.class);

    /**
     * Retrieve string manager helper Impl.
     *
     * @return <code>LocalStringManagerImpl</code> string mgr. helper impl.
     */
    public static LocalStringManagerImpl getLocalStringsManager() {
        return localStrings;
    }

}
