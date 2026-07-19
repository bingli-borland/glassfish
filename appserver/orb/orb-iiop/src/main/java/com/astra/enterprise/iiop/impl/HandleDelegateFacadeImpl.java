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


package com.astra.enterprise.iiop.impl;

import com.astra.enterprise.iiop.api.HandleDelegateFacade;
import org.jvnet.hk2.annotations.Service;
import javax.ejb.spi.HandleDelegate;

@Service
public class HandleDelegateFacadeImpl implements HandleDelegateFacade {
    public HandleDelegate getHandleDelegate() {
        return IIOPHandleDelegate.getHandleDelegate();
    }
}
