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


package com.sun.enterprise.resource;

/**
 * Contract for dynamically reconfigurable resource
 */
public interface DynamicallyReconfigurableResource {

    String SET_DELEGATE_METHOD_NAME = "setDelegate";

    String SET_INVALID_METHOD_NAME = "setInvalid";

    void setDelegate(Object o);

    void setInvalid();
}
