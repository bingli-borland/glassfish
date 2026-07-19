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


package com.astra.enterprise.admin.rest.composite;

import java.util.Locale;
import java.util.Set;
import java.util.TreeSet;

/**
 * All RestModel implementations will extend this base class, which will provide the functionality for dirty field
 * field checking. It is an implementation detail, and should not be accessed directly.
 *
 * @author jdlee
 */
public class RestModelImpl {
    private boolean allFieldsSet = false;

    private Set<String> setFields = new TreeSet<String>();

    public boolean isSet(String fieldName) {
        return allFieldsSet || setFields.contains(fieldName.toLowerCase(Locale.US));
    }

    public void allFieldsSet() {
        this.allFieldsSet = true;
    }

    public void fieldSet(String fieldName) {
        setFields.add(fieldName.toLowerCase(Locale.US));
    }

    // TBD - remove once the conversion to the new REST style guide is completed
    private boolean trimmed = false;
    public void trimmed() {
        this.trimmed = true;
    }
    public boolean isTrimmed() {
        return trimmed;
    }
}
