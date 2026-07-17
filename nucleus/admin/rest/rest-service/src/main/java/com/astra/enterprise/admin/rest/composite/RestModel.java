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


package com.astra.enterprise.admin.rest.composite;

import org.jvnet.hk2.annotations.Contract;

/**
 *
 * @author jdlee
 */
@Contract
public interface RestModel<T> {
    boolean isSet(String fieldName);

    void allFieldsSet();

    // TBD - remove once the conversion to the new REST style guide is completed
    void trimmed();
    boolean isTrimmed();
}
