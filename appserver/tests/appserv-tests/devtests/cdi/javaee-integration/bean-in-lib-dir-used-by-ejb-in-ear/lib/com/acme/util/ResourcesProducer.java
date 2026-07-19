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


package com.acme.util;

import javax.enterprise.inject.Produces;
import javax.inject.Inject;
import javax.inject.Singleton;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

@Singleton
public class ResourcesProducer {
    @Produces
    @PersistenceContext(unitName = "pu1")
    @TestDatabase
    EntityManager customerDatabasePersistenceUnit;
    
    @Inject
    TestDependentBeanInLib foo;
    
    public boolean isInjectionSuccessful(){
        return (foo != null);
    }
}
