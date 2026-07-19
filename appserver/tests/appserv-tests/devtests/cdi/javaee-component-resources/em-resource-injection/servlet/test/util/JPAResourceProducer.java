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


package test.util;

import javax.enterprise.inject.Produces;
import javax.inject.Singleton;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import test.beans.artifacts.TestDatabase;

@Singleton
public class JPAResourceProducer {
    @Produces @PersistenceContext(unitName="pu1")
    //@TestDatabase 
    EntityManager customerDatabasePersistenceUnit;

}
