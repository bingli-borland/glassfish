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


package test.ejb;

import javax.enterprise.inject.Produces;
import javax.persistence.EntityManagerFactory;
import javax.persistence.PersistenceUnit;

import test.beans.artifacts.ProducedViaProducerMethod;
import test.beans.artifacts.ProducedViaStaticField;

@javax.ejb.Singleton
public class JPAResourceProducerSingletonEJB_BusinessMethodProducer {
    @PersistenceUnit(unitName="pu1")
    EntityManagerFactory customerDatabasePersistenceUnit;
    
    @Produces @ProducedViaProducerMethod
    public EntityManagerFactory createEMF(){
        return customerDatabasePersistenceUnit;
    }
}
