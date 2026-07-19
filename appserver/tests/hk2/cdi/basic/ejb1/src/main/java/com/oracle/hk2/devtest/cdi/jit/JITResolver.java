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


package com.oracle.hk2.devtest.cdi.jit;

import javax.inject.Inject;

import org.glassfish.hk2.api.Injectee;
import org.glassfish.hk2.api.JustInTimeInjectionResolver;
import org.glassfish.hk2.api.ServiceLocator;
import org.glassfish.hk2.utilities.ServiceLocatorUtilities;
import org.jvnet.hk2.annotations.Service;

/**
 * This is the JIT resolver that creates implementations
 * of HK2Service
 * 
 * @author jwells
 *
 */
@Service
public class JITResolver implements JustInTimeInjectionResolver {
    @Inject
    private ServiceLocator locator;

    @Override
    public boolean justInTimeResolution(Injectee failedInjectionPoint) {
        if (!failedInjectionPoint.getRequiredType().equals(HK2Service.class)) return false;
        
        HK2Service hk2Service = new HK2Service() {};
        ServiceLocatorUtilities.addOneConstant(locator, hk2Service);
        
        return true;
    }

}
