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


package com.astra.enterprise.resources.naming;

import javax.naming.NameNotFoundException;

public class ExternalNameNotFoundException extends NameNotFoundException {

    public ExternalNameNotFoundException(NameNotFoundException e) {
        super(e.getMessage());
        setRootCause(e);
    }
}
