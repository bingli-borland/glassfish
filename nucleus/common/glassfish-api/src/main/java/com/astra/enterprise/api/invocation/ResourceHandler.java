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


package com.astra.enterprise.api.invocation;


import org.jvnet.hk2.annotations.Contract;

/**
 * ResourceHandler provides interface to access resources 
 * handled by a component.
 */

@Contract
public interface ResourceHandler {

    public java.util.List getResourceList();

}
