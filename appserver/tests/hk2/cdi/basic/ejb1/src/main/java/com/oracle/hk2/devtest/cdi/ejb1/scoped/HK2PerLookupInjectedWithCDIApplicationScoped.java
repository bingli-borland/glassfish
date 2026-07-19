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


package com.oracle.hk2.devtest.cdi.ejb1.scoped;

import javax.inject.Inject;

import org.glassfish.hk2.api.PerLookup;
import org.jvnet.hk2.annotations.Service;

/**
 * This is a per-lookup hk2 cdi service injected with an application scoped CDI
 * service, in order to test whether or not a normal scoped CDI service can
 * properly be injected into an hk2 service
 * 
 * @author jwells
 *
 */
@Service @PerLookup
public class HK2PerLookupInjectedWithCDIApplicationScoped {
    @Inject
    private CountingApplicationScopedCDIService cdiApplicationScopedService;
    
    public CountingApplicationScopedCDIService getCountingCDIService() {
        return cdiApplicationScopedService;
    }

}
