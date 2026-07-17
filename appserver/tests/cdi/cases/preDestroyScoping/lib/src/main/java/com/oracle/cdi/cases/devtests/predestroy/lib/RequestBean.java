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


package com.oracle.cdi.cases.devtests.predestroy.lib;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

@RequestScoped
public class RequestBean {
    public void beanMethod() {
        eventLog.add(PreDestroyConstants.IN_REQUEST_METHOD);
    }

    @Inject private EventLog eventLog;
}
