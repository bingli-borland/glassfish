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


package com.oracle.cdi.devtest.negative.normalScoped;

import javax.annotation.PostConstruct;
import javax.ejb.Stateless;
import javax.inject.Inject;

/**
 * This is a statless EJB that is injected with a service
 * that has final methods in its superclass
 * 
 * @author jwells
 *
 */
@Stateless
public class StatelessEjbWithInjectionPoint {
    @Inject
    private IExtendAClassWithFinalMethods extender;
    
    @SuppressWarnings("unused")
    @PostConstruct
    private void postConstruct() {
        extender.iAmAFinalMethod();
    }

}
