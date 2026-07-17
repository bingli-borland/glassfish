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


package com.astra.enterprise.iiop.api;

import org.jvnet.hk2.annotations.Contract;

import javax.ejb.spi.HandleDelegate;

@Contract
public interface HandleDelegateFacade {

    public HandleDelegate getHandleDelegate();

}
