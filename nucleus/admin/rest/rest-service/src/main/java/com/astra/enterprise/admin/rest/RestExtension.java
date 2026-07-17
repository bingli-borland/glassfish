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


package com.astra.enterprise.admin.rest;

import com.astra.enterprise.api.admin.ParameterMap;
import org.jvnet.hk2.annotations.Contract;

/**
 *
 * @author jdlee
 */
@Contract
public interface RestExtension {
    String getParent();
    void get(Object data);
    ParameterMap post(Object data);
}
